<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="入住编号" prop="checkInCode">
        <el-input
          v-model="queryParams.checkInCode"
          placeholder="请输入入住编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="预订ID(散客为空)" prop="reservationId">
        <el-input
          v-model="queryParams.reservationId"
          placeholder="请输入预订ID(散客为空)"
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
      <el-form-item label="房型" prop="roomTypeId">
        <el-select
          v-model="queryParams.roomTypeId"
          placeholder="请选择房型"
          clearable
        >
          <el-option v-for="item in hotelRoomTypes" :key="item.id" :label="item.typeName" :value="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="实际入住日期" prop="checkInDate">
        <el-date-picker clearable
          v-model="queryParams.checkInDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择实际入住日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="预计退房日期" prop="expectedCheckOutDate">
        <el-date-picker clearable
          v-model="queryParams.expectedCheckOutDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择预计退房日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="实际退房日期" prop="actualCheckOutDate">
        <el-date-picker clearable
          v-model="queryParams.actualCheckOutDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择实际退房日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="入住天数" prop="nights">
        <el-input
          v-model="queryParams.nights"
          placeholder="请输入入住天数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="入住时房费单价快照" prop="pricePerNight">
        <el-input
          v-model="queryParams.pricePerNight"
          placeholder="请输入入住时房费单价快照"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="押金金额" prop="depositAmount">
        <el-input
          v-model="queryParams.depositAmount"
          placeholder="请输入押金金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="房费总额" prop="totalRoomCharge">
        <el-input
          v-model="queryParams.totalRoomCharge"
          placeholder="请输入房费总额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="附加消费总额" prop="totalExtraCharge">
        <el-input
          v-model="queryParams.totalExtraCharge"
          placeholder="请输入附加消费总额"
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
      <el-form-item label="已退还押金" prop="depositReturned">
        <el-input
          v-model="queryParams.depositReturned"
          placeholder="请输入已退还押金"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否有换房(0否 1是)" prop="hasRoomChange">
        <el-input
          v-model="queryParams.hasRoomChange"
          placeholder="请输入是否有换房(0否 1是)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="换房前原房间ID" prop="originalRoomId">
        <el-input
          v-model="queryParams.originalRoomId"
          placeholder="请输入换房前原房间ID"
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
          v-hasPermi="['hotel:checkIn:add']"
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
          v-hasPermi="['hotel:checkIn:edit']"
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
          v-hasPermi="['hotel:checkIn:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['hotel:checkIn:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="checkInList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="入住编号" align="center" prop="checkInCode" />
      <el-table-column label="预订" align="center" prop="reservationId">
        <template slot-scope="scope">{{ scope.row.reservationId || "散客入住" }}</template>
      </el-table-column>
      <el-table-column label="客户" align="center" prop="customerId">
        <template slot-scope="scope">{{ customerName(scope.row.customerId) }}</template>
      </el-table-column>
      <el-table-column label="房间" align="center" prop="roomId">
        <template slot-scope="scope">{{ roomName(scope.row.roomId) }}</template>
      </el-table-column>
      <el-table-column label="房型" align="center" prop="roomTypeId">
        <template slot-scope="scope">{{ roomTypeName(scope.row.roomTypeId) }}</template>
      </el-table-column>
      <el-table-column label="实际入住日期" align="center" prop="checkInDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkInDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="预计退房日期" align="center" prop="expectedCheckOutDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expectedCheckOutDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="实际退房日期" align="center" prop="actualCheckOutDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.actualCheckOutDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="入住天数" align="center" prop="nights" />
      <el-table-column label="入住时房费单价快照" align="center" prop="pricePerNight" />
      <el-table-column label="押金金额" align="center" prop="depositAmount" />
      <el-table-column label="房费总额" align="center" prop="totalRoomCharge" />
      <el-table-column label="附加消费总额" align="center" prop="totalExtraCharge" />
      <el-table-column label="账单总金额" align="center" prop="totalAmount" />
      <el-table-column label="已退还押金" align="center" prop="depositReturned" />
      <el-table-column label="是否换房" align="center" prop="hasRoomChange">
        <template slot-scope="scope">{{ yesNo(scope.row.hasRoomChange) }}</template>
      </el-table-column>
      <el-table-column label="原房间" align="center" prop="originalRoomId">
        <template slot-scope="scope">{{ roomName(scope.row.originalRoomId) }}</template>
      </el-table-column>
      <el-table-column label="入住状态" align="center" prop="status">
        <template slot-scope="scope">
          <el-tag :type="optionType(checkInStatusOptions, scope.row.status)">
            {{ optionLabel(checkInStatusOptions, scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.status === '0'"
            size="mini"
            type="text"
            icon="el-icon-finished"
            @click="handleCheckout(scope.row)"
            v-hasPermi="['hotel:checkIn:edit']"
          >退房结算</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['hotel:checkIn:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['hotel:checkIn:remove']"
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

    <!-- 添加或修改入住登记管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="入住编号" prop="checkInCode">
              <el-input v-model="form.checkInCode" placeholder="请输入入住编号" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预订ID(散客为空)" prop="reservationId">
              <el-input v-model="form.reservationId" placeholder="请输入预订ID(散客为空)" />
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
            <el-form-item label="房型" prop="roomTypeId">
              <el-select v-model="form.roomTypeId" placeholder="请选择房型" filterable>
                <el-option v-for="item in hotelRoomTypes" :key="item.id" :label="item.typeName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="实际入住日期" prop="checkInDate">
              <el-date-picker clearable
                v-model="form.checkInDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择实际入住日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预计退房日期" prop="expectedCheckOutDate">
              <el-date-picker clearable
                v-model="form.expectedCheckOutDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择预计退房日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="实际退房日期" prop="actualCheckOutDate">
              <el-date-picker clearable
                v-model="form.actualCheckOutDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择实际退房日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="入住天数" prop="nights">
              <el-input v-model="form.nights" placeholder="请输入入住天数" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="入住时房费单价快照" prop="pricePerNight">
              <el-input v-model="form.pricePerNight" placeholder="请输入入住时房费单价快照" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="押金金额" prop="depositAmount">
              <el-input v-model="form.depositAmount" placeholder="请输入押金金额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="房费总额" prop="totalRoomCharge">
              <el-input v-model="form.totalRoomCharge" placeholder="请输入房费总额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="附加消费总额" prop="totalExtraCharge">
              <el-input v-model="form.totalExtraCharge" placeholder="请输入附加消费总额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="账单总金额" prop="totalAmount">
              <el-input v-model="form.totalAmount" placeholder="请输入账单总金额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="已退还押金" prop="depositReturned">
              <el-input v-model="form.depositReturned" placeholder="请输入已退还押金" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="是否有换房(0否 1是)" prop="hasRoomChange">
              <el-input v-model="form.hasRoomChange" placeholder="请输入是否有换房(0否 1是)" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="换房前原房间ID" prop="originalRoomId">
              <el-input v-model="form.originalRoomId" placeholder="请输入换房前原房间ID" />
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
import { listCheckIn, getCheckIn, delCheckIn, addCheckIn, updateCheckIn, checkoutCheckIn } from "@/api/hotel/checkIn"
import hotelDisplay from "@/views/hotel/mixins/hotelDisplay"

export default {
  name: "CheckIn",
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
      // 入住登记管理表格数据
      checkInList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        checkInCode: null,
        reservationId: null,
        customerId: null,
        roomId: null,
        roomTypeId: null,
        checkInDate: null,
        expectedCheckOutDate: null,
        actualCheckOutDate: null,
        nights: null,
        pricePerNight: null,
        depositAmount: null,
        totalRoomCharge: null,
        totalExtraCharge: null,
        totalAmount: null,
        depositReturned: null,
        hasRoomChange: "0",
        originalRoomId: null,
        status: "0",
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        checkInCode: [
          { required: true, message: "入住编号不能为空", trigger: "blur" }
        ],
        customerId: [
          { required: true, message: "客户ID不能为空", trigger: "blur" }
        ],
        roomId: [
          { required: true, message: "房间ID不能为空", trigger: "blur" }
        ],
        roomTypeId: [
          { required: true, message: "房型ID不能为空", trigger: "blur" }
        ],
        checkInDate: [
          { required: true, message: "实际入住日期不能为空", trigger: "blur" }
        ],
        expectedCheckOutDate: [
          { required: true, message: "预计退房日期不能为空", trigger: "blur" }
        ],
        nights: [
          { required: true, message: "入住天数不能为空", trigger: "blur" }
        ],
        pricePerNight: [
          { required: true, message: "入住时房费单价快照不能为空", trigger: "blur" }
        ],
        hasRoomChange: [
          { required: true, message: "是否有换房(0否 1是)不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "入住状态(0入住中 1已退房 2提前退房)不能为空", trigger: "change" }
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
    /** 查询入住登记管理列表 */
    getList() {
      this.loading = true
      listCheckIn(this.queryParams).then(response => {
        this.checkInList = response.rows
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
        checkInCode: null,
        reservationId: null,
        customerId: null,
        roomId: null,
        roomTypeId: null,
        checkInDate: null,
        expectedCheckOutDate: null,
        actualCheckOutDate: null,
        nights: null,
        pricePerNight: null,
        depositAmount: null,
        totalRoomCharge: null,
        totalExtraCharge: null,
        totalAmount: null,
        depositReturned: null,
        hasRoomChange: null,
        originalRoomId: null,
        status: null,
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
      this.open = true
      this.title = "添加入住登记管理"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getCheckIn(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改入住登记管理"
      })
    },
    /** 退房结算 */
    handleCheckout(row) {
      this.$prompt("请输入支付方式（cash/wechat/alipay/card）", "退房结算", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        inputValue: "cash"
      }).then(({ value }) => {
        return checkoutCheckIn(row.id, value)
      }).then(response => {
        this.$modal.msgSuccess(response.msg || "退房结算成功")
        this.getList()
      }).catch(() => {})
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCheckIn(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addCheckIn(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除入住登记管理编号为"' + ids + '"的数据项？').then(function() {
        return delCheckIn(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('hotel/checkIn/export', {
        ...this.queryParams
      }, `checkIn_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
