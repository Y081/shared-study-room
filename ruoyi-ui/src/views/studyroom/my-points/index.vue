<template>
  <div class="app-container">
    <!-- 积分概览卡片 -->
    <el-row :gutter="20" class="mb20">
      <el-col :span="6">
        <el-card class="points-card">
          <div class="points-item">
            <div class="points-label">总积分</div>
            <div class="points-value primary">{{ myPoints.totalPoints || 0 }}</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="points-card">
          <div class="points-item">
            <div class="points-label">可用积分</div>
            <div class="points-value success">{{ myPoints.availablePoints || 0 }}</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="points-card">
          <div class="points-item">
            <div class="points-label">冻结积分</div>
            <div class="points-value warning">{{ myPoints.frozenPoints || 0 }}</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="points-card">
          <div class="points-item">
            <div class="points-label">用户等级</div>
            <div class="points-value danger">{{ levelText }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 用户信息统计 -->
    <el-row :gutter="20" class="mb20">
      <el-col :span="8">
        <el-card class="stat-card">
          <div class="stat-item">
            <i class="el-icon-date stat-icon primary"></i>
            <div class="stat-content">
              <div class="stat-label">累计打卡</div>
              <div class="stat-value">{{ myPoints.checkinDays || 0 }} 天</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card">
          <div class="stat-item">
            <i class="el-icon-trophy stat-icon success"></i>
            <div class="stat-content">
              <div class="stat-label">预约次数</div>
              <div class="stat-value">{{ myPoints.reservationCount || 0 }} 次</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card">
          <div class="stat-item">
            <i class="el-icon-medal stat-icon warning"></i>
            <div class="stat-content">
              <div class="stat-label">连续打卡</div>
              <div class="stat-value">{{ myPoints.continuousDays || 0 }} 天</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 积分记录列表 -->
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <span>积分记录</span>
        <el-button style="float: right;" size="small" @click="handleRefresh">刷新</el-button>
      </div>

      <el-table v-loading="loading" :data="recordList">
        <el-table-column label="时间" align="center" prop="createTime" width="180">
          <template slot-scope="scope">
            {{ parseTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="类型" align="center" prop="changeType" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.changeType === '1'" type="success">增加</el-tag>
            <el-tag v-else type="danger">减少</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="积分变化" align="center" prop="changePoints" width="120">
          <template slot-scope="scope">
            <span :style="{ color: scope.row.changeType === '1' ? '#67C23A' : '#F56C6C' }">
              {{ scope.row.changeType === '1' ? '+' : '-' }}{{ scope.row.changePoints }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="来源" align="center" prop="sourceDesc" width="150" />
        <el-table-column label="变更前" align="center" prop="beforePoints" width="120" />
        <el-table-column label="变更后" align="center" prop="afterPoints" width="120" />
        <el-table-column label="说明" align="center" prop="sourceDesc" show-overflow-tooltip />
      </el-table>

      <pagination
        v-show="recordTotal > 0"
        :total="recordTotal"
        :page.sync="recordQuery.pageNum"
        :limit.sync="recordQuery.pageSize"
        @pagination="getRecordList"
      />
    </el-card>
  </div>
</template>

<script>
import { getMyPoints, listPointsRecords } from "@/api/studyroom/points";
import { parseTime } from "@/utils/ruoyi";

export default {
  name: "MyPoints",
  data() {
    return {
      loading: false,
      myPoints: {},
      recordList: [],
      recordTotal: 0,
      recordQuery: {
        pageNum: 1,
        pageSize: 10
      }
    };
  },
  computed: {
    levelText() {
      const levelMap = {
        1: "普通会员",
        2: "白银会员",
        3: "黄金会员",
        4: "钻石会员",
        5: "VIP会员"
      };
      return levelMap[this.myPoints.userLevel] || "普通会员";
    }
  },
  created() {
    this.getMyPoints();
    this.getRecordList();
  },
  methods: {
    parseTime,
    /** 获取我的积分 */
    getMyPoints() {
      getMyPoints().then(response => {
        this.myPoints = response.data || {};
      });
    },
    /** 获取积分记录 */
    getRecordList() {
      this.loading = true;
      listPointsRecords(this.recordQuery).then(response => {
        this.recordList = response.rows || [];
        this.recordTotal = response.total;
        this.loading = false;
      });
    },
    /** 刷新 */
    handleRefresh() {
      this.getMyPoints();
      this.getRecordList();
    }
  }
};
</script>

<style scoped>
.points-card {
  border-radius: 8px;
}

.points-item {
  text-align: center;
  padding: 10px 0;
}

.points-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 10px;
}

.points-value {
  font-size: 28px;
  font-weight: bold;
}

.points-value.primary {
  color: #409EFF;
}

.points-value.success {
  color: #67C23A;
}

.points-value.warning {
  color: #E6A23C;
}

.points-value.danger {
  color: #F56C6C;
}

.stat-card {
  border-radius: 8px;
}

.stat-item {
  display: flex;
  align-items: center;
  padding: 10px;
}

.stat-icon {
  font-size: 40px;
  width: 60px;
  height: 60px;
  line-height: 60px;
  text-align: center;
  border-radius: 50%;
  margin-right: 15px;
}

.stat-icon.primary {
  background-color: #ECF5FF;
  color: #409EFF;
}

.stat-icon.success {
  background-color: #F0F9FF;
  color: #67C23A;
}

.stat-icon.warning {
  background-color: #FDF6EC;
  color: #E6A23C;
}

.stat-content {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 5px;
}

.stat-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
}

.mb20 {
  margin-bottom: 20px;
}

.box-card {
  border-radius: 8px;
}
</style>
