<template>
  <div class="app-container">
    <el-page-header @back="goBack" content="帖子详情" style="margin-bottom: 20px" />

    <!-- 帖子详情 -->
    <el-card v-if="postDetail">
      <div slot="header">
        <span style="font-size: 18px; font-weight: bold;">{{ postDetail.postTitle }}</span>
        <el-tag style="margin-left: 10px" size="small">{{ getPostTypeName(postDetail.postType) }}</el-tag>
      </div>
      <div style="margin: 15px 0; color: #909399; font-size: 14px;">
        <span style="margin-right: 20px;"><i class="el-icon-user"></i> {{ postDetail.userName }}</span>
        <span style="margin-right: 20px;"><i class="el-icon-time"></i> {{ formatDateTime(postDetail.createTime) }}</span>
        <span><i class="el-icon-view"></i> {{ postDetail.viewCount }} 次浏览</span>
      </div>
      <div style="font-size: 16px; line-height: 1.8; color: #606266; min-height: 100px;">
        {{ postDetail.postContent }}
      </div>
      <div style="margin-top: 20px; padding-top: 20px; border-top: 1px solid #EBEEF5;">
        <el-button type="primary" icon="el-icon-thumb" size="small" @click="handleLikePost">
          点赞 ({{ postDetail.likeCount }})
        </el-button>
        <el-button type="success" icon="el-icon-chat-dot-round" size="small">
          评论 ({{ commentList.length }})
        </el-button>
      </div>
    </el-card>

    <!-- 发表评论 -->
    <el-card style="margin-top: 20px">
      <div slot="header"><span>发表评论</span></div>
      <el-form :model="commentForm" ref="commentForm" :rules="commentRules">
        <el-form-item prop="commentContent">
          <el-input type="textarea" v-model="commentForm.commentContent" placeholder="请输入评论内容..." :rows="4" maxlength="500" show-word-limit />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitComment" :loading="submitting">发表评论</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 评论列表 -->
    <el-card style="margin-top: 20px" v-loading="commentLoading">
      <div slot="header"><span>全部评论 ({{ commentList.length }})</span></div>
      <div v-if="commentList.length > 0">
        <div v-for="comment in commentList" :key="comment.commentId" style="padding: 20px 0; border-bottom: 1px solid #EBEEF5">
          <div style="display: flex">
            <el-avatar :size="40" :src="comment.userAvatar || defaultAvatar" />
            <div style="flex: 1; margin-left: 15px">
              <div style="margin-bottom: 8px">
                <span style="font-weight: bold; color: #303133">{{ comment.userName }}</span>
                <span style="font-size: 12px; color: #909399; margin-left: 10px">{{ formatDateTime(comment.createTime) }}</span>
              </div>
              <div style="color: #606266; line-height: 1.6; margin-bottom: 10px">{{ comment.commentContent }}</div>
              <div>
                <el-button type="text" size="mini" icon="el-icon-thumb" @click="handleLikeComment(comment)">
                  {{ comment.likeCount > 0 ? comment.likeCount : '赞' }}
                </el-button>
                <el-button type="text" size="mini" icon="el-icon-chat-dot-round" @click="showReplyInput(comment)">回复</el-button>
              </div>
              <div v-if="replyVisible && replyTo && replyTo.commentId === comment.commentId" style="margin-top: 10px; padding: 10px; background-color: #F5F7FA; border-radius: 4px">
                <el-input type="textarea" v-model="replyContent" :placeholder="'回复 @' + comment.userName" :rows="3" maxlength="200" show-word-limit />
                <div style="margin-top: 10px; text-align: right">
                  <el-button type="primary" size="small" @click="submitReply(comment)" :loading="submitting">发送</el-button>
                  <el-button size="small" @click="cancelReply">取消</el-button>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
      <el-empty v-else description="暂无评论，快来抢沙发吧~" />
    </el-card>
  </div>
</template>

<script>
import { getPost, addPostLike } from "@/api/studyroom/post";
import { getCommentsByPostId, addComment, likeComment, unlikeComment } from "@/api/studyroom/comment";
import { formatDateTime } from "@/utils/datetime";

export default {
  name: "CommunityDetail",
  data() {
    return {
      postId: null,
      postDetail: null,
      commentList: [],
      commentLoading: false,
      submitting: false,
      defaultAvatar: 'https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png',
      commentForm: { commentContent: '' },
      commentRules: {
        commentContent: [
          { required: true, message: '请输入评论内容', trigger: 'blur' },
          { min: 5, max: 500, message: '长度在 5 到 500 个字符', trigger: 'blur' }
        ]
      },
      replyTo: null,
      replyVisible: false,
      replyContent: ''
    };
  },
  created() {
    this.postId = this.$route.params.id || this.$route.query.postId;
    if (this.postId) {
      this.loadPostDetail();
      this.loadComments();
    } else {
      this.$message.error('帖子ID不存在');
      this.goBack();
    }
  },
  methods: {
    loadPostDetail() {
      getPost(this.postId).then(response => {
        this.postDetail = response.data;
      }).catch(() => {
        this.$message.error('加载帖子详情失败');
      });
    },
    loadComments() {
      this.commentLoading = true;
      getCommentsByPostId(this.postId).then(response => {
        this.commentList = response.data || [];
        this.commentLoading = false;
      }).catch(() => {
        this.commentLoading = false;
      });
    },
    goBack() {
      this.$router.go(-1);
    },
    getPostTypeName(type) {
      const map = { '1': '经验分享', '2': '问题求助', '3': '学习打卡', '4': '其他' };
      return map[type] || '未知';
    },
    formatDateTime,
    handleLikePost() {
      addPostLike(this.postId).then(() => {
        this.postDetail.likeCount++;
        this.$message.success('点赞成功');
      });
    },
    handleLikeComment(comment) {
      const action = comment.isLiked ? unlikeComment : likeComment;
      action(comment.commentId).then(() => {
        comment.likeCount += comment.isLiked ? -1 : 1;
        comment.isLiked = !comment.isLiked;
      });
    },
    showReplyInput(comment) {
      this.replyTo = comment;
      this.replyVisible = true;
      this.replyContent = '';
    },
    cancelReply() {
      this.replyTo = null;
      this.replyVisible = false;
      this.replyContent = '';
    },
    submitComment() {
      this.$refs.commentForm.validate(valid => {
        if (valid) {
          this.submitting = true;
          addComment({ postId: this.postId, commentContent: this.commentForm.commentContent }).then(() => {
            this.$message.success('评论成功');
            this.commentForm.commentContent = '';
            this.loadComments();
            this.submitting = false;
          }).catch(() => {
            this.submitting = false;
          });
        }
      });
    },
    submitReply(comment) {
      if (!this.replyContent.trim()) {
        this.$message.warning('请输入回复内容');
        return;
      }
      this.submitting = true;
      addComment({
        postId: this.postId,
        parentId: comment.commentId,
        replyUserId: comment.userId,
        commentContent: this.replyContent
      }).then(() => {
        this.$message.success('回复成功');
        this.cancelReply();
        this.loadComments();
        this.submitting = false;
      }).catch(() => {
        this.submitting = false;
      });
    }
  }
};
</script>

<style scoped>
</style>
