<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="账单编号" prop="billCode">
        <el-input
          v-model="queryParams.billCode"
          placeholder="请输入账单编号"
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
      <el-form-item label="客户" prop="customerId">
        <el-select
          v-model="queryParams.customerId"
          placeholder="请选择客户"
          clearable
        >
          <el-option v-for="item in hotelCustomers" :key="item.id" :label="item.name" :value="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="房间" prop="roomId">
        <el-select
          v-model="queryParams.roomId"
          placeholder="请选择房间"
          clearable
        >
          <el-option v-for="item in hotelRooms" :key="item.id" :label="item.roomNumber" :value="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="账单日期" prop="billDate">
        <el-date-picker clearable
          v-model="queryParams.billDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择账单日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="房费小计" prop="roomCharge">
        <el-input
          v-model="queryParams.roomCharge"
          placeholder="请输入房费小计"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="附加消费小计" prop="extraCharge">
        <el-input
          v-model="queryParams.extraCharge"
          placeholder="请输入附加消费小计"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="账单总金额" prop="totalAmount">
        <el-input
          v-model="queryParams.totalAmount"
          placeholder="请输入账单总金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="已收押金" prop="depositPaid">
        <el-input
          v-model="queryParams.depositPaid"
          placeholder="请输入已收押金"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="已退押金" prop="depositReturned">
        <el-input
          v-model="queryParams.depositReturned"
          placeholder="请输入已退押金"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="实际应付金额" prop="actualPayment">
        <el-input
          v-model="queryParams.actualPayment"
          placeholder="请输入实际应付金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="支付方式" prop="paymentMethod">
        <el-input
          v-model="queryParams.paymentMethod"
          placeholder="请输入支付方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发票抬头" prop="invoiceTitle">
        <el-input
          v-model="queryParams.invoiceTitle"
          placeholder="请输入发票抬头"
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
          v-hasPermi="['hotel:bill:add']"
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
          v-hasPermi="['hotel:bill:edit']"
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
          v-hasPermi="['hotel:bill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['hotel:bill:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="billList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="账单编号" align="center" prop="billCode" />
      <el-table-column label="入住记录ID" align="center" prop="checkInId" />
      <el-table-column label="客户" align="center" prop="customerId">
        <template slot-scope="scope">{{ customerName(scope.row.customerId) }}</template>
      </el-table-column>
      <el-table-column label="房间" align="center" prop="roomId">
        <template slot-scope="scope">{{ roomName(scope.row.roomId) }}</template>
      </el-table-column>
      <el-table-column label="账单日期" align="center" prop="billDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="房费小计" align="center" prop="roomCharge" />
      <el-table-column label="附加消费小计" align="center" prop="extraCharge" />
      <el-table-column label="账单总金额" align="center" prop="totalAmount" />
      <el-table-column label="已收押金" align="center" prop="depositPaid" />
      <el-table-column label="已退押金" align="center" prop="depositReturned" />
      <el-table-column label="实际应付金额" align="center" prop="actualPayment" />
      <el-table-column label="支付方式" align="center" prop="paymentMethod">
        <template slot-scope="scope">{{ paymentName(scope.row.paymentMethod) }}</template>
      </el-table-column>
      <el-table-column label="发票状态" align="center" prop="invoiceStatus">
        <template slot-scope="scope">
          <el-tag :type="optionType(invoiceStatusOptions, scope.row.invoiceStatus)">
            {{ optionLabel(invoiceStatusOptions, scope.row.invoiceStatus) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="发票抬头" align="center" prop="invoiceTitle" />
      <el-table-column label="发票类型" align="center" prop="invoiceType" />
      <el-table-column label="账单状态" align="center" prop="status">
        <template slot-scope="scope">
          <el-tag :type="optionType(billStatusOptions, scope.row.status)">
            {{ optionLabel(billStatusOptions, scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['hotel:bill:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['hotel:bill:remove']"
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

    <!-- 添加或修改账单管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="账单编号" prop="billCode">
              <el-input v-model="form.billCode" placeholder="请输入账单编号" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="入住记录ID" prop="checkInId">
              <el-input v-model="form.checkInId" placeholder="请输入入住记录ID" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="客户" prop="customerId">
              <el-select v-model="form.customerId" placeholder="请选择客户" filterable>
                <el-option v-for="item in hotelCustomers" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="房间" prop="roomId">
              <el-select v-model="form.roomId" placeholder="请选择房间" filterable>
                <el-option v-for="item in hotelRooms" :key="item.id" :label="item.roomNumber" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="账单日期" prop="billDate">
              <el-date-picker clearable
                v-model="form.billDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择账单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="房费小计" prop="roomCharge">
              <el-input v-model="form.roomCharge" placeholder="请输入房费小计" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="附加消费小计" prop="extraCharge">
              <el-input v-model="form.extraCharge" placeholder="请输入附加消费小计" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="账单总金额" prop="totalAmount">
              <el-input v-model="form.totalAmount" placeholder="请输入账单总金额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="已收押金" prop="depositPaid">
              <el-input v-model="form.depositPaid" placeholder="请输入已收押金" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="已退押金" prop="depositReturned">
              <el-input v-model="form.depositReturned" placeholder="请输入已退押金" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="实际应付金额" prop="actualPayment">
              <el-input v-model="form.actualPayment" placeholder="请输入实际应付金额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="支付方式" prop="paymentMethod">
              <el-input v-model="form.paymentMethod" placeholder="请输入支付方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="发票抬头" prop="invoiceTitle">
              <el-input v-model="form.invoiceTitle" placeholder="请输入发票抬头" />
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
import { listBill, getBill, delBill, addBill, updateBill } from "@/api/hotel/bill"
import hotelDisplay from "@/views/hotel/mixins/hotelDisplay"

export default {
  name: "Bill",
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
      // 账单管理表格数据
      billList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        billCode: null,
        checkInId: null,
        customerId: null,
        roomId: null,
        billDate: null,
        roomCharge: null,
        extraCharge: null,
        totalAmount: null,
        depositPaid: null,
        depositReturned: null,
        actualPayment: null,
        paymentMethod: null,
        invoiceStatus: "0",
        invoiceTitle: null,
        invoiceType: null,
        status: "0",
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        billCode: [
          { required: true, message: "账单编号不能为空", trigger: "blur" }
        ],
        checkInId: [
          { required: true, message: "入住记录ID不能为空", trigger: "blur" }
        ],
        customerId: [
          { required: true, message: "客户ID不能为空", trigger: "blur" }
        ],
        roomId: [
          { required: true, message: "房间ID不能为空", trigger: "blur" }
        ],
        billDate: [
          { required: true, message: "账单日期不能为空", trigger: "blur" }
        ],
        roomCharge: [
          { required: true, message: "房费小计不能为空", trigger: "blur" }
        ],
        extraCharge: [
          { required: true, message: "附加消费小计不能为空", trigger: "blur" }
        ],
        totalAmount: [
          { required: true, message: "账单总金额不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "账单状态(0未结算 1已结算)不能为空", trigger: "change" }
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
    /** 查询账单管理列表 */
    getList() {
      this.loading = true
      listBill(this.queryParams).then(response => {
        this.billList = response.rows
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
        billCode: null,
        checkInId: null,
        customerId: null,
        roomId: null,
        billDate: null,
        roomCharge: null,
        extraCharge: null,
        totalAmount: null,
        depositPaid: null,
        depositReturned: null,
        actualPayment: null,
        paymentMethod: null,
        invoiceStatus: null,
        invoiceTitle: null,
        invoiceType: null,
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
      this.title = "添加账单管理"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getBill(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改账单管理"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateBill(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addBill(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除账单管理编号为"' + ids + '"的数据项？').then(function() {
        return delBill(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('hotel/bill/export', {
        ...this.queryParams
      }, `bill_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
