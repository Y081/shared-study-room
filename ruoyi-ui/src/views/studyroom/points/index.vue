<template>
  <div class="app-container">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <span>用户积分管理</span>
      </div>
      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
        <el-form-item label="用户昵称" prop="userName">
          <el-input
            v-model="queryParams.userName"
            placeholder="请输入用户昵称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-row :gutter="20" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-refresh"
          size="mini"
          @click="handleSync"
          v-hasPermi="['studyroom:points:edit']"
        >同步打卡数据</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['studyroom:points:export']"
        >导出</el-button>
      </el-col>
    </el-row>

    <el-table v-loading="loading" :data="pointsList">
      <el-table-column label="排名" align="center" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.$index === 0" type="danger">NO.1</el-tag>
          <el-tag v-else-if="scope.$index === 1" type="warning">NO.2</el-tag>
          <el-tag v-else-if="scope.$index === 2" type="success">NO.3</el-tag>
          <span v-else>{{ scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="用户昵称" align="center" prop="userName" />
      <el-table-column label="总积分" align="center" prop="totalPoints" width="100">
        <template slot-scope="scope">
          <el-tag type="primary">{{ scope.row.totalPoints }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="可用积分" align="center" prop="availablePoints" width="100" />
      <el-table-column label="冻结积分" align="center" prop="frozenPoints" width="100" />
      <el-table-column label="用户等级" align="center" prop="userLevel" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.userLevel === 1">普通会员</el-tag>
          <el-tag v-else-if="scope.row.userLevel === 2" type="success">白银会员</el-tag>
          <el-tag v-else-if="scope.row.userLevel === 3" type="warning">黄金会员</el-tag>
          <el-tag v-else-if="scope.row.userLevel === 4" type="danger">钻石会员</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="打卡天数" align="center" prop="checkinDays" width="100" />
      <el-table-column label="连续打卡" align="center" prop="continuousDays" width="100" />
      <el-table-column label="预约次数" align="center" prop="reservationCount" width="100" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-plus"
            @click="handleAddPoints(scope.row)"
            v-hasPermi="['studyroom:points:edit']"
          >加分</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-minus"
            @click="handleDeductPoints(scope.row)"
            v-hasPermi="['studyroom:points:edit']"
          >扣分</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewRecords(scope.row)"
          >记录</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 积分调整对话框 -->
    <el-dialog :title="adjustTitle" :visible.sync="adjustOpen" width="400px" append-to-body>
      <el-form ref="adjustForm" :model="adjustForm" :rules="adjustRules" label-width="100px">
        <el-form-item label="用户昵称">
          <el-input v-model="adjustForm.userName" disabled />
        </el-form-item>
        <el-form-item label="当前积分">
          <el-input v-model="adjustForm.currentPoints" disabled />
        </el-form-item>
        <el-form-item label="调整积分" prop="points">
          <el-input-number v-model="adjustForm.points" :min="1" :max="1000" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="调整原因" prop="reason">
          <el-input v-model="adjustForm.reason" type="textarea" placeholder="请输入调整原因" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitAdjust">确 定</el-button>
        <el-button @click="adjustOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPoints, getUserPoints, addUserPoints, deductUserPoints, exportPoints, syncCheckinToPoints } from "@/api/studyroom/points";

export default {
  name: "UserPoints",
  data() {
    return {
      loading: true,
      total: 0,
      pointsList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userName: null
      },
      adjustOpen: false,
      adjustTitle: "",
      adjustType: "",
      adjustForm: {
        userId: null,
        userName: null,
        currentPoints: null,
        points: 1,
        reason: null
      },
      adjustRules: {
        points: [
          { required: true, message: "积分不能为空", trigger: "blur" }
        ],
        reason: [
          { required: true, message: "调整原因不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      listPoints(this.queryParams).then(response => {
        this.pointsList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    handleAddPoints(row) {
      this.adjustType = "add";
      this.adjustTitle = "增加积分";
      this.adjustForm.userId = row.userId;
      this.adjustForm.userName = row.userName;
      this.adjustForm.currentPoints = row.availablePoints;
      this.adjustForm.points = 1;
      this.adjustForm.reason = null;
      this.adjustOpen = true;
    },
    handleDeductPoints(row) {
      this.adjustType = "deduct";
      this.adjustTitle = "扣除积分";
      this.adjustForm.userId = row.userId;
      this.adjustForm.userName = row.userName;
      this.adjustForm.currentPoints = row.availablePoints;
      this.adjustForm.points = 1;
      this.adjustForm.reason = null;
      this.adjustOpen = true;
    },
    submitAdjust() {
      this.$refs["adjustForm"].validate(valid => {
        if (valid) {
          const action = this.adjustType === "add" ? addUserPoints : deductUserPoints;
          action(this.adjustForm.userId, this.adjustForm.points, this.adjustForm.reason).then(() => {
            this.$modal.msgSuccess("操作成功");
            this.adjustOpen = false;
            this.getList();
          });
        }
      });
    },
    handleViewRecords(row) {
      this.$router.push({
        path: '/studyroom/points-record',
        query: { userId: row.userId, userName: row.userName }
      });
    },
    handleExport() {
      this.download('studyroom/points/export', {
        ...this.queryParams
      }, `points_${new Date().getTime()}.xlsx`)
    },
    handleSync() {
      this.$modal.confirm('确认要同步打卡数据到积分表吗？此操作将为有打卡记录但没有积分记录的用户创建积分数据。').then(() => {
        syncCheckinToPoints().then(response => {
          this.$modal.msgSuccess(response.msg || "同步成功");
          this.getList();
        });
      });
    }
  }
};
</script>
