<template>
  <div class="app-container">
    <el-row :gutter="20">
      <!-- 左侧：帖子列表 -->
      <el-col :span="16">
        <el-card>
          <div slot="header" class="card-header">
            <el-radio-group v-model="queryParams.postType" size="small" @change="handleQuery">
              <el-radio-button label="">全部</el-radio-button>
              <el-radio-button label="1">经验分享</el-radio-button>
              <el-radio-button label="2">学习打卡</el-radio-button>
              <el-radio-button label="3">问题求助</el-radio-button>
              <el-radio-button label="4">资源分享</el-radio-button>
            </el-radio-group>
            <el-button type="primary" size="small" icon="el-icon-plus" @click="handleAdd">发帖</el-button>
          </div>

          <div v-loading="loading">
            <div v-for="post in postList" :key="post.postId" class="post-item" @click="handleView(post)">
              <div class="post-header">
                <div class="author-info">
                  <el-avatar :src="post.userAvatar" :size="40">{{ post.userName ? post.userName.charAt(0) : '' }}</el-avatar>
                  <div class="author-meta">
                    <div class="author-name">{{ post.userName }}</div>
                    <div class="post-time">{{ formatTime(post.createTime) }}</div>
                  </div>
                </div>
                <el-tag v-if="post.isTop === '1'" type="danger" size="mini" effect="dark">置顶</el-tag>
                <el-tag v-else-if="post.isEssence === '1'" type="warning" size="mini">精华</el-tag>
                <el-tag v-else :type="getPostTypeColor(post.postType)" size="mini">{{ getPostTypeText(post.postType) }}</el-tag>
              </div>

              <div class="post-title">{{ post.postTitle }}</div>
              <div class="post-content">{{ post.postContent }}</div>

              <div class="post-images" v-if="post.postImages">
                <el-image
                  v-for="(img, idx) in post.postImages.split(',').slice(0, 3)"
                  :key="idx"
                  :src="img"
                  :preview-src-list="post.postImages.split(',')"
                  fit="cover"
                  class="post-image"
                />
              </div>

              <div class="post-footer">
                <div class="post-stats">
                  <span class="stat-item">
                    <i class="el-icon-view"></i>
                    {{ post.viewCount || 0 }}
                  </span>
                  <span class="stat-item">
                    <i class="el-icon-star-off"></i>
                    {{ post.likeCount || 0 }}
                  </span>
                  <span class="stat-item">
                    <i class="el-icon-chat-dot-round"></i>
                    {{ post.commentCount || 0 }}
                  </span>
                </div>
                <div class="post-actions">
                  <el-button
                    size="mini"
                    :type="post.hasLiked ? 'warning' : 'text'"
                    :icon="post.hasLiked ? 'el-icon-star-on' : 'el-icon-star-off'"
                    @click.stop="handleLike(post)"
                  >{{ post.hasLiked ? '已赞' : '点赞' }}</el-button>
                </div>
              </div>
            </div>

            <pagination
              v-show="total>0"
              :total="total"
              :page.sync="queryParams.pageNum"
              :limit.sync="queryParams.pageSize"
              @pagination="getPostList"
            />
          </div>
        </el-card>
      </el-col>

      <!-- 右侧：打卡排行榜 -->
      <el-col :span="8">
        <el-card class="ranking-card">
          <div slot="header">
            <span><i class="el-icon-trophy" style="color: #f39c12;"></i> 打卡排行榜</span>
          </div>
          <div v-loading="rankingLoading">
            <div v-for="(item, index) in rankingList" :key="item.checkinId" class="ranking-item">
              <div class="ranking-number" :class="getRankingClass(index)">
                {{ index + 1 }}
              </div>
              <el-avatar :src="item.userAvatar" :size="35">{{ item.userName ? item.userName.charAt(0) : '' }}</el-avatar>
              <div class="ranking-info">
                <div class="ranking-name">{{ item.userName }}</div>
                <div class="ranking-days">连续 {{ item.continuousDays }} 天</div>
              </div>
              <el-tag type="success" size="mini" effect="plain">打卡 {{ item.checkinDays }} 次</el-tag>
            </div>
          </div>
        </el-card>

        <!-- 今日打卡 -->
        <el-card class="checkin-card" style="margin-top: 20px;">
          <div slot="header">
            <span><i class="el-icon-date" style="color: #67c23a;"></i> 学习打卡</span>
          </div>
          <div v-if="hasCheckin">
            <el-result icon="success" title="今日已打卡" :subTitle="'连续打卡 ' + continuousDays + ' 天'">
              <template slot="extra">
                <el-button type="primary" size="small" @click="viewMyCheckins">查看打卡记录</el-button>
              </template>
            </el-result>
          </div>
          <div v-else>
            <el-form :model="checkinForm" label-width="80px" size="small">
              <el-form-item label="学习内容">
                <el-input
                  v-model="checkinForm.studyContent"
                  type="textarea"
                  :rows="3"
                  placeholder="今天学习了什么？"
                  maxlength="200"
                  show-word-limit
                />
              </el-form-item>
              <el-form-item label="学习时长">
                <el-input-number
                  v-model="checkinForm.studyDuration"
                  :min="0"
                  :max="1440"
                  :step="30"
                  controls-position="right"
                />
                <span style="margin-left: 5px;">分钟</span>
              </el-form-item>
              <el-form-item label="心情状态">
                <el-radio-group v-model="checkinForm.moodStatus">
                  <el-radio-button label="1">😊 开心</el-radio-button>
                  <el-radio-button label="2">😌 平静</el-radio-button>
                  <el-radio-button label="3">😫 疲惫</el-radio-button>
                  <el-radio-button label="4">😰 焦虑</el-radio-button>
                </el-radio-group>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="handleCheckin" :loading="checkining" style="width: 100%;">
                  <i class="el-icon-check"></i> 立即打卡
                </el-button>
              </el-form-item>
            </el-form>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 发帖对话框 -->
    <el-dialog title="发布新帖" :visible.sync="postDialogVisible" width="600px">
      <el-form :model="postForm" :rules="postRules" ref="postForm" label-width="100px">
        <el-form-item label="帖子类型" prop="postType">
          <el-radio-group v-model="postForm.postType">
            <el-radio label="1">经验分享</el-radio>
            <el-radio label="2">学习打卡</el-radio>
            <el-radio label="3">问题求助</el-radio>
            <el-radio label="4">资源分享</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="帖子标题" prop="postTitle">
          <el-input v-model="postForm.postTitle" placeholder="请输入标题" maxlength="100" show-word-limit />
        </el-form-item>
        <el-form-item label="帖子内容" prop="postContent">
          <el-input
            v-model="postForm.postContent"
            type="textarea"
            :rows="8"
            placeholder="分享你的学习经验..."
            maxlength="1000"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="图片">
          <el-upload
            :action="uploadUrl"
            :headers="uploadHeaders"
            list-type="picture-card"
            :limit="9"
            :on-success="handleUploadSuccess"
            :on-remove="handleRemove"
          >
            <i class="el-icon-plus"></i>
          </el-upload>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="postDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitPost" :loading="submitting">发 布</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPost, addPost, likePost, unlikePost } from "@/api/studyroom/post";
import { getCheckinRanking, checkToday, todayCheckin } from "@/api/studyroom/checkin";
import { getToken } from "@/utils/auth";

export default {
  name: "StudyCommunity",
  data() {
    return {
      loading: false,
      rankingLoading: false,
      checkining: false,
      submitting: false,
      postList: [],
      rankingList: [],
      total: 0,
      hasCheckin: false,
      continuousDays: 0,
      postDialogVisible: false,
      uploadUrl: process.env.VUE_APP_BASE_API + "/common/upload",
      uploadHeaders: { Authorization: "Bearer " + getToken() },
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        postType: "",
        postStatus: "0"
      },
      checkinForm: {
        studyContent: null,
        studyDuration: 120,
        moodStatus: "1"
      },
      postForm: {
        postType: "1",
        postTitle: null,
        postContent: null,
        postImages: null
      },
      postRules: {
        postType: [{ required: true, message: "请选择帖子类型", trigger: "change" }],
        postTitle: [{ required: true, message: "请输入帖子标题", trigger: "blur" }],
        postContent: [{ required: true, message: "请输入帖子内容", trigger: "blur" }]
      }
    };
  },
  created() {
    this.getPostList();
    this.getRankingList();
    this.checkTodayStatus();
  },
  methods: {
    /** 查询帖子列表 */
    getPostList() {
      this.loading = true;
      listPost(this.queryParams).then(response => {
        this.postList = response.rows || [];
        this.total = response.total;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    /** 查询排行榜 */
    getRankingList() {
      this.rankingLoading = true;
      getCheckinRanking(10).then(response => {
        this.rankingList = response.data || [];
        this.rankingLoading = false;
      }).catch(() => {
        this.rankingLoading = false;
      });
    },
    /** 检查今日打卡状态 */
    checkTodayStatus() {
      checkToday().then(response => {
        this.hasCheckin = response.data === true;
        if (this.hasCheckin) {
          // 获取连续打卡天数
          this.continuousDays = this.$store.state.user.continuousDays || 0;
        }
      });
    },
    /** 查看帖子详情 */
    handleView(post) {
      // 这里可以跳转到帖子详情页
      console.log("查看帖子", post);
    },
    /** 发帖 */
    handleAdd() {
      this.resetPostForm();
      this.postDialogVisible = true;
    },
    /** 重置帖子表单 */
    resetPostForm() {
      this.postForm = {
        postType: "1",
        postTitle: null,
        postContent: null,
        postImages: null
      };
    },
    /** 提交帖子 */
    submitPost() {
      this.$refs.postForm.validate(valid => {
        if (valid) {
          this.submitting = true;
          addPost(this.postForm).then(response => {
            this.$modal.msgSuccess("发布成功");
            this.postDialogVisible = false;
            this.submitting = false;
            this.getPostList();
          }).catch(() => {
            this.submitting = false;
          });
        }
      });
    },
    /** 点赞 */
    handleLike(post) {
      if (post.hasLiked) {
        unlikePost(post.postId).then(() => {
          this.$modal.msgSuccess("取消点赞");
          this.getPostList();
        });
      } else {
        likePost(post.postId).then(() => {
          this.$modal.msgSuccess("点赞成功");
          this.getPostList();
        });
      }
    },
    /** 打卡 */
    handleCheckin() {
      this.checkining = true;
      todayCheckin(this.checkinForm).then(response => {
        this.$modal.msgSuccess("打卡成功！获得 " + response.data.pointsReward + " 积分");
        this.hasCheckin = true;
        this.continuousDays = response.data.continuousDays;
        this.checkining = false;
        this.getRankingList();
      }).catch(() => {
        this.checkining = false;
      });
    },
    /** 查看我的打卡 */
    viewMyCheckins() {
      this.$router.push('/studyroom/my-checkin');
    },
    /** 上传成功 */
    handleUploadSuccess(response, file, fileList) {
      if (response.code === 200) {
        if (!this.postForm.postImages) {
          this.postForm.postImages = response.url;
        } else {
          this.postForm.postImages += "," + response.url;
        }
      }
    },
    /** 删除图片 */
    handleRemove(file, fileList) {
      // 更新图片列表
      const urls = fileList.map(f => f.response ? f.response.url : f.url).filter(u => u);
      this.postForm.postImages = urls.join(",");
    },
    /** 搜索 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getPostList();
    },
    /** 获取帖子类型文本 */
    getPostTypeText(type) {
      const map = {
        "1": "经验分享",
        "2": "学习打卡",
        "3": "问题求助",
        "4": "资源分享"
      };
      return map[type] || "未知";
    },
    /** 获取帖子类型颜色 */
    getPostTypeColor(type) {
      const map = {
        "1": "primary",
        "2": "success",
        "3": "warning",
        "4": "info"
      };
      return map[type] || "";
    },
    /** 获取排名样式 */
    getRankingClass(index) {
      if (index === 0) return "ranking-gold";
      if (index === 1) return "ranking-silver";
      if (index === 2) return "ranking-bronze";
      return "";
    },
    /** 格式化时间 */
    formatTime(time) {
      if (!time) return "";
      const date = new Date(time);
      const now = new Date();
      const diff = now - date;

      if (diff < 60000) return "刚刚";
      if (diff < 3600000) return Math.floor(diff / 60000) + "分钟前";
      if (diff < 86400000) return Math.floor(diff / 3600000) + "小时前";
      if (diff < 604800000) return Math.floor(diff / 86400000) + "天前";

      return this.parseTime(time, "{y}-{m}-{d}");
    }
  }
};
</script>

<style scoped>
.post-item {
  padding: 15px 0;
  border-bottom: 1px solid #f0f0f0;
  cursor: pointer;
}

.post-item:last-child {
  border-bottom: none;
}

.post-item:hover {
  background-color: #f9f9f9;
}

.post-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.author-info {
  display: flex;
  align-items: center;
}

.author-meta {
  margin-left: 10px;
}

.author-name {
  font-weight: bold;
  font-size: 14px;
}

.post-time {
  font-size: 12px;
  color: #909399;
}

.post-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 8px;
}

.post-content {
  font-size: 14px;
  color: #606266;
  margin-bottom: 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
}

.post-images {
  display: flex;
  gap: 8px;
  margin-bottom: 10px;
}

.post-image {
  width: 80px;
  height: 80px;
  border-radius: 4px;
}

.post-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.post-stats {
  display: flex;
  gap: 15px;
}

.stat-item {
  font-size: 13px;
  color: #909399;
}

.stat-item i {
  margin-right: 3px;
}

.ranking-item {
  display: flex;
  align-items: center;
  padding: 10px 0;
  border-bottom: 1px solid #f0f0f0;
}

.ranking-number {
  width: 30px;
  height: 30px;
  line-height: 30px;
  text-align: center;
  font-weight: bold;
  border-radius: 50%;
  margin-right: 10px;
  background-color: #f0f0f0;
}

.ranking-gold {
  background-color: #ffd700;
  color: white;
}

.ranking-silver {
  background-color: #c0c0c0;
  color: white;
}

.ranking-bronze {
  background-color: #cd7f32;
  color: white;
}

.ranking-info {
  flex: 1;
  margin-left: 10px;
}

.ranking-name {
  font-weight: bold;
  font-size: 14px;
}

.ranking-days {
  font-size: 12px;
  color: #909399;
}
</style>
