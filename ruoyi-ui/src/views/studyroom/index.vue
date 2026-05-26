<template>
  <div class="app-container home">
    <el-row :gutter="20">
      <!-- 统计卡片 -->
      <el-col :span="6" v-for="(stat, index) in stats" :key="index">
        <el-card :body-style="{ padding: '20px' }">
          <div class="stat-card">
            <div class="stat-icon" :style="{ backgroundColor: stat.color }">
              <i :class="stat.icon" :style="{ color: stat.iconColor }"></i>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stat.value }}</div>
              <div class="stat-label">{{ stat.label }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 我的预约 -->
      <el-col :span="12">
        <el-card>
          <div slot="header" class="card-header">
            <span><i class="el-icon-date"></i> 我的预约</span>
            <el-button type="text" @click="viewMore('reservation')">查看更多</el-button>
          </div>
          <div v-loading="reservationLoading">
            <el-empty v-if="reservationList.length === 0" description="暂无预约记录"></el-empty>
            <div v-for="item in reservationList" :key="item.reservationId" class="list-item">
              <div class="item-header">
                <span class="item-title">{{ item.seatCode }} - {{ item.roomName }}</span>
                <el-tag :type="getReservationStatusType(item.reservationStatus)" size="mini">
                  {{ getReservationStatusText(item.reservationStatus) }}
                </el-tag>
              </div>
              <div class="item-content">
                <div class="item-time">
                  <i class="el-icon-time"></i>
                  {{ formatDateTime(item.startTime) }} - {{ formatTime(item.endTime) }}
                </div>
                <div class="item-actions">
                  <el-button
                    v-if="item.reservationStatus === '0'"
                    type="primary"
                    size="mini"
                    @click="handleCheckin(item)"
                  >签到</el-button>
                  <el-button
                    v-if="item.reservationStatus === '1'"
                    type="warning"
                    size="mini"
                    @click="handleCheckout(item)"
                  >签退</el-button>
                  <el-button
                    v-if="item.reservationStatus === '0'"
                    type="danger"
                    size="mini"
                    @click="handleCancel(item)"
                  >取消</el-button>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>

      <!-- 学习统计 -->
      <el-col :span="12">
        <el-card>
          <div slot="header" class="card-header">
            <span><i class="el-icon-data-line"></i> 学习统计</span>
            <el-button type="text" @click="viewMore('stats')">查看详情</el-button>
          </div>
          <div class="study-stats">
            <div class="stat-row">
              <span class="stat-label">累计学习时长</span>
              <span class="stat-value">{{ studyStats.totalHours }} 小时</span>
            </div>
            <div class="stat-row">
              <span class="stat-label">本月学习时长</span>
              <span class="stat-value">{{ studyStats.monthHours }} 小时</span>
            </div>
            <div class="stat-row">
              <span class="stat-label">连续打卡天数</span>
              <span class="stat-value">{{ studyStats.continuousDays }} 天</span>
            </div>
            <div class="stat-row">
              <span class="stat-label">累计预约次数</span>
              <span class="stat-value">{{ studyStats.totalReservations }} 次</span>
            </div>
            <div class="stat-row">
              <span class="stat-label">当前积分</span>
              <span class="stat-value primary">{{ studyStats.points }} 分</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 快捷操作 -->
    <el-card style="margin-top: 20px;">
      <div slot="header">
        <span><i class="el-icon-guide"></i> 快捷操作</span>
      </div>
      <el-row :gutter="20">
        <el-col :span="6" v-for="(action, index) in actions" :key="index">
          <div class="action-item" @click="action.handler">
            <div class="action-icon" :style="{ backgroundColor: action.bgColor }">
              <i :class="action.icon" :style="{ color: action.color }"></i>
            </div>
            <div class="action-label">{{ action.label }}</div>
          </div>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script>
import { myReservations } from "@/api/studyroom/reservation";
import { checkinReservation, checkoutReservation, cancelReservation } from "@/api/studyroom/reservation";
import { checkToday } from "@/api/studyroom/checkin";
import { mapGetters } from "vuex";

export default {
  name: "StudyRoomIndex",
  data() {
    return {
      reservationLoading: false,
      reservationList: [],
      stats: [
        { icon: 'el-icon-house', label: '学习室总数', value: 4, color: '#ecf5ff', iconColor: '#409eff' },
        { icon: 'el-icon-seat', label: '座位总数', value: 120, color: '#f0f9ff', iconColor: '#67c23a' },
        { icon: 'el-icon-user', label: '今日预约', value: 45, color: '#fdf6ec', iconColor: '#e6a23c' },
        { icon: 'el-icon-data-analysis', label: '今日打卡', value: 89, color: '#fef0f0', iconColor: '#f56c6c' }
      ],
      studyStats: {
        totalHours: 128,
        monthHours: 42,
        continuousDays: 7,
        totalReservations: 56,
        points: 1250
      },
      actions: [
        { icon: 'el-icon-plus', label: '预约座位', color: '#409eff', bgColor: '#ecf5ff', handler: this.goReservation },
        { icon: 'el-icon-date', label: '学习打卡', color: '#67c23a', bgColor: '#f0f9ff', handler: this.goCheckin },
        { icon: 'el-icon-chat-dot-round', label: '学习社区', color: '#e6a23c', bgColor: '#fdf6ec', handler: this.goCommunity },
        { icon: 'el-icon-user', label: '个人中心', color: '#f56c6c', bgColor: '#fef0f0', handler: this.goProfile }
      ]
    };
  },
  computed: {
    ...mapGetters(["name", "avatar"])
  },
  created() {
    this.getMyReservations();
    this.checkTodayCheckin();
  },
  methods: {
    /** 获取我的预约 */
    getMyReservations() {
      this.reservationLoading = true;
      myReservations({ reservationStatus: "0,1", pageNum: 1, pageSize: 5 }).then(response => {
        this.reservationList = response.rows || [];
        this.reservationLoading = false;
      }).catch(() => {
        this.reservationLoading = false;
      });
    },
    /** 检查今日打卡 */
    checkTodayCheckin() {
      checkToday().then(response => {
        if (response.data) {
          this.actions[1].label = '已完成打卡';
          this.actions[1].handler = this.viewCheckins;
        }
      });
    },
    /** 签到 */
    handleCheckin(item) {
      this.$modal.confirm('确认签到座位 "' + item.seatCode + '"?').then(() => {
        checkinReservation(item.reservationId).then(() => {
          this.$modal.msgSuccess("签到成功");
          this.getMyReservations();
        });
      });
    },
    /** 签退 */
    handleCheckout(item) {
      this.$modal.confirm('确认签退座位 "' + item.seatCode + '"?').then(() => {
        checkoutReservation(item.reservationId).then(() => {
          this.$modal.msgSuccess("签退成功");
          this.getMyReservations();
        });
      });
    },
    /** 取消预约 */
    handleCancel(item) {
      this.$modal.prompt('请输入取消原因', '取消预约', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
      }).then(({ value }) => {
        cancelReservation(item.reservationId, value).then(() => {
          this.$modal.msgSuccess("取消成功");
          this.getMyReservations();
        });
      });
    },
    /** 查看更多 */
    viewMore(type) {
      if (type === 'reservation') {
        this.$router.push('/studyroom/my-reservation');
      } else if (type === 'stats') {
        this.$router.push('/studyroom/stats');
      }
    },
    /** 跳转到预约 */
    goReservation() {
      this.$router.push('/studyroom/reservation');
    },
    /** 跳转到打卡 */
    goCheckin() {
      this.$router.push('/studyroom/community');
    },
    /** 跳转到社区 */
    goCommunity() {
      this.$router.push('/studyroom/community');
    },
    /** 跳转到个人中心 */
    goProfile() {
      this.$router.push('/studyroom/profile');
    },
    /** 查看打卡记录 */
    viewCheckins() {
      this.$router.push('/studyroom/my-checkin');
    },
    /** 获取预约状态类型 */
    getReservationStatusType(status) {
      const map = {
        '0': 'warning',
        '1': 'success',
        '2': 'info',
        '3': 'danger',
        '4': 'info'
      };
      return map[status] || '';
    },
    /** 获取预约状态文本 */
    getReservationStatusText(status) {
      const map = {
        '0': '待签到',
        '1': '已签到',
        '2': '已完成',
        '3': '已取消',
        '4': '已过期'
      };
      return map[status] || '未知';
    },
    /** 格式化日期时间 */
    formatDateTime(time) {
      if (!time) return '';
      return this.parseTime(time, '{m}-{d} {h}:{i}');
    },
    /** 格式化时间 */
    formatTime(time) {
      if (!time) return '';
      return this.parseTime(time, '{h}:{i}');
    }
  }
};
</script>

<style scoped lang="scss">
.stat-card {
  display: flex;
  align-items: center;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.stat-icon i {
  font-size: 28px;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 5px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.list-item {
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.list-item:last-child {
  border-bottom: none;
}

.item-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.item-title {
  font-weight: bold;
  font-size: 14px;
}

.item-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.item-time {
  font-size: 13px;
  color: #909399;
}

.study-stats {
  padding: 10px 0;
}

.stat-row {
  display: flex;
  justify-content: space-between;
  padding: 12px 0;
  border-bottom: 1px dashed #f0f0f0;
}

.stat-row:last-child {
  border-bottom: none;
}

.stat-label {
  font-size: 14px;
  color: #606266;
}

.stat-value {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
}

.stat-value.primary {
  color: #f56c6c;
}

.action-item {
  text-align: center;
  padding: 20px;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
}

.action-item:hover {
  background-color: #f9f9f9;
  transform: translateY(-5px);
}

.action-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 10px;
}

.action-icon i {
  font-size: 24px;
}

.action-label {
  font-size: 14px;
  color: #606266;
}
</style>
