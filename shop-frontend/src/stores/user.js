import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { userApi } from '@/api/user'

export const useUserStore = defineStore('user', () => {
  const username = ref(localStorage.getItem('username') || '')
  const isAdmin = ref(localStorage.getItem('isAdmin') === 'true')
  const userId = ref(localStorage.getItem('userId') || '')

  const isLoggedIn = computed(() => !!username.value)

  function setUsername(name) {
    username.value = name
    localStorage.setItem('username', name)
  }

  function setAdmin(admin) {
    isAdmin.value = admin
    localStorage.setItem('isAdmin', admin)
  }

  function setUserId(id) {
    userId.value = id
    localStorage.setItem('userId', id)
  }

  async function checkLogin() {
    try {
      const res = await userApi.checkLogin()
      if (res.code === 200 && res.data) {
        return true
      }
      return false
    } catch {
      return false
    }
  }

  function logout() {
    username.value = ''
    isAdmin.value = false
    userId.value = ''
    localStorage.removeItem('username')
    localStorage.removeItem('isAdmin')
    localStorage.removeItem('userId')
  }

  return {
    username,
    isAdmin,
    userId,
    isLoggedIn,
    setUsername,
    setAdmin,
    setUserId,
    checkLogin,
    logout
  }
})
