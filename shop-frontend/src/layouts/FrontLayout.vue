<template>
  <div class="front-layout">
    <header class="header">
      <div class="container header-content">
        <div class="logo">
          <router-link to="/">
            <el-icon :size="32" color="#409EFF"><Shop /></el-icon>
            <span>商城系统</span>
          </router-link>
        </div>
        
        <nav class="nav">
          <router-link to="/" class="nav-item">首页</router-link>
          <router-link to="/" class="nav-item">男士休闲</router-link>
          <router-link to="/" class="nav-item">女士休闲</router-link>
        </nav>
        
        <div class="user-area">
          <template v-if="userStore.isLoggedIn">
            <span class="username">{{ userStore.username }}</span>
            <el-button type="text" @click="handleLogout">退出</el-button>
          </template>
          <template v-else>
            <router-link to="/login">
              <el-button type="primary" plain>登录</el-button>
            </router-link>
            <router-link to="/register">
              <el-button type="success" plain>注册</el-button>
            </router-link>
          </template>
          
          <router-link to="/cart" class="cart-btn">
            <el-badge :value="cartStore.count" :hidden="cartStore.count === 0">
              <el-button type="warning" :icon="ShoppingCart">购物车</el-button>
            </el-badge>
          </router-link>
        </div>
      </div>
    </header>
    
    <main class="main">
      <router-view />
    </main>
    
    <footer class="footer">
      <div class="container">
        <p>&copy; 2024 商城系统 版权所有</p>
        <p>客服热线: 96008</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { useUserStore } from '@/stores/user'
import { useCartStore } from '@/stores/cart'
import { userApi } from '@/api/user'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Shop, ShoppingCart } from '@element-plus/icons-vue'

const userStore = useUserStore()
const cartStore = useCartStore()
const router = useRouter()

const handleLogout = async () => {
  try {
    await userApi.logout()
    userStore.logout()
    ElMessage.success('退出成功')
    router.push('/')
  } catch (e) {
    console.error(e)
  }
}
</script>

<style lang="scss" scoped>
.front-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 100;
  
  .header-content {
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 70px;
  }
  
  .logo {
    a {
      display: flex;
      align-items: center;
      gap: 10px;
      color: #fff;
      font-size: 24px;
      font-weight: bold;
    }
  }
  
  .nav {
    display: flex;
    gap: 30px;
    
    .nav-item {
      color: rgba(255, 255, 255, 0.9);
      font-size: 16px;
      padding: 8px 16px;
      border-radius: 4px;
      transition: all 0.3s;
      
      &:hover {
        background: rgba(255, 255, 255, 0.2);
        color: #fff;
      }
    }
  }
  
  .user-area {
    display: flex;
    align-items: center;
    gap: 15px;
    
    .username {
      color: #fff;
      font-size: 14px;
    }
    
    .cart-btn {
      margin-left: 10px;
    }
  }
}

.main {
  flex: 1;
  padding: 20px 0;
}

.footer {
  background: #2c3e50;
  color: #fff;
  padding: 30px 0;
  text-align: center;
  
  p {
    margin: 5px 0;
    opacity: 0.8;
  }
}
</style>
