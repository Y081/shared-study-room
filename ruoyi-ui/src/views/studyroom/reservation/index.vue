<template>
  <div class="app-container">
    <!-- 预约规则提示 -->
    <el-alert
      v-if="reservationRules.maxDays || reservationRules.maxHours || reservationRules.maxDailyCount"
      title="预约规则"
      type="info"
      :closable="false"
      class="rule-alert"
    >
      <template slot="default">
        <div v-if="reservationRules.maxDays">• 预约日期不能超过{{ reservationRules.maxDays }}天后</div>
        <div v-if="reservationRules.maxHours">• 单次预约时长不能超过{{ reservationRules.maxHours }}小时</div>
        <div v-if="reservationRules.maxDailyCount">• 每日预约次数不能超过{{ reservationRules.maxDailyCount }}次</div>
      </template>
    </el-alert>

    <!-- 筛选条件 -->
    <el-card class="filter-card">
      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="80px">
        <el-form-item label="学习室">
          <el-select v-model="queryParams.roomId" placeholder="请选择学习室" clearable @change="handleRoomChange">
            <el-option
              v-for="room in roomList"
              :key="room.roomId"
              :label="room.roomName"
              :value="room.roomId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="日期">
          <el-date-picker
            v-model="queryParams.date"
            type="date"
            placeholder="选择日期"
            value-format="yyyy-MM-dd"
            :picker-options="pickerOptions"
            @change="handleDateChange"
          />
        </el-form-item>
        <el-form-item label="时间段">
          <div class="time-range-selector">
            <el-select v-model="startHour" placeholder="开始时间" @change="handleTimeSelectChange" style="width: 120px;">
              <el-option v-for="hour in 24" :key="'start-' + hour" :label="formatHour(hour)" :value="hour" />
            </el-select>
            <span style="margin: 0 10px;">至</span>
            <el-select v-model="endHour" placeholder="结束时间" @change="handleTimeSelectChange" style="width: 120px;">
              <el-option v-for="hour in 24" :key="'end-' + hour" :label="formatHour(hour)" :value="hour" />
            </el-select>
            <span style="margin-left: 10px; color: #909399;" v-if="startHour !== null && endHour !== null">
              共 {{ endHour - startHour }} 小时
            </span>
            <i class="el-icon-info" style="margin-left: 10px; color: #409EFF;" title="请选择整点时间段"></i>
          </div>
        </el-form-item>
        <el-form-item label="座位类型">
          <el-select v-model="queryParams.seatType" placeholder="请选择" clearable>
            <el-option label="普通座位" value="1" />
            <el-option label="靠窗座位" value="2" />
            <el-option label="角落座位" value="3" />
            <el-option label="VIP座位" value="4" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">查询</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 座位列表 -->
    <el-card class="seat-card">
      <div slot="header" class="card-header">
        <span>座位列表</span>
        <el-tag type="info" size="small">可用: {{ availableCount }}</el-tag>
      </div>

      <div class="seat-grid" v-loading="loading">
        <div
          v-for="seat in seatList"
          :key="seat.seatId"
          class="seat-item"
          :class="getSeatClass(seat)"
          @click="handleSelectSeat(seat)"
        >
          <div class="seat-icon">
            <i :class="getSeatIcon(seat)"></i>
          </div>
          <div class="seat-info">
            <div class="seat-name">{{ seat.seatName || seat.seatCode }}</div>
            <div class="seat-meta">
              <el-tag v-if="seat.hasPower === '1'" size="mini" type="success">电源</el-tag>
              <el-tag v-if="seat.hasLamp === '1'" size="mini" type="warning">台灯</el-tag>
            </div>
            <div class="seat-status">{{ getSeatStatusText(seat) }}</div>
          </div>
        </div>
      </div>

      <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getSeatList"
      />
    </el-card>

    <!-- 预约确认对话框 -->
    <el-dialog title="预约确认" :visible.sync="confirmDialogVisible" width="500px">
      <el-form :model="reservationForm" label-width="100px">
        <el-form-item label="座位编号">
          <span>{{ selectedSeat.seatCode }}</span>
        </el-form-item>
        <el-form-item label="座位名称">
          <span>{{ selectedSeat.seatName }}</span>
        </el-form-item>
        <el-form-item label="学习室">
          <span>{{ selectedSeat.roomName }}</span>
        </el-form-item>
        <el-form-item label="预约日期">
          <span>{{ queryParams.date }}</span>
        </el-form-item>
        <el-form-item label="预约时间">
          <span>{{ timeRangeText }}</span>
        </el-form-item>
        <el-form-item label="预约时长">
          <span>{{ duration }} 分钟</span>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="confirmDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="confirmReservation" :loading="submitting">确 定预约</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listRoom } from "@/api/studyroom/room";
import { listSeat, checkAvailable } from "@/api/studyroom/seat";
import { addReservation } from "@/api/studyroom/reservation";
import { getCurrentRule } from "@/api/studyroom/rule";

export default {
  name: "SeatReservation",
  data() {
    return {
      // 加载状态
      loading: false,
      submitting: false,
      // 学习室列表
      roomList: [],
      // 座位列表
      seatList: [],
      // 总条数
      total: 0,
      // 可用座位数
      availableCount: 0,
      // 确认对话框显示
      confirmDialogVisible: false,
      // 选中的座位
      selectedSeat: {},
      // 时间范围
      timeRange: [],
      // 开始小时（0-23）
      startHour: null,
      // 结束小时（0-23）
      endHour: null,
      // 时间范围文本
      timeRangeText: '',
      // 预约时长
      duration: 0,
      // 预约表单
      reservationForm: {},
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 20,
        roomId: null,
        seatType: null,
        date: null
      },
      // 预约规则
      reservationRules: {
        maxDays: null,
        maxHours: null,
        maxDailyCount: null
      },
      // 日期选择器选项
      pickerOptions: {
        disabledDate(time) {
          // 禁用过去的日期
          return time.getTime() < Date.now() - 24 * 60 * 60 * 1000;
        }
      }
    };
  },
  created() {
    // 初始化日期为今天
    this.queryParams.date = this.formatDate(new Date());
    // 默认时间范围：下一个整点起4小时
    const now = new Date();
    const nextHour = now.getHours() + 1;
    this.startHour = nextHour;
    this.endHour = nextHour + 4;
    this.updateTimeRange();

    this.getRoomList();
    this.getSeatList();
    this.getReservationRules();
  },
  methods: {
    /** 查询学习室列表 */
    getRoomList() {
      listRoom({ status: "0" }).then(response => {
        this.roomList = response.rows || [];
      });
    },
    /** 获取预约规则 */
    getReservationRules() {
      // 获取预约时长规则
      getCurrentRule('1').then(response => {
        if (response.data) {
          this.reservationRules.maxDays = response.data.maxDays;
          this.reservationRules.maxHours = response.data.maxHours;
        }
      });
      // 获取预约次数规则
      getCurrentRule('2').then(response => {
        if (response.data) {
          this.reservationRules.maxDailyCount = response.data.maxDailyCount;
        }
      });
    },
    /** 查询座位列表 */
    getSeatList() {
      this.loading = true;
      const params = {
        ...this.queryParams,
        startTime: this.timeRange[0],
        endTime: this.timeRange[1]
      };
      listSeat(params).then(response => {
        this.seatList = response.rows || [];
        this.total = response.total;
        this.availableCount = this.seatList.filter(s => s.seatStatus === '0').length;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    /** 学习室变化 */
    handleRoomChange() {
      this.queryParams.pageNum = 1;
      this.getSeatList();
    },
    /** 日期变化 */
    handleDateChange() {
      // 验证日期是否在规则允许的范围内
      if (this.reservationRules.maxDays) {
        const selectedDate = new Date(this.queryParams.date);
        const now = new Date();
        const diffDays = Math.ceil((selectedDate - now) / (1000 * 60 * 60 * 24));

        if (diffDays > this.reservationRules.maxDays) {
          this.$message.warning(`预约日期不能超过${this.reservationRules.maxDays}天后`);
          this.queryParams.date = this.formatDate(now);
        }
      }

      // 验证时间选择是否合理
      this.handleTimeSelectChange();

      this.queryParams.pageNum = 1;
      this.getSeatList();
    },
    /** 时间选择变化 */
    handleTimeSelectChange() {
      // 验证时间选择
      if (this.startHour !== null && this.endHour !== null) {
        if (this.endHour <= this.startHour) {
          this.$message.warning('结束时间必须晚于开始时间');
          this.endHour = this.startHour + 1;
        }

        // 验证预约时长
        const duration = this.endHour - this.startHour;
        if (this.reservationRules.maxHours && duration > this.reservationRules.maxHours) {
          this.$message.warning(`预约时长不能超过${this.reservationRules.maxHours}小时`);
          this.endHour = this.startHour + this.reservationRules.maxHours;
        }

        this.updateTimeRange();
      }
    },
    /** 更新时间范围 */
    updateTimeRange() {
      if (this.startHour !== null && this.endHour !== null) {
        const dateStr = this.queryParams.date;
        this.timeRange = [
          `${dateStr} ${String(this.startHour).padStart(2, '0')}:00:00`,
          `${dateStr} ${String(this.endHour).padStart(2, '0')}:00:00`
        ];
        this.duration = (this.endHour - this.startHour) * 60;
        this.timeRangeText = `${String(this.startHour).padStart(2, '0')}:00 - ${String(this.endHour).padStart(2, '0')}:00`;

        // 查询可用座位
        this.getSeatList();
      }
    },
    /** 格式化小时显示 */
    formatHour(hour) {
      if (hour === 0) return '00:00';
      if (hour === 24) return '24:00';
      return String(hour).padStart(2, '0') + ':00';
    },
    /** 时间变化（保留用于兼容） */
    handleTimeChange() {
      // 这个方法现在不再使用，逻辑由handleTimeSelectChange处理
    },
    /** 搜索 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getSeatList();
    },
    /** 重置 */
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 20,
        roomId: null,
        seatType: null,
        date: this.formatDate(new Date())
      };
      const now = new Date();
      const nextHour = now.getHours() + 1;
      this.startHour = nextHour;
      this.endHour = nextHour + 4;
      this.updateTimeRange();
      this.getSeatList();
    },
    /** 选择座位 */
    handleSelectSeat(seat) {
      if (seat.seatStatus !== '0') {
        this.$message.warning('该座位不可预约');
        return;
      }
      this.selectedSeat = seat;
      this.confirmDialogVisible = true;
    },
    /** 确认预约 */
    confirmReservation() {
      // 再次验证预约时间
      const now = new Date();
      const currentHour = now.getHours();
      const today = this.formatDate(now);

      // 如果预约今天，检查开始时间是否已过
      if (this.queryParams.date === today && this.startHour <= currentHour) {
        this.$message.error('预约开始时间必须晚于当前时间');
        return;
      }

      if (this.endHour <= this.startHour) {
        this.$message.error('结束时间必须晚于开始时间');
        return;
      }

      // 显示预约规则提示
      let ruleTips = [];
      if (this.reservationRules.maxDays) {
        ruleTips.push(`预约日期不能超过${this.reservationRules.maxDays}天后`);
      }
      if (this.reservationRules.maxHours) {
        ruleTips.push(`单次预约时长不能超过${this.reservationRules.maxHours}小时`);
      }
      if (this.reservationRules.maxDailyCount) {
        ruleTips.push(`每日预约次数不能超过${this.reservationRules.maxDailyCount}次`);
      }

      if (ruleTips.length > 0) {
        this.$message.info('预约规则：' + ruleTips.join('；'));
      }

      this.submitting = true;
      const data = {
        seatId: this.selectedSeat.seatId,
        startTime: this.timeRange[0],
        endTime: this.timeRange[1]
      };
      addReservation(data).then(response => {
        this.$modal.msgSuccess("预约成功");
        this.confirmDialogVisible = false;
        this.submitting = false;
        this.getSeatList();
        // 跳转到我的预约
        this.$router.push('/studyroom/my-reservation');
      }).catch((error) => {
        this.submitting = false;
        // 后端已经验证了规则，这里显示后端返回的错误信息
        if (error.msg) {
          this.$message.error(error.msg);
        }
      });
    },
    /** 获取座位样式类 */
    getSeatClass(seat) {
      if (seat.seatStatus === '0') return 'seat-available';
      if (seat.seatStatus === '1') return 'seat-reserved';
      if (seat.seatStatus === '2') return 'seat-occupied';
      return 'seat-maintenance';
    },
    /** 获取座位图标 */
    getSeatIcon(seat) {
      if (seat.seatStatus === '0') return 'el-icon-seat';
      if (seat.seatStatus === '1') return 'el-icon-date';
      if (seat.seatStatus === '2') return 'el-icon-user';
      return 'el-icon-warning';
    },
    /** 获取座位状态文本 */
    getSeatStatusText(seat) {
      const statusMap = {
        '0': '空闲',
        '1': '已预约',
        '2': '使用中',
        '3': '维护中'
      };
      return statusMap[seat.seatStatus] || '未知';
    },
    /** 格式化日期 */
    formatDate(date) {
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      return `${year}-${month}-${day}`;
    },
    /** 格式化日期时间 */
    formatDateTime(date) {
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      const hours = String(date.getHours()).padStart(2, '0');
      const minutes = String(date.getMinutes()).padStart(2, '0');
      const seconds = String(date.getSeconds()).padStart(2, '0');
      return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
    }
  }
};
</script>

<style scoped>
.rule-alert {
  margin-bottom: 20px;
}

.rule-alert div {
  line-height: 1.8;
}

.time-range-selector {
  display: flex;
  align-items: center;
}

.filter-card {
  margin-bottom: 20px;
}

.seat-card {
  min-height: 400px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.seat-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
  gap: 15px;
  padding: 10px;
}

.seat-item {
  border: 2px solid #e4e7ed;
  border-radius: 8px;
  padding: 15px;
  cursor: pointer;
  transition: all 0.3s;
  text-align: center;
}

.seat-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.seat-available {
  border-color: #67c23a;
  background-color: #f0f9ff;
}

.seat-reserved {
  border-color: #e6a23c;
  background-color: #fdf6ec;
  cursor: not-allowed;
}

.seat-occupied {
  border-color: #f56c6c;
  background-color: #fef0f0;
  cursor: not-allowed;
}

.seat-maintenance {
  border-color: #909399;
  background-color: #f4f4f5;
  cursor: not-allowed;
}

.seat-icon {
  font-size: 36px;
  margin-bottom: 10px;
}

.seat-available .seat-icon {
  color: #67c23a;
}

.seat-name {
  font-weight: bold;
  margin-bottom: 5px;
}

.seat-meta {
  margin-bottom: 5px;
}

.seat-status {
  font-size: 12px;
  color: #909399;
}
</style>
