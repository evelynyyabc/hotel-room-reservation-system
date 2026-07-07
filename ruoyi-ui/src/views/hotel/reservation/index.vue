<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="预订编号" prop="reservationCode">
        <el-input
          v-model="queryParams.reservationCode"
          placeholder="请输入预订编号"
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
      <el-form-item label="房型" prop="roomTypeId">
        <el-select
          v-model="queryParams.roomTypeId"
          placeholder="请选择房型"
          clearable
        >
          <el-option v-for="item in hotelRoomTypes" :key="item.id" :label="item.typeName" :value="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="房间" prop="roomId">
        <el-select
          v-model="queryParams.roomId"
          placeholder="入住时可再分配"
          clearable
        >
          <el-option v-for="item in hotelRooms" :key="item.id" :label="item.roomNumber" :value="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="预计入住日期" prop="checkInDate">
        <el-date-picker clearable
          v-model="queryParams.checkInDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择预计入住日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="预计退房日期" prop="checkOutDate">
        <el-date-picker clearable
          v-model="queryParams.checkOutDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择预计退房日期">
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
      <el-form-item label="预估总房费" prop="estimatedPrice">
        <el-input
          v-model="queryParams.estimatedPrice"
          placeholder="请输入预估总房费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="取消原因" prop="cancelReason">
        <el-input
          v-model="queryParams.cancelReason"
          placeholder="请输入取消原因"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="预订来源" prop="source">
        <el-input
          v-model="queryParams.source"
          placeholder="请输入预订来源"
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
          v-hasPermi="['hotel:reservation:add']"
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
          v-hasPermi="['hotel:reservation:edit']"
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
          v-hasPermi="['hotel:reservation:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['hotel:reservation:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="reservationList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="预订编号" align="center" prop="reservationCode" />
      <el-table-column label="客户" align="center" prop="customerId">
        <template slot-scope="scope">{{ customerName(scope.row.customerId) }}</template>
      </el-table-column>
      <el-table-column label="房型" align="center" prop="roomTypeId">
        <template slot-scope="scope">{{ roomTypeName(scope.row.roomTypeId) }}</template>
      </el-table-column>
      <el-table-column label="房间" align="center" prop="roomId">
        <template slot-scope="scope">{{ roomName(scope.row.roomId) }}</template>
      </el-table-column>
      <el-table-column label="预计入住日期" align="center" prop="checkInDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkInDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="预计退房日期" align="center" prop="checkOutDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkOutDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="入住天数" align="center" prop="nights" />
      <el-table-column label="预估总房费" align="center" prop="estimatedPrice" />
      <el-table-column label="预订状态" align="center" prop="status">
        <template slot-scope="scope">
          <el-tag :type="optionType(reservationStatusOptions, scope.row.status)">
            {{ optionLabel(reservationStatusOptions, scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="取消原因" align="center" prop="cancelReason" />
      <el-table-column label="预订来源" align="center" prop="source">
        <template slot-scope="scope">{{ sourceName(scope.row.source) }}</template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.status !== '2' && scope.row.status !== '3' && scope.row.status !== '4'"
            size="mini"
            type="text"
            icon="el-icon-s-home"
            @click="handleCheckIn(scope.row)"
            v-hasPermi="['hotel:reservation:edit']"
          >转入住</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['hotel:reservation:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['hotel:reservation:remove']"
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

    <!-- 添加或修改客房预订管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="预订编号" prop="reservationCode">
              <el-input v-model="form.reservationCode" placeholder="请输入预订编号" />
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
            <el-form-item label="房型" prop="roomTypeId">
              <el-select v-model="form.roomTypeId" placeholder="请选择房型" filterable>
                <el-option v-for="item in hotelRoomTypes" :key="item.id" :label="item.typeName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="房间" prop="roomId">
              <el-select v-model="form.roomId" placeholder="可不选，入住时自动分配" clearable filterable>
                <el-option v-for="item in hotelRooms" :key="item.id" :label="item.roomNumber" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预计入住日期" prop="checkInDate">
              <el-date-picker clearable
                v-model="form.checkInDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择预计入住日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预计退房日期" prop="checkOutDate">
              <el-date-picker clearable
                v-model="form.checkOutDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择预计退房日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="入住天数" prop="nights">
              <el-input v-model="form.nights" placeholder="请输入入住天数" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预估总房费" prop="estimatedPrice">
              <el-input v-model="form.estimatedPrice" placeholder="请输入预估总房费" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="取消原因" prop="cancelReason">
              <el-input v-model="form.cancelReason" placeholder="请输入取消原因" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预订来源" prop="source">
              <el-input v-model="form.source" placeholder="请输入预订来源" />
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
import { listReservation, getReservation, delReservation, addReservation, updateReservation, checkInReservation } from "@/api/hotel/reservation"
import hotelDisplay from "@/views/hotel/mixins/hotelDisplay"

export default {
  name: "Reservation",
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
      // 客房预订管理表格数据
      reservationList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        reservationCode: null,
        customerId: null,
        roomTypeId: null,
        roomId: null,
        checkInDate: null,
        checkOutDate: null,
        nights: null,
        estimatedPrice: null,
        status: "0",
        cancelReason: null,
        source: "phone",
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        reservationCode: [
          { required: true, message: "预订编号不能为空", trigger: "blur" }
        ],
        customerId: [
          { required: true, message: "客户ID不能为空", trigger: "blur" }
        ],
        roomTypeId: [
          { required: true, message: "房型ID不能为空", trigger: "blur" }
        ],
        checkInDate: [
          { required: true, message: "预计入住日期不能为空", trigger: "blur" }
        ],
        checkOutDate: [
          { required: true, message: "预计退房日期不能为空", trigger: "blur" }
        ],
        nights: [
          { required: true, message: "入住天数不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "预订状态(0待确认 1已确认 2已转入住 3已取消 4NoShow)不能为空", trigger: "change" }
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
    /** 查询客房预订管理列表 */
    getList() {
      this.loading = true
      listReservation(this.queryParams).then(response => {
        this.reservationList = response.rows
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
        reservationCode: null,
        customerId: null,
        roomTypeId: null,
        roomId: null,
        checkInDate: null,
        checkOutDate: null,
        nights: null,
        estimatedPrice: null,
        status: null,
        cancelReason: null,
        source: null,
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
      this.title = "添加客房预订管理"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getReservation(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改客房预订管理"
      })
    },
    /** 预订转入住 */
    handleCheckIn(row) {
      this.$prompt("请输入押金金额", "办理入住", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        inputValue: "0",
        inputPattern: /^(0|[1-9]\d*)(\.\d{1,2})?$/,
        inputErrorMessage: "请输入正确金额"
      }).then(({ value }) => {
        return checkInReservation(row.id, value)
      }).then(response => {
        this.$modal.msgSuccess(response.msg || "办理入住成功")
        this.getList()
      }).catch(() => {})
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateReservation(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addReservation(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除客房预订管理编号为"' + ids + '"的数据项？').then(function() {
        return delReservation(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('hotel/reservation/export', {
        ...this.queryParams
      }, `reservation_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
