<template>
  <div class="app-container">
    <el-card class="ocr-upload-panel" shadow="never">
      <div slot="header" class="clearfix">
        <span>图片OCR识别</span>
      </div>
      <el-upload
        ref="ocrUpload"
        class="ocr-uploader"
        action="#"
        :auto-upload="false"
        :show-file-list="true"
        :limit="1"
        :on-change="handleOcrFileChange"
        :on-remove="handleOcrFileRemove"
        accept="image/*"
      >
        <el-button slot="trigger" size="small" type="primary" icon="el-icon-upload">选择图片</el-button>
        <el-button
          size="small"
          type="success"
          icon="el-icon-search"
          :loading="ocrLoading"
          :disabled="!ocrFile"
          @click.stop="submitOcrRecognize"
        >上传并识别</el-button>
      </el-upload>
      <el-input
        v-if="ocrResult"
        v-model="ocrResult"
        class="ocr-result"
        type="textarea"
        :rows="5"
        readonly
        placeholder="识别结果会显示在这里"
      />
    </el-card>

    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="识别记录ID" prop="ocrId">
        <el-input
          v-model="queryParams.ocrId"
          placeholder="请输入识别记录ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="图片名称" prop="imageName">
        <el-input
          v-model="queryParams.imageName"
          placeholder="请输入图片名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="图片类型" prop="imageType">
        <el-input
          v-model="queryParams.imageType"
          placeholder="请输入图片类型"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="识别状态：0待识别 1已识别 2识别失败" prop="ocrStatus">
        <el-input
          v-model="queryParams.ocrStatus"
          placeholder="请输入识别状态：0待识别 1已识别 2识别失败"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['hotel:ocrRecord:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['hotel:ocrRecord:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['hotel:ocrRecord:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['hotel:ocrRecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ocrRecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="识别记录ID" align="center" prop="ocrId" />
      <el-table-column label="图片名称" align="center" prop="imageName" />
      <el-table-column label="图片路径" align="center" prop="imagePath" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.imagePath" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="图片类型" align="center" prop="imageType" />
      <el-table-column label="识别结果" align="center" prop="ocrResult" />
      <el-table-column label="识别状态：0待识别 1已识别 2识别失败" align="center" prop="ocrStatus" />
      <el-table-column label="识别时间" align="center" prop="recognizeTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.recognizeTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="创建者" align="center" prop="createBy" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createBy, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['hotel:ocrRecord:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['hotel:ocrRecord:remove']"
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

    <!-- 添加或修改图片识别管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="图片名称" prop="imageName">
              <el-input v-model="form.imageName" placeholder="请输入图片名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="图片路径" prop="imagePath">
              <image-upload v-model="form.imagePath"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="图片类型" prop="imageType">
              <el-input v-model="form.imageType" placeholder="请输入图片类型" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="识别结果" prop="ocrResult">
              <el-input v-model="form.ocrResult" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="识别状态：0待识别 1已识别 2识别失败" prop="ocrStatus">
              <el-input v-model="form.ocrStatus" placeholder="请输入识别状态：0待识别 1已识别 2识别失败" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="识别时间" prop="recognizeTime">
              <el-date-picker clearable
                v-model="form.recognizeTime"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择识别时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="错误信息" prop="errorMessage">
              <el-input v-model="form.errorMessage" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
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
import { listOcrRecord, getOcrRecord, delOcrRecord, addOcrRecord, updateOcrRecord, recognizeOcr } from "@/api/hotel/ocrRecord"

export default {
  name: "OcrRecord",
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
      // 图片识别管理表格数据
      ocrRecordList: [],
      // OCR上传文件
      ocrFile: null,
      // OCR识别结果
      ocrResult: "",
      // OCR识别加载状态
      ocrLoading: false,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        ocrId: null,
        imageName: null,
        imageType: null,
        ocrStatus: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        imageName: [
          { required: true, message: "图片名称不能为空", trigger: "blur" }
        ],
        imagePath: [
          { required: true, message: "图片路径不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询图片识别管理列表 */
    getList() {
      this.loading = true
      listOcrRecord(this.queryParams).then(response => {
        this.ocrRecordList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleOcrFileChange(file, fileList) {
      this.ocrFile = file.raw
      this.ocrResult = ""
      if (fileList.length > 1) {
        fileList.splice(0, fileList.length - 1)
      }
    },
    handleOcrFileRemove() {
      this.ocrFile = null
      this.ocrResult = ""
    },
    submitOcrRecognize() {
      if (!this.ocrFile) {
        this.$modal.msgWarning("请先选择图片")
        return
      }
      this.ocrLoading = true
      recognizeOcr(this.ocrFile).then(response => {
        this.ocrResult = response.msg || ""
        this.$modal.msgSuccess("识别成功")
      }).finally(() => {
        this.ocrLoading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        ocrId: null,
        imageName: null,
        imagePath: null,
        imageType: null,
        ocrResult: null,
        ocrStatus: null,
        recognizeTime: null,
        errorMessage: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.ocrId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加图片识别管理"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const ocrId = row.ocrId || this.ids
      getOcrRecord(ocrId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改图片识别管理"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.ocrId != null) {
            updateOcrRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addOcrRecord(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ocrIds = row.ocrId || this.ids
      this.$modal.confirm('是否确认删除图片识别管理编号为"' + ocrIds + '"的数据项？').then(function() {
        return delOcrRecord(ocrIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('hotel/ocrRecord/export', {
        ...this.queryParams
      }, `ocrRecord_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style scoped>
.ocr-upload-panel {
  margin-bottom: 16px;
}

.ocr-uploader .el-button + .el-button {
  margin-left: 10px;
}

.ocr-result {
  margin-top: 12px;
}
</style>
