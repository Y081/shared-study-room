<template>
  <div class="app-container">
    <!-- 统计概览卡片 -->
    <el-row :gutter="20" class="overview-cards">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #409EFF;">
              <i class="el-icon-date"></i>
            </div>
            <div class="stat-info">
              <div class="stat-label">今日预约</div>
              <div class="stat-value">{{ overview.todayReservations || 0 }}</div>
              <div class="stat-desc">本周: {{ overview.weekReservations || 0 }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #67C23A;">
              <i class="el-icon-check"></i>
            </div>
            <div class="stat-info">
              <div class="stat-label">今日打卡</div>
              <div class="stat-value">{{ overview.todayCheckins || 0 }}</div>
              <div class="stat-desc">活跃用户: {{ overview.activeUsers || 0 }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #E6A23C;">
              <i class="el-icon-user"></i>
            </div>
            <div class="stat-info">
              <div class="stat-label">当前在座</div>
              <div class="stat-value">{{ overview.currentUsers || 0 }}</div>
              <div class="stat-desc">总用户: {{ overview.totalUsers || 0 }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #F56C6C;">
              <i class="el-icon-data-line"></i>
            </div>
            <div class="stat-info">
              <div class="stat-label">学习室使用率</div>
              <div class="stat-value">{{ overview.roomUsageRate || 0 }}%</div>
              <div class="stat-desc">本月预约: {{ overview.monthReservations || 0 }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 预约趋势图 -->
      <el-col :span="12">
        <el-card>
          <div slot="header" class="card-header">
            <span>预约趋势（近30天）</span>
            <el-radio-group v-model="trendDays" size="small" @change="loadTrendData">
              <el-radio-button :label="7">近7天</el-radio-button>
              <el-radio-button :label="30">近30天</el-radio-button>
            </el-radio-group>
          </div>
          <div ref="reservationTrendChart" style="height: 300px;"></div>
        </el-card>
      </el-col>

      <!-- 打卡趋势图 -->
      <el-col :span="12">
        <el-card>
          <div slot="header" class="card-header">
            <span>打卡趋势（近30天）</span>
          </div>
          <div ref="checkinTrendChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 学习室预约统计 -->
      <el-col :span="8">
        <el-card>
          <div slot="header">
            <span>学习室预约统计</span>
          </div>
          <div ref="roomChart" style="height: 300px;"></div>
        </el-card>
      </el-col>

      <!-- 时段预约分布 -->
      <el-col :span="8">
        <el-card>
          <div slot="header">
            <span>时段预约分布</span>
          </div>
          <div ref="timeChart" style="height: 300px;"></div>
        </el-card>
      </el-col>

      <!-- 学习室使用率 -->
      <el-col :span="8">
        <el-card>
          <div slot="header">
            <span>学习室使用率</span>
          </div>
          <div ref="usageChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 排行榜 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 打卡排行榜 -->
      <el-col :span="12">
        <el-card>
          <div slot="header">
            <span>学习打卡排行榜</span>
          </div>
          <el-table :data="checkinRanking" style="width: 100%" max-height="300">
            <el-table-column type="index" label="排名" width="80">
              <template slot-scope="scope">
                <el-tag v-if="scope.$index === 0" type="warning" effect="dark">1</el-tag>
                <el-tag v-else-if="scope.$index === 1" type="success" effect="plain">2</el-tag>
                <el-tag v-else-if="scope.$index === 2" type="info" effect="plain">3</el-tag>
                <span v-else>{{ scope.$index + 1 }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="userName" label="用户" width="120"></el-table-column>
            <el-table-column prop="checkinDays" label="打卡天数" sortable></el-table-column>
            <el-table-column prop="totalDuration" label="总时长(分钟)" sortable>
              <template slot-scope="scope">
                {{ Math.floor(scope.row.totalDuration / 60) }}小时{{ scope.row.totalDuration % 60 }}分
              </template>
            </el-table-column>
            <el-table-column prop="maxContinuousDays" label="最长连续" sortable></el-table-column>
          </el-table>
        </el-card>
      </el-col>

      <!-- 积分排行榜 -->
      <el-col :span="12">
        <el-card>
          <div slot="header">
            <span>积分排行榜</span>
          </div>
          <el-table :data="pointsRanking" style="width: 100%" max-height="300">
            <el-table-column type="index" label="排名" width="80">
              <template slot-scope="scope">
                <el-tag v-if="scope.$index === 0" type="warning" effect="dark">1</el-tag>
                <el-tag v-else-if="scope.$index === 1" type="success" effect="plain">2</el-tag>
                <el-tag v-else-if="scope.$index === 2" type="info" effect="plain">3</el-tag>
                <span v-else>{{ scope.$index + 1 }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="userName" label="用户" width="120"></el-table-column>
            <el-table-column prop="totalPoints" label="总积分" sortable>
              <template slot-scope="scope">
                <el-tag type="success">{{ scope.row.totalPoints }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="userLevel" label="等级" sortable></el-table-column>
            <el-table-column prop="checkinDays" label="打卡天数" sortable></el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as api from '@/api/studyroom/statistics'
import * as echarts from 'echarts'

export default {
  name: 'Statistics',
  data() {
    return {
      overview: {},
      trendDays: 30,
      reservationTrendData: [],
      checkinTrendData: [],
      roomStats: [],
      timeStats: [],
      usageStats: [],
      checkinRanking: [],
      pointsRanking: [],
      charts: {
        reservationTrend: null,
        checkinTrend: null,
        room: null,
        time: null,
        usage: null
      }
    }
  },
  mounted() {
    this.loadData()
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize)
    Object.values(this.charts).forEach(chart => chart && chart.dispose())
  },
  methods: {
    loadData() {
      this.loadOverview()
      this.loadTrendData()
      this.loadRoomStats()
      this.loadTimeStats()
      this.loadUsageStats()
      this.loadRankings()
    },

    loadOverview() {
      api.getOverview().then(response => {
        this.overview = response.data || {}
      }).catch(error => {
        console.error('加载概览数据失败:', error)
        this.overview = {}
      })
    },

    loadTrendData() {
      api.getReservationTrend(this.trendDays).then(response => {
        this.reservationTrendData = response.data || []
        this.initReservationTrendChart()
      }).catch(error => {
        console.error('加载预约趋势失败:', error)
        this.reservationTrendData = []
      })

      api.getCheckinTrend(this.trendDays).then(response => {
        this.checkinTrendData = response.data || []
        this.initCheckinTrendChart()
      }).catch(error => {
        console.error('加载打卡趋势失败:', error)
        this.checkinTrendData = []
      })
    },

    loadRoomStats() {
      console.log('========== 开始加载学习室统计 ==========')
      api.getReservationByRoom().then(response => {
        console.log('API响应:', response)
        console.log('response.data:', response.data)
        console.log('response.data类型:', typeof response.data)
        console.log('response.data是否为数组:', Array.isArray(response.data))
        this.roomStats = response.data || []
        console.log('this.roomStats:', this.roomStats)
        console.log('this.roomStats长度:', this.roomStats.length)
        if (this.roomStats.length > 0) {
          console.log('第一条数据:', this.roomStats[0])
        }
        this.initRoomChart()
      }).catch(error => {
        console.error('加载学习室统计失败:', error)
        this.roomStats = []
      })
    },

    loadTimeStats() {
      api.getReservationByTime().then(response => {
        this.timeStats = response.data || []
        this.initTimeChart()
      }).catch(error => {
        console.error('加载时段统计失败:', error)
        this.timeStats = []
      })
    },

    loadUsageStats() {
      api.getRoomUsage().then(response => {
        this.usageStats = response.data || []
        this.initUsageChart()
      }).catch(error => {
        console.error('加载使用率统计失败:', error)
        this.usageStats = []
      })
    },

    loadRankings() {
      api.getCheckinRanking(10).then(response => {
        this.checkinRanking = response.data || []
      }).catch(error => {
        console.error('加载打卡排行榜失败:', error)
        this.checkinRanking = []
      })

      api.getPointsRanking(10).then(response => {
        this.pointsRanking = response.data || []
      }).catch(error => {
        console.error('加载积分排行榜失败:', error)
        this.pointsRanking = []
      })
    },

    initReservationTrendChart() {
      const chart = echarts.init(this.$refs.reservationTrendChart)

      if (!this.reservationTrendData || this.reservationTrendData.length === 0) {
        chart.setOption({
          title: {
            text: '暂无数据',
            left: 'center',
            top: 'center',
            textStyle: {
              color: '#999',
              fontSize: 14
            }
          }
        })
        this.charts.reservationTrend = chart
        return
      }

      const dates = this.reservationTrendData.map(item => item.date)
      const counts = this.reservationTrendData.map(item => item.count)

      chart.setOption({
        tooltip: {
          trigger: 'axis'
        },
        xAxis: {
          type: 'category',
          data: dates,
          axisLabel: {
            rotate: 45,
            fontSize: 10
          }
        },
        yAxis: {
          type: 'value',
          name: '预约数'
        },
        series: [{
          data: counts,
          type: 'line',
          smooth: true,
          areaStyle: {
            color: 'rgba(64, 158, 255, 0.1)'
          },
          itemStyle: {
            color: '#409EFF'
          }
        }]
      })

      this.charts.reservationTrend = chart
    },

    initCheckinTrendChart() {
      const chart = echarts.init(this.$refs.checkinTrendChart)

      if (!this.checkinTrendData || this.checkinTrendData.length === 0) {
        chart.setOption({
          title: {
            text: '暂无打卡数据',
            left: 'center',
            top: 'center',
            textStyle: {
              color: '#999',
              fontSize: 14
            }
          }
        })
        this.charts.checkinTrend = chart
        return
      }

      const dates = this.checkinTrendData.map(item => item.date)
      const counts = this.checkinTrendData.map(item => item.count)

      chart.setOption({
        tooltip: {
          trigger: 'axis'
        },
        xAxis: {
          type: 'category',
          data: dates,
          axisLabel: {
            rotate: 45,
            fontSize: 10
          }
        },
        yAxis: {
          type: 'value',
          name: '打卡数'
        },
        series: [{
          data: counts,
          type: 'bar',
          itemStyle: {
            color: '#67C23A'
          }
        }]
      })

      this.charts.checkinTrend = chart
    },

    initRoomChart() {
      console.log('========== 初始化学习室图表 ==========')
      console.log('this.$refs.roomChart:', this.$refs.roomChart)

      const chart = echarts.init(this.$refs.roomChart)

      if (!this.roomStats || this.roomStats.length === 0) {
        console.log('学习室统计数据为空，显示"暂无数据"')
        chart.setOption({
          title: {
            text: '暂无数据',
            left: 'center',
            top: 'center',
            textStyle: {
              color: '#999',
              fontSize: 14
            }
          }
        })
        this.charts.room = chart
        return
      }

      console.log('准备渲染图表，数据条数:', this.roomStats.length)
      const roomNames = this.roomStats.map(item => item.roomName || '未知')
      const counts = this.roomStats.map(item => item.reservationCount || 0)

      console.log('roomNames:', roomNames)
      console.log('counts:', counts)

      chart.setOption({
        tooltip: {
          trigger: 'item'
        },
        xAxis: {
          type: 'category',
          data: roomNames,
          axisLabel: {
            fontSize: 10
          }
        },
        yAxis: {
          type: 'value',
          name: '预约数'
        },
        series: [{
          data: counts,
          type: 'bar',
          itemStyle: {
            color: '#E6A23C'
          }
        }]
      })

      this.charts.room = chart
      console.log('学习室图表初始化完成')
    },

    initTimeChart() {
      const chart = echarts.init(this.$refs.timeChart)

      if (!this.timeStats || this.timeStats.length === 0) {
        chart.setOption({
          title: {
            text: '暂无数据',
            left: 'center',
            top: 'center',
            textStyle: {
              color: '#999',
              fontSize: 14
            }
          }
        })
        this.charts.time = chart
        return
      }

      const times = this.timeStats.map(item => (item.hour || 0) + ':00')
      const counts = this.timeStats.map(item => item.count || 0)

      chart.setOption({
        tooltip: {
          trigger: 'axis'
        },
        xAxis: {
          type: 'category',
          data: times
        },
        yAxis: {
          type: 'value',
          name: '预约数'
        },
        series: [{
          data: counts,
          type: 'line',
          smooth: true,
          areaStyle: {},
          itemStyle: {
            color: '#909399'
          }
        }]
      })

      this.charts.time = chart
    },

    initUsageChart() {
      const chart = echarts.init(this.$refs.usageChart)

      if (!this.usageStats || this.usageStats.length === 0) {
        chart.setOption({
          title: {
            text: '暂无数据',
            left: 'center',
            top: 'center',
            textStyle: {
              color: '#999',
              fontSize: 14
            }
          }
        })
        this.charts.usage = chart
        return
      }

      const roomNames = this.usageStats.map(item => item.roomName || '未知')
      const rates = this.usageStats.map(item => parseFloat(item.usageRate || 0))

      chart.setOption({
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        xAxis: {
          type: 'category',
          data: roomNames,
          axisLabel: {
            fontSize: 10
          }
        },
        yAxis: {
          type: 'value',
          name: '使用率(%)',
          max: 100
        },
        series: [{
          data: rates,
          type: 'bar',
          itemStyle: {
            color: function(params) {
              const colors = ['#5470C6', '#91CC75', '#FAC858', '#EE6666']
              return colors[params.dataIndex % colors.length]
            }
          }
        }]
      })

      this.charts.usage = chart
    },

    handleResize() {
      Object.values(this.charts).forEach(chart => chart && chart.resize())
    }
  }
}
</script>

<style scoped>
.overview-cards {
  margin-bottom: 20px;
}

.stat-card {
  height: 120px;
}

.stat-content {
  display: flex;
  align-items: center;
  height: 100%;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: #fff;
  margin-right: 15px;
}

.stat-info {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.stat-desc {
  font-size: 12px;
  color: #C0C4CC;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
