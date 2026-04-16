import request from './request'

export const orderApi = {
  getList() {
    return request.get('/order/list')
  },

  getById(id) {
    return request.get(`/order/${id}`)
  },

  create(data, productIds, numbers) {
    return request.post('/order/create', data, {
      params: { productIds: productIds.join(','), numbers: numbers.join(',') }
    })
  },

  updateStatus(id, status) {
    return request.put(`/order/status/${id}`, null, { params: { status } })
  },

  delete(id) {
    return request.delete(`/order/${id}`)
  },

  getItems(orderId) {
    return request.get(`/order/items/${orderId}`)
  }
}

export const adminApi = {
  login(data) {
    return request.post('/admin/login', data)
  },

  logout() {
    return request.get('/admin/logout')
  },

  checkLogin() {
    return request.get('/admin/checkLogin')
  }
}
