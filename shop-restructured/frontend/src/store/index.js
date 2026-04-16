import { createStore } from 'vuex'
import axios from 'axios'

axios.defaults.baseURL = 'http://localhost:8080'
axios.defaults.withCredentials = true

export default createStore({
  state: {
    username: localStorage.getItem('username') || '',
    adminUsername: localStorage.getItem('adminUsername') || '',
    cartCount: 0
  },
  getters: {
    isLoggedIn: state => !!state.username,
    isAdminLoggedIn: state => !!state.adminUsername
  },
  mutations: {
    SET_USERNAME(state, username) {
      state.username = username
      if (username) {
        localStorage.setItem('username', username)
      } else {
        localStorage.removeItem('username')
      }
    },
    SET_ADMIN_USERNAME(state, username) {
      state.adminUsername = username
      if (username) {
        localStorage.setItem('adminUsername', username)
      } else {
        localStorage.removeItem('adminUsername')
      }
    },
    SET_CART_COUNT(state, count) {
      state.cartCount = count
    }
  },
  actions: {
    async login({ commit }, { username, password }) {
      const formData = new URLSearchParams()
      formData.append('username', username)
      formData.append('password', password)
      
      const response = await axios.post('/api/user/login', formData, {
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' }
      })
      
      if (response.data.code === 200) {
        commit('SET_USERNAME', username)
      }
      return response.data
    },
    async logout({ commit }) {
      await axios.post('/api/user/logout')
      commit('SET_USERNAME', '')
    },
    async adminLogin({ commit }, { username, password }) {
      const formData = new URLSearchParams()
      formData.append('username', username)
      formData.append('password', password)
      
      const response = await axios.post('/api/admin/login', formData, {
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' }
      })
      
      if (response.data.code === 200) {
        commit('SET_ADMIN_USERNAME', username)
      }
      return response.data
    },
    async adminLogout({ commit }) {
      await axios.post('/api/admin/logout')
      commit('SET_ADMIN_USERNAME', '')
    }
  }
})
