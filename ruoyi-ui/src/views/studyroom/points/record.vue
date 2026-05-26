<template>
  <div class="app-container">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <span>
          <i class="el-icon-back" style="cursor: pointer" @click="goBack"></i>
          用户积分记录 - {{ userName }}
        </span>
      </div>

      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
        <el-form-item label="记录类型" prop="changeType">
          <el-select v-model="queryParams.changeType" placeholder="请选择记录类型" clearable>
            <el-option label="全部" value=""></el-option>
            <el-option label="获得" value="1"></el-option>
            <el-option label="消费" value="2"></el-option>
            <el-option label="冻结" value="3"></el-option>
            <el-option label="解冻" value="4"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-table v-loading="loading" :data="recordList">
      <el-table-column label="记录ID" align="center" prop="recordId" width="80" />
      <el-table-column label="积分变化" align="center" prop="changePoints" width="100">
        <template slot-scope="scope">
          <span :style="{ color: getPointsColor(scope.row.changeType) }">
            {{ formatPointsChange(scope.row.changePoints, scope.row.changeType) }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="记录类型" align="center" prop="changeType" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.changeType === '1'" type="success">获得</el-tag>
          <el-tag v-else-if="scope.row.changeType === '2'" type="warning">消费</el-tag>
          <el-tag v-else-if="scope.row.changeType === '3'" type="info">冻结</el-tag>
          <el-tag v-else-if="scope.row.changeType === '4'" type="primary">解冻</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="变化后积分" align="center" prop="afterPoints" width="120" />
      <el-table-column label="说明" align="center" prop="sourceDesc" show-overflow-tooltip />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script>
import { listPointsRecords } from "@/api/studyroom/points";

export default {
  name: "PointsRecord",
  data() {
    return {
      loading: true,
      total: 0,
      recordList: [],
      userId: null,
      userName: "",
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        changeType: null
      }
    };
  },
  created() {
    // 从路由参数获取用户信息
    if (this.$route.query.userId) {
      this.userId = this.$route.query.userId;
      this.queryParams.userId = this.$route.query.userId;
    }
    if (this.$route.query.userName) {
      this.userName = this.$route.query.userName;
    }
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      // 调用积分记录列表接口
      listPointsRecords(this.queryParams).then(response => {
        this.recordList = response.rows || [];
        this.total = response.total || 0;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.queryParams.userId = this.userId;
      this.handleQuery();
    },
    goBack() {
      this.$router.back();
    },
    formatPointsChange(points, recordType) {
      const type = parseInt(recordType);
      if (type === 1 || type === 4) {
        // 获得或解冻，显示正数
        return "+" + points;
      } else if (type === 2 || type === 3) {
        // 消费或冻结，显示负数
        return "-" + points;
      }
      return points;
    },
    getPointsColor(recordType) {
      const type = parseInt(recordType);
      if (type === 1 || type === 4) {
        return "#67C23A"; // 绿色
      } else if (type === 2 || type === 3) {
        return "#F56C6C"; // 红色
      }
      return "#303133";
    }
  }
};
</script>

<style scoped>
.clearfix::before,
.clearfix::after {
  display: table;
  content: "";
}
.clearfix::after {
  clear: both;
}
.el-icon-back {
  margin-right: 10px;
  cursor: pointer;
}
.el-icon-back:hover {
  color: #409EFF;
}
</style>
