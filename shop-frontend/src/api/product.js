import request from './request'

export const productApi = {
  getList() {
    return request.get('/product/list')
  },

  getPage(pageNum = 1, pageSize = 10) {
    return request.get('/product/page', { params: { pageNum, pageSize } })
  },

  getById(id) {
    return request.get(`/product/${id}`)
  },

  search(pname) {
    return request.get('/product/search', { params: { pname } })
  },

  getNew() {
    return request.get('/product/new')
  },

  getHot() {
    return request.get('/product/hot')
  },

  add(data, file) {
    const formData = new FormData()
    Object.keys(data).forEach(key => {
      formData.append(key, data[key])
    })
    if (file) {
      formData.append('file', file)
    }
    return request.post('/product/add', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  },

  update(data, file) {
    const formData = new FormData()
    Object.keys(data).forEach(key => {
      formData.append(key, data[key])
    })
    if (file) {
      formData.append('file', file)
    }
    return request.put('/product/update', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  },

  delete(id) {
    return request.delete(`/product/${id}`)
  }
}
