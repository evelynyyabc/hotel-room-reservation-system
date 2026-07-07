import request from '@/utils/request'

// 查询图片识别管理列表
export function listOcrRecord(query) {
  return request({
    url: '/hotel/ocrRecord/list',
    method: 'get',
    params: query
  })
}

// 查询图片识别管理详细
export function getOcrRecord(ocrId) {
  return request({
    url: '/hotel/ocrRecord/' + ocrId,
    method: 'get'
  })
}

// 新增图片识别管理
export function addOcrRecord(data) {
  return request({
    url: '/hotel/ocrRecord',
    method: 'post',
    data: data
  })
}

// 修改图片识别管理
export function updateOcrRecord(data) {
  return request({
    url: '/hotel/ocrRecord',
    method: 'put',
    data: data
  })
}

// 删除图片识别管理
export function delOcrRecord(ocrId) {
  return request({
    url: '/hotel/ocrRecord/' + ocrId,
    method: 'delete'
  })
}

// 上传图片并执行OCR识别
export function recognizeOcr(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/hotel/ocr/recognize',
    method: 'post',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data',
      isToken: false,
      repeatSubmit: false
    },
    timeout: 60000
  })
}
