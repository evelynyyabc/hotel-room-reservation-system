<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="智能体名称" prop="agentName">
        <el-input
          v-model="queryParams.agentName"
          placeholder="请输入智能体名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="绑定大模型" prop="agentModel">
        <el-input
          v-model="queryParams.agentModel"
          placeholder="请输入绑定大模型"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="智能体类型 0问答助手 1数据分析 2代码生成" prop="agentType">
        <el-select v-model="queryParams.agentType" placeholder="请选择智能体类型 0问答助手 1数据分析 2代码生成" clearable>
          <el-option
            v-for="dict in dict.type.demo_agent_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启用状态 0正常 1停用" prop="agentStatus">
        <el-select v-model="queryParams.agentStatus" placeholder="请选择启用状态 0正常 1停用" clearable>
          <el-option
            v-for="dict in dict.type.sys_normal_disable"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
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
          v-hasPermi="['demo:agent:add']"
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
          v-hasPermi="['demo:agent:edit']"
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
          v-hasPermi="['demo:agent:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['demo:agent:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="agentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="智能体主键ID" align="center" prop="agentId" />
      <el-table-column label="智能体名称" align="center" prop="agentName" />
      <el-table-column label="绑定大模型" align="center" prop="agentModel" />
      <el-table-column label="智能体类型 0问答助手 1数据分析 2代码生成" align="center" prop="agentType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.demo_agent_type" :value="scope.row.agentType"/>
        </template>
      </el-table-column>
      <el-table-column label="启用状态 0正常 1停用" align="center" prop="agentStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.agentStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['demo:agent:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['demo:agent:remove']"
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

    <!-- 添加或修改演示-Coze云端AI智能体项目对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="智能体名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入智能体名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="绑定大模型" prop="agentModel">
              <el-input v-model="form.agentModel" placeholder="请输入绑定大模型" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="智能体类型 0问答助手 1数据分析 2代码生成" prop="agentType">
              <el-select v-model="form.agentType" placeholder="请选择智能体类型 0问答助手 1数据分析 2代码生成">
                <el-option
                  v-for="dict in dict.type.demo_agent_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="模型调用密钥" prop="apiKey">
              <el-input v-model="form.apiKey" placeholder="请输入模型调用密钥" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="启用状态 0正常 1停用" prop="agentStatus">
              <el-radio-group v-model="form.agentStatus">
                <el-radio
                  v-for="dict in dict.type.sys_normal_disable"
                  :key="dict.value"
                  :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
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
import { listAgent, getAgent, delAgent, addAgent, updateAgent } from "@/api/demo/agent"

export default {
  name: "Agent",
  dicts: ['demo_agent_type', 'sys_normal_disable'],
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
      // 演示-Coze云端AI智能体项目表格数据
      agentList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        agentName: null,
        agentModel: null,
        agentType: null,
        agentStatus: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        agentName: [
          { required: true, message: "智能体名称不能为空", trigger: "blur" }
        ],
        agentType: [
          { required: true, message: "智能体类型 0问答助手 1数据分析 2代码生成不能为空", trigger: "change" }
        ],
        apiKey: [
          { required: true, message: "模型调用密钥不能为空", trigger: "blur" }
        ],
        agentStatus: [
          { required: true, message: "启用状态 0正常 1停用不能为空", trigger: "change" }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询演示-Coze云端AI智能体项目列表 */
    getList() {
      this.loading = true
      listAgent(this.queryParams).then(response => {
        this.agentList = response.rows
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
        agentId: null,
        agentName: null,
        agentModel: null,
        agentType: null,
        apiKey: null,
        agentStatus: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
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
      this.ids = selection.map(item => item.agentId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加演示-Coze云端AI智能体项目"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const agentId = row.agentId || this.ids
      getAgent(agentId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改演示-Coze云端AI智能体项目"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.agentId != null) {
            updateAgent(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addAgent(this.form).then(response => {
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
      const agentIds = row.agentId || this.ids
      this.$modal.confirm('是否确认删除演示-Coze云端AI智能体项目编号为"' + agentIds + '"的数据项？').then(function() {
        return delAgent(agentIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('demo/agent/export', {
        ...this.queryParams
      }, `agent_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
