import request from './request'

export const userApi = {
  login(data) {
    return request.post('/user/login', data)
  },

  logout() {
    return request.get('/user/logout')
  },

  register(data) {
    return request.post('/user/register', data)
  },

  getInfo() {
    return request.get('/user/info')
  },

  updateInfo(data) {
    return request.put('/user/update', data)
  },

  checkLogin() {
    return request.get('/user/checkLogin')
  }
}
