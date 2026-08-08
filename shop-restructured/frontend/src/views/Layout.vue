<template>
  <div class="layout">
    <!-- Header -->
    <header class="header">
      <div class="header-content">
        <div class="logo">
          <router-link to="/">
            <el-icon size="32" color="#409EFF"><Shop /></el-icon>
            <span class="logo-text">商城</span>
          </router-link>
        </div>
        
        <nav class="nav-menu">
          <router-link to="/" class="nav-item" :class="{ active: $route.path === '/' }">首页</router-link>
          <router-link to="/cart" class="nav-item" :class="{ active: $route.path === '/cart' }">购物车</router-link>
          <router-link v-if="isLoggedIn" to="/my-orders" class="nav-item" :class="{ active: $route.path === '/my-orders' }">我的订单</router-link>
        </nav>
        
        <div class="user-actions">
          <template v-if="isLoggedIn">
            <el-dropdown>
              <span class="user-name">
                {{ username }}
                <el-icon><ArrowDown /></el-icon>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="$router.push('/my-orders')">我的订单</el-dropdown-item>
                  <el-dropdown-item divided @click="logout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template v-else>
            <router-link to="/login" class="login-btn">登录</router-link>
            <router-link to="/register" class="register-btn">注册</router-link>
          </template>
          
          <router-link to="/cart" class="cart-link">
            <el-badge :value="cartCount" class="cart-badge">
              <el-icon size="24"><ShoppingCart /></el-icon>
            </el-badge>
          </router-link>
        </div>
      </div>
    </header>
    
    <!-- Main Content -->
    <main class="main-content">
      <router-view />
    </main>
    
    <!-- Footer -->
    <footer class="footer">
      <div class="footer-content">
        <div class="footer-section">
          <h4>关于我们</h4>
          <p>商城是您的首选购物平台</p>
        </div>
        <div class="footer-section">
          <h4>客户服务</h4>
          <p>客服热线: 96008</p>
          <p>工作时间: 9:00-18:00</p>
        </div>
        <div class="footer-section">
          <h4>购物指南</h4>
          <p>购物流程</p>
          <p>支付方式</p>
        </div>
      </div>
      <div class="copyright">
        <p>&copy; 2024 商城 版权所有</p>
      </div>
    </footer>
  </div>
</template>

<script>
import { computed, onMounted } from 'vue'
import { useStore } from 'vuex'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

export default {
  name: 'Layout',
  setup() {
    const store = useStore()
    const router = useRouter()
    
    const username = computed(() => store.state.username)
    const isLoggedIn = computed(() => store.getters.isLoggedIn)
    const cartCount = computed(() => store.state.cartCount)
    
    const logout = async () => {
      await store.dispatch('logout')
      ElMessage.success('退出成功')
      router.push('/')
    }
    
    const getCart = async () => {
      try {
        const res = await axios.get('/api/cart', { withCredentials: true })
        if (res.data.code === 200) {
          const cart = res.data.data
          const count = cart.items ? cart.items.reduce((sum, item) => sum + item.quantity, 0) : 0
          store.commit('SET_CART_COUNT', count)
        }
      } catch (e) {
        console.error('获取购物车失败')
      }
    }
    
    onMounted(() => {
      getCart()
    })
    
    return {
      username,
      isLoggedIn,
      cartCount,
      logout
    }
  }
}
</script>

<style scoped>
.layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.header {
  background: #fff;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.logo a {
  display: flex;
  align-items: center;
  text-decoration: none;
}

.logo-text {
  font-size: 24px;
  font-weight: bold;
  color: #409EFF;
  margin-left: 8px;
}

.nav-menu {
  display: flex;
  gap: 32px;
}

.nav-item {
  color: #333;
  text-decoration: none;
  font-size: 16px;
  padding: 8px 0;
  position: relative;
  transition: color 0.3s;
}

.nav-item:hover,
.nav-item.active {
  color: #409EFF;
}

.nav-item.active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  height: 2px;
  background: #409EFF;
}

.user-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.user-name {
  cursor: pointer;
  color: #333;
  display: flex;
  align-items: center;
  gap: 4px;
}

.login-btn,
.register-btn {
  padding: 8px 20px;
  border-radius: 4px;
  text-decoration: none;
  transition: all 0.3s;
}

.login-btn {
  color: #409EFF;
  border: 1px solid #409EFF;
}

.login-btn:hover {
  background: #ecf5ff;
}

.register-btn {
  background: #409EFF;
  color: #fff;
}

.register-btn:hover {
  background: #66b1ff;
}

.cart-link {
  color: #333;
  text-decoration: none;
}

.main-content {
  flex: 1;
  max-width: 1200px;
  width: 100%;
  margin: 0 auto;
  padding: 20px;
}

.footer {
  background: #2c3e50;
  color: #fff;
  padding: 40px 20px 20px;
}

.footer-content {
  max-width: 1200px;
  margin: 0 auto;
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 40px;
}

.footer-section h4 {
  font-size: 18px;
  margin-bottom: 16px;
}

.footer-section p {
  color: #bdc3c7;
  line-height: 1.8;
}

.copyright {
  text-align: center;
  margin-top: 40px;
  padding-top: 20px;
  border-top: 1px solid #34495e;
  color: #95a5a6;
}
</style>
