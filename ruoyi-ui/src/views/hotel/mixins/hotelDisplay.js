import { listCustomer } from "@/api/hotel/customer"
import { listRoomType } from "@/api/hotel/roomType"
import { listRoom } from "@/api/hotel/room"

export default {
  data() {
    return {
      hotelCustomers: [],
      hotelRoomTypes: [],
      hotelRooms: [],
      customerMap: {},
      roomTypeMap: {},
      roomMap: {},
      roomStatusOptions: [
        { label: "空闲", value: "0", type: "success" },
        { label: "已预订", value: "1", type: "warning" },
        { label: "入住中", value: "2", type: "danger" },
        { label: "清洁中", value: "3", type: "" },
        { label: "维修中", value: "4", type: "info" },
        { label: "脏房", value: "5", type: "warning" }
      ],
      reservationStatusOptions: [
        { label: "待确认", value: "0", type: "info" },
        { label: "已确认", value: "1", type: "success" },
        { label: "已转入住", value: "2", type: "" },
        { label: "已取消", value: "3", type: "danger" },
        { label: "NoShow", value: "4", type: "warning" }
      ],
      checkInStatusOptions: [
        { label: "入住中", value: "0", type: "success" },
        { label: "已退房", value: "1", type: "info" },
        { label: "提前退房", value: "2", type: "warning" }
      ],
      billStatusOptions: [
        { label: "未结算", value: "0", type: "warning" },
        { label: "已结算", value: "1", type: "success" }
      ],
      invoiceStatusOptions: [
        { label: "未开票", value: "0", type: "info" },
        { label: "已开票", value: "1", type: "success" }
      ],
      billItemTypeOptions: [
        { label: "房费", value: "0" },
        { label: "迷你吧", value: "1" },
        { label: "洗衣", value: "2" },
        { label: "加床", value: "3" },
        { label: "延迟退房", value: "4" },
        { label: "其他", value: "5" }
      ]
    }
  },
  created() {
    this.loadHotelDisplayOptions()
  },
  methods: {
    loadHotelDisplayOptions() {
      listCustomer({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.hotelCustomers = response.rows || []
        this.customerMap = this.hotelCustomers.reduce((map, item) => {
          map[item.id] = item.name || `客户${item.id}`
          return map
        }, {})
      })
      listRoomType({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.hotelRoomTypes = response.rows || []
        this.roomTypeMap = this.hotelRoomTypes.reduce((map, item) => {
          map[item.id] = item.typeName || `房型${item.id}`
          return map
        }, {})
      })
      listRoom({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.hotelRooms = response.rows || []
        this.roomMap = this.hotelRooms.reduce((map, item) => {
          map[item.id] = item.roomNumber || `房间${item.id}`
          return map
        }, {})
      })
    },
    customerName(id) {
      return id == null || id === "" ? "散客/未选择" : (this.customerMap[id] || `客户#${id}`)
    },
    roomTypeName(id) {
      return id == null || id === "" ? "未选择" : (this.roomTypeMap[id] || `房型#${id}`)
    },
    roomName(id) {
      return id == null || id === "" ? "入住时分配" : (this.roomMap[id] || `房间#${id}`)
    },
    optionLabel(options, value) {
      const item = options.find(option => option.value === String(value))
      return item ? item.label : value
    },
    optionType(options, value) {
      const item = options.find(option => option.value === String(value))
      return item ? item.type : "info"
    },
    sourceName(value) {
      return { phone: "电话", web: "官网", walkin: "散客", ota: "OTA平台" }[value] || value || "-"
    },
    paymentName(value) {
      return { cash: "现金", wechat: "微信", alipay: "支付宝", card: "银行卡" }[value] || value || "-"
    },
    yesNo(value) {
      return String(value) === "1" ? "是" : "否"
    }
  }
}
