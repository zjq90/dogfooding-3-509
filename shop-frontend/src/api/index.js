import request from '@/utils/request'

export const adminLogin = (data) => request.post('/admin/login', data)
export const adminLogout = () => request.post('/admin/logout')

export const userLogin = (data) => request.post('/user/login', data)
export const userRegister = (data) => request.post('/user/register', data)
export const userLogout = () => request.post('/user/logout')
export const getUserList = () => request.get('/user/list')
export const deleteUser = (uid) => request.delete(`/user/${uid}`)

export const getProductPage = (params) => request.get('/product/page', { params })
export const getProductList = () => request.get('/product/list')
export const getNewProducts = () => request.get('/product/new')
export const getHotProducts = () => request.get('/product/hot')
export const getProductDetail = (pid) => request.get(`/product/${pid}`)
export const searchProducts = (keyword) => request.get('/product/search', { params: { keyword } })
export const addProduct = (data) => request.post('/product', data)
export const updateProduct = (data) => request.put('/product', data)
export const deleteProduct = (pid) => request.delete(`/product/${pid}`)
export const uploadImage = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/product/upload', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export const getOrderPage = (params) => request.get('/order/page', { params })
export const getOrderByUserId = (uid) => request.get(`/order/user/${uid}`)
export const getOrderDetail = (fid) => request.get(`/order/${fid}`)
export const addOrder = (data) => request.post('/order', data)
export const updateOrderStatus = (fid, status) => request.put('/order/status', null, { params: { fid, status } })
export const deleteOrder = (fid) => request.delete(`/order/${fid}`)
