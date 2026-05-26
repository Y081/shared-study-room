<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="学习室编号" prop="roomCode">
        <el-input
          v-model="queryParams.roomCode"
          placeholder="请输入学习室编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="学习室名称" prop="roomName">
        <el-input
          v-model="queryParams.roomName"
          placeholder="请输入学习室名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="房间类型" prop="roomType">
        <el-select v-model="queryParams.roomType" placeholder="请选择房间类型" clearable>
          <el-option label="静音区" value="1" />
          <el-option label="讨论区" value="2" />
          <el-option label="VIP区" value="3" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['studyroom:room:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['studyroom:room:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['studyroom:room:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="roomList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="学习室编号" align="center" prop="roomCode" width="120" />
      <el-table-column label="学习室名称" align="center" prop="roomName" :show-overflow-tooltip="true" />
      <el-table-column label="房间类型" align="center" prop="roomType" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.roomType === '1'" type="success">静音区</el-tag>
          <el-tag v-else-if="scope.row.roomType === '2'" type="warning">讨论区</el-tag>
          <el-tag v-else-if="scope.row.roomType === '3'" type="danger">VIP区</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="楼层" align="center" prop="floorNo" width="80" />
      <el-table-column label="面积(㎡)" align="center" prop="areaSize" width="100" />
      <el-table-column label="最大容量" align="center" prop="maxCapacity" width="100" />
      <el-table-column label="开放时间" align="center" width="180">
        <template slot-scope="scope">
          {{ scope.row.openTime }} - {{ scope.row.closeTime }}
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="success">正常</el-tag>
          <el-tag v-else-if="scope.row.status === '1'" type="warning">维护中</el-tag>
          <el-tag v-else type="danger">已关闭</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['studyroom:room:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewSeats(scope.row)"
          >查看座位</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['studyroom:room:remove']"
          >删除</el-button>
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

    <!-- 添加或修改学习室对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="学习室编号" prop="roomCode">
              <el-input v-model="form.roomCode" placeholder="请输入学习室编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学习室名称" prop="roomName">
              <el-input v-model="form.roomName" placeholder="请输入学习室名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="房间类型" prop="roomType">
              <el-select v-model="form.roomType" placeholder="请选择房间类型">
                <el-option label="静音区" value="1" />
                <el-option label="讨论区" value="2" />
                <el-option label="VIP区" value="3" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="楼层" prop="floorNo">
              <el-input-number v-model="form.floorNo" :min="1" :max="50" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="面积(平方米)" prop="areaSize">
              <el-input-number v-model="form.areaSize" :min="1" :precision="2" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最大容量" prop="maxCapacity">
              <el-input-number v-model="form.maxCapacity" :min="1" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开放开始时间" prop="openTime">
              <el-time-picker v-model="form.openTime" placeholder="开始时间" format="HH:mm:ss" value-format="HH:mm:ss" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开放结束时间" prop="closeTime">
              <el-time-picker v-model="form.closeTime" placeholder="结束时间" format="HH:mm:ss" value-format="HH:mm:ss" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">维护中</el-radio>
                <el-radio label="2">已关闭</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="设施配置">
              <el-checkbox-group v-model="facilities">
                <el-checkbox label="wifi">WiFi</el-checkbox>
                <el-checkbox label="ac">空调</el-checkbox>
                <el-checkbox label="projector">投影仪</el-checkbox>
                <el-checkbox label="whiteboard">白板</el-checkbox>
              </el-checkbox-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listRoom, getRoom, delRoom, addRoom, updateRoom } from "@/api/studyroom/room";

export default {
  name: "StudyRoom",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 学习室表格数据
      roomList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 设施配置
      facilities: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomCode: null,
        roomName: null,
        roomType: null,
        status: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        roomCode: [
          { required: true, message: "学习室编号不能为空", trigger: "blur" }
        ],
        roomName: [
          { required: true, message: "学习室名称不能为空", trigger: "blur" }
        ],
        roomType: [
          { required: true, message: "房间类型不能为空", trigger: "change" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询学习室列表 */
    getList() {
      this.loading = true;
      listRoom(this.queryParams).then(response => {
        this.roomList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        roomId: null,
        roomCode: null,
        roomName: null,
        roomType: "1",
        floorNo: 1,
        areaSize: null,
        maxCapacity: null,
        openTime: "08:00:00",
        closeTime: "22:00:00",
        status: "0",
        facilities: null,
        remark: null
      };
      this.facilities = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.roomId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加学习室";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const roomId = row.roomId || this.ids;
      getRoom(roomId).then(response => {
        this.form = response.data;
        if (this.form.facilities) {
          const facilities = JSON.parse(this.form.facilities);
          this.facilities = Object.keys(facilities).filter(key => facilities[key]);
        }
        this.open = true;
        this.title = "修改学习室";
      });
    },
    /** 查看座位 */
    handleViewSeats(row) {
      this.$router.push({
        path: '/studyroom/seat',
        query: { roomId: row.roomId, roomName: row.roomName }
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          const facilityObj = {};
          this.facilities.forEach(f => {
            facilityObj[f] = true;
          });
          this.form.facilities = JSON.stringify(facilityObj);

          if (this.form.roomId != null) {
            updateRoom(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addRoom(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const roomIds = row.roomId || this.ids;
      this.$modal.confirm('是否确认删除学习室编号为"' + row.roomCode + '"的数据项？').then(function() {
        return delRoom(roomIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('studyroom/room/export', {
        ...this.queryParams
      }, `room_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
