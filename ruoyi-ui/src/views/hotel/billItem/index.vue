<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="账单ID" prop="billId">
        <el-input
          v-model="queryParams.billId"
          placeholder="请输入账单ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="入住记录ID" prop="checkInId">
        <el-input
          v-model="queryParams.checkInId"
          placeholder="请输入入住记录ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="费用名称" prop="itemName">
        <el-input
          v-model="queryParams.itemName"
          placeholder="请输入费用名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="单价" prop="unitPrice">
        <el-input
          v-model="queryParams.unitPrice"
          placeholder="请输入单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="数量" prop="quantity">
        <el-input
          v-model="queryParams.quantity"
          placeholder="请输入数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="小计金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入小计金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="消费日期" prop="chargeDate">
        <el-date-picker clearable
          v-model="queryParams.chargeDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择消费日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="明细描述" prop="description">
        <el-input
          v-model="queryParams.description"
          placeholder="请输入明细描述"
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
          v-hasPermi="['hotel:billItem:add']"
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
          v-hasPermi="['hotel:billItem:edit']"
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
          v-hasPermi="['hotel:billItem:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['hotel:billItem:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="billItemList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="明细ID" align="center" prop="id" />
      <el-table-column label="账单ID" align="center" prop="billId" />
      <el-table-column label="入住记录ID" align="center" prop="checkInId" />
      <el-table-column label="费用类型" align="center" prop="itemType">
        <template slot-scope="scope">{{ optionLabel(billItemTypeOptions, scope.row.itemType) }}</template>
      </el-table-column>
      <el-table-column label="费用名称" align="center" prop="itemName" />
      <el-table-column label="单价" align="center" prop="unitPrice" />
      <el-table-column label="数量" align="center" prop="quantity" />
      <el-table-column label="小计金额" align="center" prop="amount" />
      <el-table-column label="消费日期" align="center" prop="chargeDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.chargeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="明细描述" align="center" prop="description" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['hotel:billItem:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['hotel:billItem:remove']"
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

    <!-- 添加或修改账单明细管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="账单ID" prop="billId">
              <el-input v-model="form.billId" placeholder="退房前消费可填0" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="入住记录ID" prop="checkInId">
              <el-input v-model="form.checkInId" placeholder="请输入入住记录ID" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="费用类型" prop="itemType">
              <el-select v-model="form.itemType" placeholder="请选择费用类型">
                <el-option v-for="item in billItemTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="费用名称" prop="itemName">
              <el-input v-model="form.itemName" placeholder="请输入费用名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="单价" prop="unitPrice">
              <el-input v-model="form.unitPrice" placeholder="请输入单价" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="数量" prop="quantity">
              <el-input v-model="form.quantity" placeholder="请输入数量" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="小计金额" prop="amount">
              <el-input v-model="form.amount" placeholder="请输入小计金额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="消费日期" prop="chargeDate">
              <el-date-picker clearable
                v-model="form.chargeDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择消费日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="明细描述" prop="description">
              <el-input v-model="form.description" placeholder="请输入明细描述" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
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
import { listBillItem, getBillItem, delBillItem, addBillItem, updateBillItem } from "@/api/hotel/billItem"
import hotelDisplay from "@/views/hotel/mixins/hotelDisplay"

export default {
  name: "BillItem",
  mixins: [hotelDisplay],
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
      // 账单明细管理表格数据
      billItemList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        billId: null,
        checkInId: null,
        itemType: "5",
        itemName: null,
        unitPrice: null,
        quantity: null,
        amount: null,
        chargeDate: null,
        description: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        billId: [
          { required: true, message: "账单ID不能为空", trigger: "blur" }
        ],
        checkInId: [
          { required: true, message: "入住记录ID不能为空", trigger: "blur" }
        ],
        itemType: [
          { required: true, message: "费用类型(0房费 1迷你吧 2洗衣 3加床 4延迟退房 5其他)不能为空", trigger: "change" }
        ],
        itemName: [
          { required: true, message: "费用名称不能为空", trigger: "blur" }
        ],
        unitPrice: [
          { required: true, message: "单价不能为空", trigger: "blur" }
        ],
        quantity: [
          { required: true, message: "数量不能为空", trigger: "blur" }
        ],
        amount: [
          { required: true, message: "小计金额不能为空", trigger: "blur" }
        ],
        chargeDate: [
          { required: true, message: "消费日期不能为空", trigger: "blur" }
        ],
        delFlag: [
          { required: true, message: "删除标志不能为空", trigger: "blur" }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询账单明细管理列表 */
    getList() {
      this.loading = true
      listBillItem(this.queryParams).then(response => {
        this.billItemList = response.rows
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
        billId: null,
        checkInId: null,
        itemType: null,
        itemName: null,
        unitPrice: null,
        quantity: null,
        amount: null,
        chargeDate: null,
        description: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null,
        delFlag: "0"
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
      this.form.billId = 0
      this.open = true
      this.title = "添加账单明细管理"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getBillItem(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改账单明细管理"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (!this.form.amount && this.form.unitPrice && this.form.quantity) {
            this.form.amount = Number(this.form.unitPrice) * Number(this.form.quantity)
          }
          if (this.form.id != null) {
            updateBillItem(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addBillItem(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除账单明细管理编号为"' + ids + '"的数据项？').then(function() {
        return delBillItem(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('hotel/billItem/export', {
        ...this.queryParams
      }, `billItem_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
