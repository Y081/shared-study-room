<template>
  <div class="app-container">
    <!-- 打卡操作卡片 -->
    <el-card class="checkin-action-card mb20">
      <div class="checkin-action-content">
        <div class="checkin-info">
          <div class="checkin-status" :class="{ 'checked': stats.todayChecked }">
            <i :class="stats.todayChecked ? 'el-icon-success' : 'el-icon-time'"></i>
          </div>
          <div class="checkin-text">
            <div class="checkin-title">{{ stats.todayChecked ? '今日已打卡' : '今日未打卡' }}</div>
            <div class="checkin-desc">{{ stats.todayChecked ? '继续保持！' : '点击按钮完成打卡' }}</div>
          </div>
        </div>
        <el-button
          v-if="!stats.todayChecked"
          type="primary"
          size="large"
          icon="el-icon-check"
          @click="handleCheckin"
          :loading="checkinLoading"
          class="checkin-btn"
        >
          立即打卡
        </el-button>
        <div v-else class="checked-status">
          <i class="el-icon-success"></i>
          <span>已完成</span>
        </div>
      </div>
    </el-card>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="mb20">
      <el-col :span="6">
        <el-card class="stats-card total-card">
          <div class="stats-item">
            <i class="el-icon-date stats-icon"></i>
            <div class="stats-content">
              <div class="stats-value">{{ stats.totalDays }}</div>
              <div class="stats-label">累计打卡天数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card continuous-card">
          <div class="stats-item">
            <i class="el-icon-fire stats-icon"></i>
            <div class="stats-content">
              <div class="stats-value">{{ stats.continuousDays }}</div>
              <div class="stats-label">连续打卡天数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card time-card">
          <div class="stats-item">
            <i class="el-icon-time stats-icon"></i>
            <div class="stats-content">
              <div class="stats-value">{{ formatTime(stats.todayTime) }}</div>
              <div class="stats-label">今日学习时长</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card week-card">
          <div class="stats-item">
            <i class="el-icon-trophy stats-icon"></i>
            <div class="stats-content">
              <div class="stats-value">{{ formatTime(stats.weekTime) }}</div>
              <div class="stats-label">本周学习时长</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 本月打卡日历 -->
    <el-card class="calendar-card mb20">
      <div slot="header" class="card-header">
        <span>本月打卡日历</span>
        <span class="calendar-stats">本月已打卡 {{ monthStats.checkedDays }}/{{ monthStats.totalDays }} 天</span>
      </div>
      <div class="calendar-wrapper">
        <div class="calendar-weekdays">
          <div v-for="day in weekDays" :key="day" class="weekday">{{ day }}</div>
        </div>
        <div class="calendar-days">
          <div
            v-for="(day, index) in calendarDays"
            :key="index"
            class="calendar-day"
            :class="{
              'other-month': day.otherMonth,
              'checked': day.checked,
              'today': day.isToday,
              'disabled': day.disabled
            }"
          >
            <span class="day-number">{{ day.day }}</span>
            <i v-if="day.checked" class="el-icon-success check-icon"></i>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 打卡记录列表 -->
    <el-card class="record-card">
      <div slot="header" class="clearfix">
        <span>打卡记录</span>
        <el-button style="float: right;" size="small" @click="handleRefresh" icon="el-icon-refresh">刷新</el-button>
      </div>

      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="80px" class="mb10">
        <el-form-item label="日期范围">
          <el-date-picker
            v-model="dateRange"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="yyyy-MM-dd"
            style="width: 240px;"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table v-loading="loading" :data="checkinList">
        <el-table-column label="打卡日期" align="center" prop="checkinDate" width="110">
          <template slot-scope="scope">
            {{ formatDate(scope.row.checkinDate) }}
          </template>
        </el-table-column>
        <el-table-column label="打卡时间" align="center" prop="checkinTime" width="100">
          <template slot-scope="scope">
            {{ formatDateTime(scope.row.checkinTime) }}
          </template>
        </el-table-column>
        <el-table-column label="学习时长" align="center" prop="studyDuration" width="100">
          <template slot-scope="scope">
            {{ formatDuration(scope.row.studyDuration) }}
          </template>
        </el-table-column>
        <el-table-column label="学习内容" align="center" prop="studyContent" :show-overflow-tooltip="true" min-width="150">
          <template slot-scope="scope">
            {{ scope.row.studyContent || '-' }}
          </template>
        </el-table-column>
        <el-table-column label="心情状态" align="center" prop="moodStatus" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.moodStatus === '1'" type="success">开心</el-tag>
            <el-tag v-else-if="scope.row.moodStatus === '2'" type="info">平静</el-tag>
            <el-tag v-else-if="scope.row.moodStatus === '3'" type="warning">疲惫</el-tag>
            <el-tag v-else-if="scope.row.moodStatus === '4'" type="danger">焦虑</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="积分奖励" align="center" prop="pointsReward" width="90">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.pointsReward" type="primary" size="small">+{{ scope.row.pointsReward }}</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="连续天数" align="center" prop="continuousDays" width="90" />
        <el-table-column label="操作" align="center" width="80">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-view"
              @click="handleDetail(scope.row)"
            >详情</el-button>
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
    </el-card>

    <!-- 打卡详情对话框 -->
    <el-dialog title="打卡详情" :visible.sync="detailOpen" width="600px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="打卡日期" :span="2">{{ formatDate(detail.checkinDate) }}</el-descriptions-item>
        <el-descriptions-item label="打卡时间">{{ formatDateTime(detail.checkinTime) }}</el-descriptions-item>
        <el-descriptions-item label="学习时长">{{ formatDuration(detail.studyDuration) }}</el-descriptions-item>
        <el-descriptions-item label="心情状态">
          <el-tag v-if="detail.moodStatus === '1'" type="success">开心</el-tag>
          <el-tag v-else-if="detail.moodStatus === '2'" type="info">平静</el-tag>
          <el-tag v-else-if="detail.moodStatus === '3'" type="warning">疲惫</el-tag>
          <el-tag v-else-if="detail.moodStatus === '4'" type="danger">焦虑</el-tag>
          <span v-else>-</span>
        </el-descriptions-item>
        <el-descriptions-item label="积分奖励">
          <el-tag v-if="detail.pointsReward" type="primary">+{{ detail.pointsReward }}</el-tag>
          <span v-else>0</span>
        </el-descriptions-item>
        <el-descriptions-item label="连续天数">{{ detail.continuousDays || 0 }} 天</el-descriptions-item>
        <el-descriptions-item label="学习内容" :span="2">{{ detail.studyContent || '未填写' }}</el-descriptions-item>
        <el-descriptions-item label="打卡时间" :span="2">{{ parseTime(detail.createTime) || '-' }}</el-descriptions-item>
      </el-descriptions>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { myCheckins, getCheckin, checkToday, todayCheckin } from "@/api/studyroom/checkin";
import { parseTime } from "@/utils/ruoyi";

export default {
  name: "MyCheckin",
  data() {
    return {
      loading: false,
      checkinLoading: false,
      total: 0,
      checkinList: [],
      dateRange: [],
      detailOpen: false,
      detail: {},
      queryParams: {
        pageNum: 1,
        pageSize: 10
      },
      stats: {
        todayChecked: false,
        continuousDays: 0,
        totalDays: 0,
        todayTime: 0,
        weekTime: 0
      },
      monthStats: {
        checkedDays: 0,
        totalDays: 0
      },
      calendarDays: [],
      weekDays: ['日', '一', '二', '三', '四', '五', '六']
    };
  },
  created() {
    // 先检查今日打卡状态，再获取列表
    this.checkTodayStatus();
    this.getList();
    this.calculateStats();
    this.generateCalendar();
  },
  methods: {
    parseTime,
    /** 查询打卡列表 */
    getList() {
      this.loading = true;
      const params = {
        ...this.queryParams,
        params: {
          beginDate: this.dateRange && this.dateRange.length > 0 ? this.dateRange[0] : null,
          endDate: this.dateRange && this.dateRange.length > 1 ? this.dateRange[1] : null
        }
      };
      myCheckins(params).then(response => {
        this.checkinList = response.rows;
        this.total = response.total;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    /** 检查今日是否已打卡 */
    checkTodayStatus() {
      checkToday().then(response => {
        if (response.data) {
          this.stats.todayChecked = response.data.checked === true;
          // 连续天数改为前端计算
          this.calculateContinuousDays();
          this.stats.totalDays = response.data.totalDays || 0;
        }
      });
    },
    /** 点击打卡 */
    handleCheckin() {
      this.$modal.confirm('确认完成打卡吗？').then(() => {
        this.checkinLoading = true;
        todayCheckin({}).then(response => {
          this.$modal.msgSuccess('打卡成功！获得' + (response.data?.points || 10) + '积分奖励');
          this.checkinLoading = false;
          this.stats.todayChecked = true;
          this.getList();
          this.calculateStats();
          this.generateCalendar();
        }).catch(() => {
          this.checkinLoading = false;
        });
      }).catch(() => {});
    },
    /** 计算统计信息 */
    calculateStats() {
      // 获取所有打卡记录来统计时长
      myCheckins({ pageNum: 1, pageSize: 10000 }).then(response => {
        const allCheckins = response.rows || [];
        const today = new Date();
        const todayStr = this.formatDateShort(today);

        // 今日学习时长（分钟）
        this.stats.todayTime = allCheckins
          .filter(item => {
            const dateStr = this.formatDateShort(new Date(item.checkinDate));
            return dateStr === todayStr;
          })
          .reduce((sum, item) => sum + (item.studyDuration || 0), 0);

        // 本周学习时长
        const weekAgo = new Date(today.getTime() - 7 * 24 * 60 * 60 * 1000);
        this.stats.weekTime = allCheckins
          .filter(item => {
            if (!item.checkinDate) return false;
            const checkinDate = new Date(item.checkinDate);
            return checkinDate >= weekAgo && checkinDate <= today;
          })
          .reduce((sum, item) => sum + (item.studyDuration || 0), 0);
      });
    },
    /** 计算连续打卡天数 */
    calculateContinuousDays() {
      myCheckins({ pageNum: 1, pageSize: 10000 }).then(response => {
        const allCheckins = response.rows || [];
        if (allCheckins.length === 0) {
          this.stats.continuousDays = 0;
          return;
        }

        // 获取所有打卡日期
        const dates = allCheckins
          .map(item => this.formatDateShort(new Date(item.checkinDate)))
          .filter(date => date)
          .sort(); // 按日期升序排序

        const uniqueDates = [...new Set(dates)]; // 去重
        if (uniqueDates.length === 0) {
          this.stats.continuousDays = 0;
          return;
        }

        // 计算连续天数
        let continuousDays = 0;
        const today = new Date();
        const todayStr = this.formatDateShort(today);

        // 从今天开始向前检查
        let checkDate = new Date();

        for (let i = 0; i < 365; i++) { // 最多检查一年
          const dateStr = this.formatDateShort(checkDate);
          if (uniqueDates.includes(dateStr)) {
            continuousDays++;
            checkDate.setDate(checkDate.getDate() - 1);
          } else {
            // 如果是今天没打卡，从昨天开始检查
            if (i === 0 && !uniqueDates.includes(todayStr)) {
              checkDate.setDate(checkDate.getDate() - 1);
              // 继续循环检查昨天
              continue;
            }
            break;
          }
        }

        this.stats.continuousDays = continuousDays;
      });
    },
    /** 生成日历 */
    generateCalendar() {
      const today = new Date();
      const year = today.getFullYear();
      const month = today.getMonth();

      // 获取本月第一天和最后一天
      const firstDay = new Date(year, month, 1);
      const lastDay = new Date(year, month + 1, 0);

      // 获取本月所有打卡日期
      myCheckins({ pageNum: 1, pageSize: 10000 }).then(response => {
        const allCheckins = response.rows || [];
        const checkedDates = new Set();
        let monthCheckedDays = 0;

        allCheckins.forEach(item => {
          if (item.checkinDate) {
            const date = new Date(item.checkinDate);
            if (date.getMonth() === month && date.getFullYear() === year) {
              checkedDates.add(date.getDate());
              monthCheckedDays++;
            }
          }
        });

        this.monthStats.checkedDays = monthCheckedDays;
        this.monthStats.totalDays = lastDay.getDate();

        // 生成日历天数
        const days = [];
        const startDayOfWeek = firstDay.getDay();

        // 填充月初空白
        for (let i = 0; i < startDayOfWeek; i++) {
          days.push({ day: '', otherMonth: true, disabled: true });
        }

        // 填充本月日期
        for (let i = 1; i <= lastDay.getDate(); i++) {
          const isToday = i === today.getDate();
          const isChecked = checkedDates.has(i);
          days.push({
            day: i,
            checked: isChecked,
            isToday: isToday,
            otherMonth: false,
            disabled: false
          });
        }

        this.calendarDays = days;
      });
    },
    /** 详情 */
    handleDetail(row) {
      const checkinId = row.checkinId;
      getCheckin(checkinId).then(response => {
        this.detail = response.data;
        this.detailOpen = true;
      });
    },
    /** 搜索 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置 */
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 刷新 */
    handleRefresh() {
      this.getList();
      this.checkTodayStatus();
      this.calculateStats();
      this.generateCalendar();
    },
    /** 格式化日期（短格式） */
    formatDateShort(date) {
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      return `${year}-${month}-${day}`;
    },
    /** 格式化日期 */
    formatDate(date) {
      if (!date) return '-';
      if (typeof date === 'string') {
        return date.substring(0, 10);
      }
      const d = new Date(date);
      const year = d.getFullYear();
      const month = String(d.getMonth() + 1).padStart(2, '0');
      const day = String(d.getDate()).padStart(2, '0');
      return `${year}-${month}-${day}`;
    },
    /** 格式化时间 */
    formatDateTime(time) {
      if (!time) return '-';
      if (typeof time === 'string') {
        return time.substring(11, 16);
      }
      const date = new Date(time);
      const hours = String(date.getHours()).padStart(2, '0');
      const minutes = String(date.getMinutes()).padStart(2, '0');
      return `${hours}:${minutes}`;
    },
    /** 格式化时长（分钟转为小时分钟） */
    formatDuration(minutes) {
      if (!minutes || minutes === 0) return '0分钟';
      const hours = Math.floor(minutes / 60);
      const mins = minutes % 60;
      if (hours > 0 && mins > 0) {
        return `${hours}小时${mins}分`;
      } else if (hours > 0) {
        return `${hours}小时`;
      }
      return `${mins}分钟`;
    },
    /** 格式化学习时长统计（分钟） */
    formatTime(minutes) {
      if (!minutes || minutes === 0) return '0分钟';
      const hours = Math.floor(minutes / 60);
      const mins = minutes % 60;
      if (hours > 0 && mins > 0) {
        return `${hours}h${mins}m`;
      } else if (hours > 0) {
        return `${hours}h`;
      }
      return `${mins}m`;
    }
  }
};
</script>

<style scoped>
.mb20 {
  margin-bottom: 20px;
}

.checkin-action-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
}

.checkin-action-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 0;
}

.checkin-info {
  display: flex;
  align-items: center;
}

.checkin-status {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.checkin-status i {
  font-size: 30px;
  color: #ffffff;
}

.checkin-text {
  color: #ffffff;
}

.checkin-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 5px;
}

.checkin-desc {
  font-size: 14px;
  opacity: 0.9;
}

.checkin-btn {
  height: 50px;
  font-size: 18px;
  padding: 0 40px;
}

.checked-status {
  display: flex;
  align-items: center;
  gap: 8px;
  height: 50px;
  padding: 0 40px;
  color: #ffffff;
  font-size: 18px;
  font-weight: bold;
}

.checked-status i {
  font-size: 24px;
}

.stats-card {
  border: none;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  height: 100px;
}

.stats-item {
  display: flex;
  align-items: center;
  height: 100%;
  padding: 0 20px;
}

.stats-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 24px;
}

.total-card .stats-icon {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #ffffff;
}

.continuous-card .stats-icon {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  color: #ffffff;
}

.time-card .stats-icon {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  color: #ffffff;
}

.week-card .stats-icon {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  color: #ffffff;
}

.stats-content {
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

.calendar-card {
  border: none;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
  color: #303133;
}

.calendar-stats {
  font-size: 14px;
  color: #67c23a;
  font-weight: normal;
}

.calendar-wrapper {
  padding: 10px 0;
}

.calendar-weekdays {
  display: flex;
  margin-bottom: 3px;
}

.weekday {
  flex: 1;
  text-align: center;
  font-weight: normal;
  color: #909399;
  padding: 3px 0;
  font-size: 12px;
}

.calendar-days {
  display: flex;
  flex-wrap: wrap;
}

.calendar-day {
  width: 8%;
  aspect-ratio: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  margin-bottom: 2px;
  position: relative;
}

.day-number {
  font-size: 12px;
  font-weight: normal;
  color: #606266;
}

.calendar-day.other-month {
  opacity: 0.3;
}

.calendar-day.checked {
  background: linear-gradient(135deg, #67c23a 0%, #85ce61 100%);
}

.calendar-day.checked .day-number {
  color: #ffffff;
}

.calendar-day.today {
  border: 2px solid #409eff;
}

.calendar-day.disabled {
  opacity: 0.3;
}

.check-icon {
  position: absolute;
  bottom: 1px;
  font-size: 8px;
  color: #ffffff;
}

.record-card {
  border: none;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.mb10 {
  margin-bottom: 10px;
}
</style>
