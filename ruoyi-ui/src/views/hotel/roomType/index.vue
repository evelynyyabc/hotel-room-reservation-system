<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="房型名称" prop="typeName">
        <el-input
          v-model="queryParams.typeName"
          placeholder="请输入房型名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="面积(㎡)" prop="area">
        <el-input
          v-model="queryParams.area"
          placeholder="请输入面积(㎡)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="最大容纳人数" prop="maxOccupancy">
        <el-input
          v-model="queryParams.maxOccupancy"
          placeholder="请输入最大容纳人数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="基础价格(元/晚)" prop="basePrice">
        <el-input
          v-model="queryParams.basePrice"
          placeholder="请输入基础价格(元/晚)"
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
          v-hasPermi="['hotel:roomType:add']"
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
          v-hasPermi="['hotel:roomType:edit']"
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
          v-hasPermi="['hotel:roomType:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['hotel:roomType:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="roomTypeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="房型ID" align="center" prop="id" />
      <el-table-column label="房型名称" align="center" prop="typeName" />
      <el-table-column label="面积(㎡)" align="center" prop="area" />
      <el-table-column label="床型描述" align="center" prop="bedType" />
      <el-table-column label="最大容纳人数" align="center" prop="maxOccupancy" />
      <el-table-column label="基础价格(元/晚)" align="center" prop="basePrice" />
      <el-table-column label="房型描述" align="center" prop="description" />
      <el-table-column label="展示图片路径" align="center" prop="imageUrl" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.imageUrl" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="状态(0启用 1停用)" align="center" prop="status" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['hotel:roomType:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['hotel:roomType:remove']"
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

    <!-- 添加或修改客房类型管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="房型名称" prop="typeName">
              <el-input v-model="form.typeName" placeholder="请输入房型名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="面积(㎡)" prop="area">
              <el-input v-model="form.area" placeholder="请输入面积(㎡)" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="最大容纳人数" prop="maxOccupancy">
              <el-input v-model="form.maxOccupancy" placeholder="请输入最大容纳人数" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="基础价格(元/晚)" prop="basePrice">
              <el-input v-model="form.basePrice" placeholder="请输入基础价格(元/晚)" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="房型描述" prop="description">
              <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="展示图片路径" prop="imageUrl">
              <image-upload v-model="form.imageUrl"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="删除标志(0正常 2删除)" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志(0正常 2删除)" />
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
import { listRoomType, getRoomType, delRoomType, addRoomType, updateRoomType } from "@/api/hotel/roomType"

export default {
  name: "RoomType",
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
      // 客房类型管理表格数据
      roomTypeList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeName: null,
        area: null,
        bedType: null,
        maxOccupancy: null,
        basePrice: null,
        description: null,
        imageUrl: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        typeName: [
          { required: true, message: "房型名称不能为空", trigger: "blur" }
        ],
        basePrice: [
          { required: true, message: "基础价格(元/晚)不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "状态(0启用 1停用)不能为空", trigger: "change" }
        ],
        delFlag: [
          { required: true, message: "删除标志(0正常 2删除)不能为空", trigger: "blur" }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询客房类型管理列表 */
    getList() {
      this.loading = true
      listRoomType(this.queryParams).then(response => {
        this.roomTypeList = response.rows
        this.total = response.total
        this.loading = false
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
        id: null,
        typeName: null,
        area: null,
        bedType: null,
        maxOccupancy: null,
        basePrice: null,
        description: null,
        imageUrl: null,
        status: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null,
        delFlag: null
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加客房类型管理"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getRoomType(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改客房类型管理"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateRoomType(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addRoomType(this.form).then(response => {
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
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除客房类型管理编号为"' + ids + '"的数据项？').then(function() {
        return delRoomType(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('hotel/roomType/export', {
        ...this.queryParams
      }, `roomType_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
