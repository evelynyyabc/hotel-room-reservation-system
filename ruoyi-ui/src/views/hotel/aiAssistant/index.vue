<template>
  <div class="app-container">
    <el-card class="assistant-card">
      <div slot="header" class="assistant-header">
        <div>
          <span class="assistant-title">酒店AI助手</span>
          <span class="assistant-subtitle">前台业务问答 / 验收辅助 / Coze智能体</span>
        </div>
        <el-button type="primary" icon="el-icon-link" size="mini" @click="openCoze">打开Coze深度追问</el-button>
      </div>

      <el-alert
        title="服务对象：酒店前台、酒店管理员、客房运营人员。可直接在系统内提问，也可以跳转 Coze 智能体继续追问。"
        type="success"
        show-icon
        :closable="false"
      />

      <el-descriptions :column="2" border class="agent-info">
        <el-descriptions-item label="智能体名称">酒店客房预订管理系统业务助手</el-descriptions-item>
        <el-descriptions-item label="Coze项目ID">7659414094373470251</el-descriptions-item>
        <el-descriptions-item label="服务对象">酒店前台、酒店管理员、客房运营人员</el-descriptions-item>
        <el-descriptions-item label="适用场景">预订、入住、退房、账单、清洁、OCR核对</el-descriptions-item>
      </el-descriptions>

      <div class="quick-questions">
        <el-button
          v-for="item in quickQuestions"
          :key="item"
          size="mini"
          plain
          @click="askQuick(item)"
        >{{ item }}</el-button>
      </div>

      <div ref="chatBody" class="chat-body">
        <div
          v-for="(message, index) in messages"
          :key="index"
          class="chat-row"
          :class="message.role"
        >
          <div class="chat-bubble">
            <div class="chat-role">{{ message.role === 'user' ? '我' : '酒店AI助手' }}</div>
            <div class="chat-text">{{ message.content }}</div>
          </div>
        </div>
      </div>

      <div class="chat-input">
        <el-input
          v-model="question"
          type="textarea"
          :rows="3"
          placeholder="例如：客人预订了豪华大床房但没有分配房间，办理入住时应该怎么做？"
          @keyup.enter.native="sendQuestion"
        />
        <div class="chat-actions">
          <el-button icon="el-icon-document-copy" @click="copyPrompt">复制业务提问模板</el-button>
          <el-button type="primary" icon="el-icon-s-promotion" @click="sendQuestion">发送</el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: "HotelAiAssistant",
  data() {
    return {
      question: "",
      quickQuestions: [
        "预订后如何办理入住？",
        "退房结算要检查什么？",
        "房间变成脏房后怎么办？",
        "OCR识别身份证后要核对什么？"
      ],
      messages: [
        {
          role: "assistant",
          content: "你好，我是酒店业务助手。你可以问我预订、入住、退房结算、账单明细、清洁任务、身份证OCR核对等问题。"
        }
      ],
      prompt: `你是酒店客房预订管理系统业务助手，服务对象是酒店前台、酒店管理员和客房运营人员。请用简洁、准确的业务语言回答问题。
你可以协助完成：
1. 根据客户需求推荐合适房型，并说明价格、容纳人数和注意事项。
2. 指导前台办理预订、入住、退房结算和账单说明。
3. 根据房间状态判断房间是否可预订、可入住、需清洁或需维修。
4. 辅助解释身份证OCR识别结果，提醒前台核对姓名、身份证号和手机号。
5. 根据退房情况提醒生成清洁任务，并说明清洁完成后房间应恢复为空闲状态。`
    }
  },
  methods: {
    openCoze() {
      window.open("https://code.coze.cn/p/7659414094373470251", "_blank")
    },
    copyPrompt() {
      navigator.clipboard.writeText(this.prompt).then(() => {
        this.$modal.msgSuccess("已复制")
      })
    },
    askQuick(text) {
      this.question = text
      this.sendQuestion()
    },
    sendQuestion() {
      const text = this.question && this.question.trim()
      if (!text) {
        this.$modal.msgWarning("请输入问题")
        return
      }
      this.messages.push({ role: "user", content: text })
      this.messages.push({ role: "assistant", content: this.answerQuestion(text) })
      this.question = ""
      this.$nextTick(() => {
        if (this.$refs.chatBody) {
          this.$refs.chatBody.scrollTop = this.$refs.chatBody.scrollHeight
        }
      })
    },
    answerQuestion(text) {
      if (/预订|订房|房型/.test(text)) {
        return "预订时先选择客户和房型，填写预计入住日期、退房日期和入住天数。房间可以先不分配，因为真实酒店通常是先订房型，办理入住时再从同房型空闲房间中安排具体房间。"
      }
      if (/入住|分配房间|办理入住/.test(text)) {
        return "办理入住时先核对客户身份和预订信息，再确认同房型是否有空闲房。如果预订没有房间号，系统会按房型自动分配空闲房；办理成功后，预订状态变为已转入住，房间状态变为入住中。"
      }
      if (/退房|结算|账单/.test(text)) {
        return "退房结算时要核对入住天数、房费、押金、账单明细和支付方式。确认后系统生成账单，入住记录变为已退房，房间变为脏房，并自动生成清洁任务。"
      }
      if (/清洁|脏房|空闲/.test(text)) {
        return "房间变为脏房后，客房人员需要在清洁任务管理中处理：开始清洁、完成清洁、管理员检查通过。检查通过后房间恢复为空闲，才能继续安排新的客人入住。"
      }
      if (/OCR|身份证|证件|识别/.test(text)) {
        return "OCR识别身份证后，前台要人工核对姓名、身份证号、手机号和入住人是否一致。OCR结果只能辅助录入，不能完全代替人工确认。"
      }
      return "这个问题可以按酒店核心闭环来判断：先看它属于预订、入住、退房、账单还是清洁；再检查当前记录状态；最后执行对应按钮。如果需要更复杂的分析，可以点击右上角打开 Coze 深度追问。"
    }
  }
}
</script>

<style scoped>
.assistant-card {
  max-width: 1180px;
}

.assistant-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.assistant-title {
  font-size: 18px;
  font-weight: 600;
  margin-right: 12px;
}

.assistant-subtitle {
  color: #909399;
  font-size: 13px;
}

.agent-info {
  margin-top: 16px;
}

.quick-questions {
  margin: 16px 0;
}

.quick-questions .el-button {
  margin-bottom: 8px;
}

.chat-body {
  height: 360px;
  overflow-y: auto;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  background: #f7f9fc;
  padding: 16px;
}

.chat-row {
  display: flex;
  margin-bottom: 12px;
}

.chat-row.user {
  justify-content: flex-end;
}

.chat-bubble {
  max-width: 72%;
  padding: 12px 14px;
  border-radius: 6px;
  background: #fff;
  border: 1px solid #e4e7ed;
  line-height: 1.7;
  white-space: pre-wrap;
}

.chat-row.user .chat-bubble {
  color: #fff;
  background: #409eff;
  border-color: #409eff;
}

.chat-role {
  font-size: 12px;
  opacity: 0.75;
  margin-bottom: 4px;
}

.chat-text {
  font-size: 14px;
}

.chat-input {
  margin-top: 16px;
}

.chat-actions {
  margin-top: 10px;
  text-align: right;
}
</style>
