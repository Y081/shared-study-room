<template>
  <div class="app-container">
    <!-- 筛选条件 -->
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="预约状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择预约状态" clearable>
          <el-option label="待签到" value="0" />
          <el-option label="使用中" value="1" />
          <el-option label="已完成" value="2" />
          <el-option label="已取消" value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="预约编号" prop="reservationCode">
        <el-input
          v-model="queryParams.reservationCode"
          placeholder="请输入预约编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="学习室" prop="roomName">
        <el-input
          v-model="queryParams.roomName"
          placeholder="请输入学习室名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="预约日期">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          value-format="yyyy-MM-dd"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 统计信息 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon" style="background: #ecf5ff;">
              <i class="el-icon-date" style="color: #409eff;"></i>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ stats.total }}</div>
              <div class="stats-label">全部预约</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon" style="background: #fef0f0;">
              <i class="el-icon-warning" style="color: #f56c6c;"></i>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ stats.pending }}</div>
              <div class="stats-label">待签到</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon" style="background: #fdf6ec;">
              <i class="el-icon-loading" style="color: #e6a23c;"></i>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ stats.using }}</div>
              <div class="stats-label">使用中</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon" style="background: #f0f9ff;">
              <i class="el-icon-circle-check" style="color: #67c23a;"></i>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ stats.completed }}</div>
              <div class="stats-label">已完成</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 预约列表 -->
    <el-table v-loading="loading" :data="reservationList" class="reservation-table">
      <el-table-column label="预约编号" align="center" prop="reservationNo" width="150" />
      <el-table-column label="学习室" align="center" prop="roomName" :show-overflow-tooltip="true" />
      <el-table-column label="座位号" align="center" prop="seatCode" width="120" />
      <el-table-column label="预约日期" align="center" prop="reservationDate" width="120">
        <template slot-scope="scope">
          {{ formatDate(scope.row.reservationDate) }}
        </template>
      </el-table-column>
      <el-table-column label="时间段" align="center" width="180">
        <template slot-scope="scope">
          {{ formatTime(scope.row.startTime) }} - {{ formatTime(scope.row.endTime) }}
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="reservationStatus" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.reservationStatus === '0'" type="danger">待签到</el-tag>
          <el-tag v-else-if="scope.row.reservationStatus === '1'" type="warning">使用中</el-tag>
          <el-tag v-else-if="scope.row.reservationStatus === '2'" type="success">已完成</el-tag>
          <el-tag v-else type="info">已取消</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.reservationStatus === '0'"
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleCheckin(scope.row)"
          >签到</el-button>
          <el-button
            v-if="scope.row.reservationStatus === '0'"
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancel(scope.row)"
          >取消</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleDetail(scope.row)"
          >详情</el-button>
          <el-button
            v-if="scope.row.reservationStatus === '1'"
            size="mini"
            type="text"
            icon="el-icon-switch-button"
            @click="handleCheckout(scope.row)"
          >签退</el-button>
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

    <!-- 预约详情对话框 -->
    <el-dialog title="预约详情" :visible.sync="detailOpen" width="600px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="预约编号">{{ detail.reservationNo }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag v-if="detail.reservationStatus === '0'" type="danger">待签到</el-tag>
          <el-tag v-else-if="detail.reservationStatus === '1'" type="warning">使用中</el-tag>
          <el-tag v-else-if="detail.reservationStatus === '2'" type="success">已完成</el-tag>
          <el-tag v-else type="info">已取消</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="学习室">{{ detail.roomName }}</el-descriptions-item>
        <el-descriptions-item label="座位号">{{ detail.seatCode }}</el-descriptions-item>
        <el-descriptions-item label="预约日期">{{ formatDate(detail.reservationDate) }}</el-descriptions-item>
        <el-descriptions-item label="预约时间">{{ formatTime(detail.startTime) }} - {{ formatTime(detail.endTime) }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ formatDateTime(detail.createTime) }}</el-descriptions-item>
        <el-descriptions-item label="签到时间" :span="2">{{ formatDateTime(detail.checkinTime) || '未签到' }}</el-descriptions-item>
        <el-descriptions-item label="签退时间" :span="2">{{ formatDateTime(detail.checkoutTime) || '未签退' }}</el-descriptions-item>
        <el-descriptions-item label="取消原因" :span="2" v-if="detail.reservationStatus === '3'">{{ detail.cancelReason }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ detail.remark || '无' }}</el-descriptions-item>
      </el-descriptions>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 取消预约对话框 -->
    <el-dialog title="取消预约" :visible.sync="cancelOpen" width="500px" append-to-body>
      <el-form ref="cancelForm" :model="cancelForm" :rules="cancelRules" label-width="100px">
        <el-form-item label="取消原因" prop="cancelReason">
          <el-input
            v-model="cancelForm.cancelReason"
            type="textarea"
            placeholder="请输入取消原因"
            :rows="3"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelOpen = false">取 消</el-button>
        <el-button type="primary" @click="submitCancel">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { myReservations, getReservation, cancelReservation, checkinReservation, checkoutReservation } from "@/api/studyroom/reservation";
import { formatDate, formatTime, formatDateTime } from "@/utils/datetime";

export default {
  name: "MyReservation",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 预约列表
      reservationList: [],
      // 日期范围
      dateRange: [],
      // 统计信息
      stats: {
        total: 0,
        pending: 0,
        using: 0,
        completed: 0
      },
      // 详情对话框
      detailOpen: false,
      detail: {},
      // 取消预约对话框
      cancelOpen: false,
      cancelForm: {
        reservationId: null,
        cancelReason: ''
      },
      cancelRules: {
        cancelReason: [
          { required: true, message: "取消原因不能为空", trigger: "blur" }
        ]
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        status: null,
        reservationCode: null,
        roomName: null
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询预约列表 */
    getList() {
      this.loading = true;
      const params = {
        ...this.queryParams,
        params: {
          beginDate: this.dateRange && this.dateRange.length > 0 ? this.dateRange[0] : null,
          endDate: this.dateRange && this.dateRange.length > 1 ? this.dateRange[1] : null
        }
      };
      myReservations(params).then(response => {
        this.reservationList = response.rows;
        this.total = response.total;
        this.calculateStats();
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    /** 计算统计信息 */
    calculateStats() {
      this.stats.total = this.reservationList.length;
      this.stats.pending = this.reservationList.filter(item => item.reservationStatus === '0').length;
      this.stats.using = this.reservationList.filter(item => item.reservationStatus === '1').length;
      this.stats.completed = this.reservationList.filter(item => item.reservationStatus === '2').length;
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 签到 */
    handleCheckin(row) {
      this.$modal.confirm('是否确认签到该预约？').then(() => {
        return checkinReservation(row.reservationId);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("签到成功");
      }).catch(() => {});
    },
    /** 取消预约 */
    handleCancel(row) {
      this.cancelForm.reservationId = row.reservationId;
      this.cancelForm.cancelReason = '';
      this.cancelOpen = true;
      this.resetForm("cancelForm");
    },
    /** 提交取消 */
    submitCancel() {
      this.$refs["cancelForm"].validate(valid => {
        if (valid) {
          cancelReservation(this.cancelForm.reservationId, this.cancelForm.cancelReason).then(() => {
            this.cancelOpen = false;
            this.getList();
            this.$modal.msgSuccess("取消成功");
          });
        }
      });
    },
    /** 签退 */
    handleCheckout(row) {
      this.$modal.confirm('是否确认签退该预约？').then(() => {
        return checkoutReservation(row.reservationId);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("签退成功");
      }).catch(() => {});
    },
    /** 详情 */
    handleDetail(row) {
      const reservationId = row.reservationId;
      getReservation(reservationId).then(response => {
        this.detail = response.data;
        this.detailOpen = true;
      });
    },
    /** 导入的日期格式化方法 */
    formatDate,
    formatTime,
    formatDateTime
  }
};
</script>

<style scoped>
.stats-row {
  margin-bottom: 20px;
}

.stats-card {
  border: none;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.stats-content {
  display: flex;
  align-items: center;
}

.stats-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.stats-icon i {
  font-size: 28px;
}

.stats-info {
  flex: 1;
}

.stats-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.stats-label {
  font-size: 14px;
  color: #909399;
}

.reservation-table {
  margin-top: 20px;
}
</style>
