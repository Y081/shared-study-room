<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="学习室" prop="roomId">
        <el-select v-model="queryParams.roomId" placeholder="请选择学习室" clearable>
          <el-option
            v-for="room in roomList"
            :key="room.roomId"
            :label="room.roomName"
            :value="room.roomId"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="座位区域" prop="areaId">
        <el-select v-model="queryParams.areaId" placeholder="请选择座位区域" clearable>
          <el-option
            v-for="area in areaList"
            :key="area.areaId"
            :label="area.areaName"
            :value="area.areaId"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="座位编号" prop="seatCode">
        <el-input
          v-model="queryParams.seatCode"
          placeholder="请输入座位编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="座位状态" prop="seatStatus">
        <el-select v-model="queryParams.seatStatus" placeholder="请选择座位状态" clearable>
          <el-option label="全部" value=""></el-option>
          <el-option label="空闲" value="0"></el-option>
          <el-option label="使用中" value="2"></el-option>
          <el-option label="维护中" value="3"></el-option>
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
          v-hasPermi="['studyroom:seat:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-refresh"
          size="mini"
          @click="handleBatchAdd"
          v-hasPermi="['studyroom:seat:add']"
        >批量新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['studyroom:seat:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['studyroom:seat:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="seatList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="座位编号" align="center" prop="seatCode" width="120" />
      <el-table-column label="学习室" align="center" prop="roomName" />
      <el-table-column label="座位区域" align="center" prop="areaName" />
      <el-table-column label="行号" align="center" prop="rowNo" width="80" />
      <el-table-column label="列号" align="center" prop="colNo" width="80" />
      <el-table-column label="座位类型" align="center" prop="seatType" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.seatType === '1'" type="success">普通座</el-tag>
          <el-tag v-else-if="scope.row.seatType === '2'" type="warning">靠窗座</el-tag>
          <el-tag v-else-if="scope.row.seatType === '3'" type="danger">VIP座</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="座位状态" align="center" prop="seatStatus" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.seatStatus === '0'" type="success">空闲</el-tag>
          <el-tag v-else-if="scope.row.seatStatus === '1'" type="info">已预约</el-tag>
          <el-tag v-else-if="scope.row.seatStatus === '2'" type="warning">使用中</el-tag>
          <el-tag v-else-if="scope.row.seatStatus === '3'" type="danger">维护中</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="当前用户" align="center" prop="currentUserName" width="120" />
      <el-table-column label="最后签到时间" align="center" width="160">
        <template slot-scope="scope">
          {{ parseTime(scope.row.lastCheckinTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['studyroom:seat:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewDetail(scope.row)"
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

    <!-- 添加或修改座位对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="学习室" prop="roomId">
              <el-select v-model="form.roomId" placeholder="请选择学习室" @change="roomChange">
                <el-option
                  v-for="room in roomList"
                  :key="room.roomId"
                  :label="room.roomName"
                  :value="room.roomId"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="座位区域" prop="areaId">
              <el-select v-model="form.areaId" placeholder="请选择座位区域">
                <el-option
                  v-for="area in filteredAreaList"
                  :key="area.areaId"
                  :label="area.areaName"
                  :value="area.areaId"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="座位编号" prop="seatCode">
              <el-input v-model="form.seatCode" placeholder="请输入座位编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="座位类型" prop="seatType">
              <el-select v-model="form.seatType" placeholder="请选择座位类型">
                <el-option label="普通座" value="1"></el-option>
                <el-option label="靠窗座" value="2"></el-option>
                <el-option label="VIP座" value="3"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="行号" prop="rowNo">
              <el-input-number v-model="form.rowNo" :min="1" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="列号" prop="colNo">
              <el-input-number v-model="form.colNo" :min="1" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="座位状态" prop="seatStatus">
              <el-select v-model="form.seatStatus" placeholder="请选择座位状态">
                <el-option label="空闲" value="0"></el-option>
                <el-option label="已预约" value="1"></el-option>
                <el-option label="使用中" value="2"></el-option>
                <el-option label="维护中" value="3"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有电源" prop="hasPower">
              <el-radio-group v-model="form.hasPower">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 批量新增对话框 -->
    <el-dialog title="批量新增座位" :visible.sync="batchOpen" width="500px" append-to-body>
      <el-form ref="batchForm" :model="batchForm" :rules="batchRules" label-width="100px">
        <el-form-item label="学习室" prop="roomId">
          <el-select v-model="batchForm.roomId" placeholder="请选择学习室" @change="batchRoomChange">
            <el-option
              v-for="room in roomList"
              :key="room.roomId"
              :label="room.roomName"
              :value="room.roomId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="座位区域" prop="areaId">
          <el-select v-model="batchForm.areaId" placeholder="请选择座位区域">
            <el-option
              v-for="area in filteredBatchAreaList"
              :key="area.areaId"
              :label="area.areaName"
              :value="area.areaId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="座位类型" prop="seatType">
          <el-select v-model="batchForm.seatType" placeholder="请选择座位类型">
            <el-option label="普通座" value="1"></el-option>
            <el-option label="靠窗座" value="2"></el-option>
            <el-option label="VIP座" value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="座位编号前缀" prop="prefix">
          <el-input v-model="batchForm.prefix" placeholder="例如：A" />
        </el-form-item>
        <el-form-item label="开始行号" prop="startRow">
          <el-input-number v-model="batchForm.startRow" :min="1" controls-position="right" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="行数" prop="rowCount">
          <el-input-number v-model="batchForm.rowCount" :min="1" :max="20" controls-position="right" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="列数" prop="colCount">
          <el-input-number v-model="batchForm.colCount" :min="1" :max="20" controls-position="right" style="width: 100%;" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitBatch">确 定</el-button>
        <el-button @click="batchOpen = false">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 座位详情对话框 -->
    <el-dialog title="座位详情" :visible.sync="detailOpen" width="700px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="座位编号">{{ detailForm.seatCode }}</el-descriptions-item>
        <el-descriptions-item label="座位名称">{{ detailForm.seatName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="学习室">{{ detailForm.roomName }}</el-descriptions-item>
        <el-descriptions-item label="座位区域">{{ detailForm.areaName }}</el-descriptions-item>
        <el-descriptions-item label="行号">{{ detailForm.rowNo }}</el-descriptions-item>
        <el-descriptions-item label="列号">{{ detailForm.colNo }}</el-descriptions-item>
        <el-descriptions-item label="座位类型">
          <el-tag v-if="detailForm.seatType === '1'" type="success">普通座</el-tag>
          <el-tag v-else-if="detailForm.seatType === '2'" type="warning">靠窗座</el-tag>
          <el-tag v-else-if="detailForm.seatType === '3'" type="danger">VIP座</el-tag>
          <span v-else>{{ detailForm.seatType }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="座位状态">
          <el-tag v-if="detailForm.seatStatus === '0'" type="success">空闲</el-tag>
          <el-tag v-else-if="detailForm.seatStatus === '1'" type="info">已预约</el-tag>
          <el-tag v-else-if="detailForm.seatStatus === '2'" type="warning">使用中</el-tag>
          <el-tag v-else-if="detailForm.seatStatus === '3'" type="danger">维护中</el-tag>
          <span v-else>{{ detailForm.seatStatus }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="有电源">
          <el-tag v-if="detailForm.hasPower === '1'" type="success">是</el-tag>
          <el-tag v-else type="info">否</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="有台灯">
          <el-tag v-if="detailForm.hasLamp === '1'" type="success">是</el-tag>
          <el-tag v-else type="info">否</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="有网络">
          <el-tag v-if="detailForm.hasNetwork === '1'" type="success">是</el-tag>
          <el-tag v-else type="info">否</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="当前用户">{{ detailForm.currentUserName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="最后签到时间" :span="2">
          {{ parseTime(detailForm.lastCheckinTime) || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="创建时间" :span="2">
          {{ parseTime(detailForm.createTime) || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="更新时间" :span="2">
          {{ parseTime(detailForm.updateTime) || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">
          {{ detailForm.remark || '-' }}
        </el-descriptions-item>
      </el-descriptions>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSeat, getSeat, addSeat, updateSeat, delSeat, batchAddSeats } from "@/api/studyroom/seat";
import { listRoom } from "@/api/studyroom/room";
import { listArea } from "@/api/studyroom/area";
import { parseTime } from "@/utils/ruoyi";

export default {
  name: "Seat",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      seatList: [],
      roomList: [],
      areaList: [],
      title: "",
      open: false,
      batchOpen: false,
      detailOpen: false,
      form: {},
      detailForm: {},
      batchForm: {
        roomId: null,
        areaId: null,
        seatType: "1",
        prefix: "A",
        startRow: 1,
        rowCount: 5,
        colCount: 6
      },
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomId: null,
        areaId: null,
        seatCode: null,
        seatStatus: null
      },
      rules: {
        roomId: [{ required: true, message: "学习室不能为空", trigger: "change" }],
        areaId: [{ required: true, message: "座位区域不能为空", trigger: "change" }],
        seatCode: [{ required: true, message: "座位编号不能为空", trigger: "blur" }],
        seatType: [{ required: true, message: "座位类型不能为空", trigger: "change" }],
        rowNo: [{ required: true, message: "行号不能为空", trigger: "blur" }],
        colNo: [{ required: true, message: "列号不能为空", trigger: "blur" }],
        seatStatus: [{ required: true, message: "座位状态不能为空", trigger: "change" }]
      },
      batchRules: {
        roomId: [{ required: true, message: "学习室不能为空", trigger: "change" }],
        areaId: [{ required: true, message: "座位区域不能为空", trigger: "change" }],
        prefix: [{ required: true, message: "座位编号前缀不能为空", trigger: "blur" }],
        startRow: [{ required: true, message: "开始行号不能为空", trigger: "blur" }],
        rowCount: [{ required: true, message: "行数不能为空", trigger: "blur" }],
        colCount: [{ required: true, message: "列数不能为空", trigger: "blur" }]
      }
    };
  },
  computed: {
    filteredAreaList() {
      if (!this.form.roomId) return [];
      return this.areaList.filter(area => area.roomId == this.form.roomId);
    },
    filteredBatchAreaList() {
      if (!this.batchForm.roomId) return [];
      return this.areaList.filter(area => area.roomId == this.batchForm.roomId);
    }
  },
  created() {
    // 检查URL查询参数中是否有roomId（从学习室管理页面跳转过来）
    if (this.$route.query.roomId) {
      this.queryParams.roomId = this.$route.query.roomId;
    }
    this.getList();
    this.getRoomList();
    this.getAreaList();
  },
  methods: {
    parseTime,
    getList() {
      this.loading = true;
      listSeat(this.queryParams).then(response => {
        this.seatList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    getRoomList() {
      listRoom().then(response => {
        this.roomList = response.rows || [];
      });
    },
    getAreaList() {
      listArea().then(response => {
        this.areaList = response.rows || [];
      });
    },
    roomChange() {
      this.form.areaId = null;
    },
    batchRoomChange() {
      this.batchForm.areaId = null;
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.queryParams.roomId = null;
      // 清除URL中的查询参数
      this.$router.replace({ path: '/studyroom/seat', query: {} });
      this.handleQuery();
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.seatId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加座位";
    },
    handleBatchAdd() {
      this.resetBatch();
      this.batchOpen = true;
    },
    handleUpdate(row) {
      this.reset();
      const seatId = row.seatId || this.ids[0];
      getSeat(seatId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改座位";
      });
    },
    handleViewDetail(row) {
      const seatId = row.seatId;
      getSeat(seatId).then(response => {
        this.detailForm = response.data;
        this.detailOpen = true;
      });
    },
    cancel() {
      this.open = false;
      this.reset();
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.seatId != undefined) {
            updateSeat(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSeat(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    submitBatch() {
      this.$refs["batchForm"].validate(valid => {
        if (valid) {
          const { roomId, areaId, seatType, prefix, startRow, rowCount, colCount } = this.batchForm;

          // 生成批量座位数据
          const seats = [];
          for (let row = 0; row < rowCount; row++) {
            for (let col = 1; col <= colCount; col++) {
              const rowNum = startRow + row;
              const seatCode = prefix + (row + 1) + '-' + col.toString().padStart(2, '0');

              seats.push({
                roomId: roomId,
                areaId: areaId,
                seatCode: seatCode,
                seatType: seatType,
                rowNo: rowNum,
                colNo: col,
                seatStatus: "0",
                hasPower: "0"
              });
            }
          }

          // 调用批量新增接口
          batchAddSeats(seats).then(response => {
            this.$modal.msgSuccess(response.msg || "批量新增成功");
            this.batchOpen = false;
            this.getList();
          }).catch(() => {});
        }
      });
    },
    handleDelete() {
      const seatIds = this.ids;
      this.$modal.confirm('是否确认删除选中的座位？').then(function() {
        return delSeat(seatIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleExport() {
      this.download('studyroom/seat/export', {
        ...this.queryParams
      }, `seat_${new Date().getTime()}.xlsx`)
    },
    reset() {
      this.form = {
        seatId: undefined,
        roomId: null,
        areaId: null,
        seatCode: undefined,
        seatType: "1",
        rowNo: undefined,
        colNo: undefined,
        seatStatus: "0",
        hasPower: 0,
        remark: undefined
      };
      this.resetForm("form");
    },
    resetBatch() {
      this.batchForm = {
        roomId: null,
        areaId: null,
        seatType: "1",
        prefix: "A",
        startRow: 1,
        rowCount: 5,
        colCount: 6
      };
      this.resetForm("batchForm");
    }
  }
};
</script>
