<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="任务编号" prop="taskCode">
        <el-input v-model="queryParams.taskCode" placeholder="请输入任务编号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="房间号" prop="roomNumber">
        <el-input v-model="queryParams.roomNumber" placeholder="请输入房间号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="任务状态" prop="taskStatus">
        <el-select v-model="queryParams.taskStatus" placeholder="请选择任务状态" clearable>
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="分配给" prop="assignedTo">
        <el-input v-model="queryParams.assignedTo" placeholder="请输入清洁人员" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['hotel:cleaningTask:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['hotel:cleaningTask:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['hotel:cleaningTask:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['hotel:cleaningTask:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="cleaningTaskList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="任务ID" align="center" prop="id" width="80" />
      <el-table-column label="任务编号" align="center" prop="taskCode" min-width="150" />
      <el-table-column label="房间号" align="center" prop="roomNumber" width="100" />
      <el-table-column label="楼层" align="center" prop="floor" width="80" />
      <el-table-column label="来源" align="center" prop="source" width="100" />
      <el-table-column label="状态" align="center" prop="taskStatus" width="120">
        <template slot-scope="scope">
          <el-tag :type="statusTagType(scope.row.taskStatus)">{{ formatStatus(scope.row.taskStatus) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="分配给" align="center" prop="assignedTo" width="120" />
      <el-table-column label="开始时间" align="center" prop="startTime" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.startTime) }}</template>
      </el-table-column>
      <el-table-column label="完成时间" align="center" prop="completeTime" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.completeTime) }}</template>
      </el-table-column>
      <el-table-column label="驳回原因" align="center" prop="rejectReason" min-width="140" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="300">
        <template slot-scope="scope">
          <el-button v-if="scope.row.taskStatus === '0'" size="mini" type="text" icon="el-icon-video-play" @click="handleStart(scope.row)" v-hasPermi="['hotel:cleaningTask:edit']">开始</el-button>
          <el-button v-if="scope.row.taskStatus === '1'" size="mini" type="text" icon="el-icon-check" @click="handleComplete(scope.row)" v-hasPermi="['hotel:cleaningTask:edit']">完成</el-button>
          <el-button v-if="scope.row.taskStatus === '2'" size="mini" type="text" icon="el-icon-circle-check" @click="handleApprove(scope.row)" v-hasPermi="['hotel:cleaningTask:edit']">通过</el-button>
          <el-button v-if="scope.row.taskStatus === '2'" size="mini" type="text" icon="el-icon-circle-close" @click="handleReject(scope.row)" v-hasPermi="['hotel:cleaningTask:edit']">驳回</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['hotel:cleaningTask:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['hotel:cleaningTask:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="560px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="任务编号" prop="taskCode">
          <el-input v-model="form.taskCode" placeholder="例如 CL20260706001" />
        </el-form-item>
        <el-form-item label="房间ID" prop="roomId">
          <el-input v-model="form.roomId" placeholder="请输入房间ID" />
        </el-form-item>
        <el-form-item label="房间号" prop="roomNumber">
          <el-input v-model="form.roomNumber" placeholder="请输入房间号" />
        </el-form-item>
        <el-form-item label="楼层" prop="floor">
          <el-input v-model="form.floor" placeholder="请输入楼层" />
        </el-form-item>
        <el-form-item label="任务来源" prop="source">
          <el-select v-model="form.source" placeholder="请选择任务来源">
            <el-option label="退房自动生成" value="auto" />
            <el-option label="手动创建" value="manual" />
          </el-select>
        </el-form-item>
        <el-form-item label="任务状态" prop="taskStatus">
          <el-select v-model="form.taskStatus" placeholder="请选择任务状态">
            <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="分配给" prop="assignedTo">
          <el-input v-model="form.assignedTo" placeholder="请输入清洁人员" />
        </el-form-item>
        <el-form-item label="驳回原因" prop="rejectReason">
          <el-input v-model="form.rejectReason" placeholder="请输入驳回原因" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listCleaningTask,
  getCleaningTask,
  delCleaningTask,
  addCleaningTask,
  updateCleaningTask,
  startCleaningTask,
  completeCleaningTask,
  approveCleaningTask,
  rejectCleaningTask
} from "@/api/hotel/cleaningTask"

export default {
  name: "CleaningTask",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      cleaningTaskList: [],
      title: "",
      open: false,
      statusOptions: [
        { label: "待清洁", value: "0" },
        { label: "清洁中", value: "1" },
        { label: "待检查", value: "2" },
        { label: "检查通过", value: "3" },
        { label: "已驳回", value: "4" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        taskCode: null,
        roomNumber: null,
        taskStatus: null,
        assignedTo: null
      },
      form: {},
      rules: {
        taskCode: [{ required: true, message: "任务编号不能为空", trigger: "blur" }],
        roomId: [{ required: true, message: "房间ID不能为空", trigger: "blur" }],
        roomNumber: [{ required: true, message: "房间号不能为空", trigger: "blur" }],
        taskStatus: [{ required: true, message: "任务状态不能为空", trigger: "change" }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listCleaningTask(this.queryParams).then(response => {
        this.cleaningTaskList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    formatStatus(status) {
      const item = this.statusOptions.find(item => item.value === status)
      return item ? item.label : status
    },
    statusTagType(status) {
      return { "0": "info", "1": "warning", "2": "", "3": "success", "4": "danger" }[status] || "info"
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        id: null,
        taskCode: null,
        roomId: null,
        roomNumber: null,
        floor: null,
        source: "manual",
        taskStatus: "0",
        assignedTo: null,
        startTime: null,
        completeTime: null,
        checkBy: null,
        checkTime: null,
        checkResult: null,
        rejectReason: null,
        remark: null,
        delFlag: "0"
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加清洁任务"
    },
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getCleaningTask(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改清洁任务"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCleaningTask(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addCleaningTask(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除清洁任务编号为"' + ids + '"的数据项？').then(function() {
        return delCleaningTask(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleStart(row) {
      startCleaningTask(row.id).then(() => {
        this.$modal.msgSuccess("已开始清洁")
        this.getList()
      })
    },
    handleComplete(row) {
      completeCleaningTask(row.id).then(() => {
        this.$modal.msgSuccess("已提交检查")
        this.getList()
      })
    },
    handleApprove(row) {
      this.$modal.confirm("检查通过后，房间会恢复为空闲状态，是否继续？").then(() => {
        return approveCleaningTask(row.id)
      }).then(() => {
        this.$modal.msgSuccess("检查通过，房间已恢复空闲")
        this.getList()
      }).catch(() => {})
    },
    handleReject(row) {
      this.$prompt("请输入驳回原因", "清洁驳回", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        inputValue: "清洁未达标"
      }).then(({ value }) => {
        return rejectCleaningTask(row.id, value)
      }).then(() => {
        this.$modal.msgSuccess("已驳回")
        this.getList()
      }).catch(() => {})
    },
    handleExport() {
      this.download('hotel/cleaningTask/export', {
        ...this.queryParams
      }, `cleaningTask_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
