<template>
  <el-header class="header">
    <div class="header-content">
      <div class="logo" @click="$router.push('/home')">
        <el-icon><ShoppingCart /></el-icon>
        <span>电商商城</span>
      </div>
      
      <el-menu
        class="nav-menu"
        mode="horizontal"
        :default-active="$route.path"
        router
      >
        <el-menu-item index="/home">首页</el-menu-item>
        <el-menu-item index="/product">商品</el-menu-item>
      </el-menu>
      
      <div class="search-bar">
        <el-input
          v-model="keyword"
          placeholder="搜索商品"
          style="width: 300px"
          @keyup.enter="handleSearch"
        >
          <template #append>
            <el-button @click="handleSearch">
              <el-icon><Search /></el-icon>
            </el-button>
          </template>
        </el-input>
      </div>
      
      <div class="user-actions">
        <el-button text @click="$router.push('/cart')">
          <el-icon><ShoppingCart /></el-icon>
          <el-badge :value="cartStore.totalCount" class="cart-badge" />
        </el-button>
        
        <template v-if="user">
          <el-dropdown @command="handleUserCommand">
            <span class="user-name">{{ user.username }}</span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="order">我的订单</el-dropdown-item>
                <el-dropdown-item command="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        
        <template v-else>
          <el-button text @click="$router.push('/login')">登录</el-button>
          <el-button text @click="$router.push('/register')">注册</el-button>
        </template>
        
        <template v-if="admin">
          <el-button type="primary" link @click="$router.push('/admin/dashboard')">
            管理后台
          </el-button>
        </template>
      </div>
    </div>
  </el-header>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useCartStore } from '@/stores/cart'

const router = useRouter()
const cartStore = useCartStore()
const keyword = ref('')

const user = computed(() => {
  const userStr = localStorage.getItem('user')
  return userStr ? JSON.parse(userStr) : null
})

const admin = computed(() => {
  return localStorage.getItem('admin')
})

const handleSearch = () => {
  if (keyword.value.trim()) {
    router.push(`/product?keyword=${keyword.value}`)
  }
}

const handleUserCommand = (command) => {
  if (command === 'order') {
    router.push('/order')
  } else if (command === 'logout') {
    localStorage.removeItem('user')
    ElMessage.success('退出成功')
    router.push('/home')
  }
}
</script>

<style scoped lang="scss">
.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 0;
  height: 70px;
  
  .header-content {
    max-width: 1200px;
    margin: 0 auto;
    height: 100%;
    display: flex;
    align-items: center;
    gap: 30px;
    padding: 0 20px;
  }
  
  .logo {
    display: flex;
    align-items: center;
    gap: 8px;
    color: white;
    font-size: 24px;
    font-weight: bold;
    cursor: pointer;
    
    .el-icon {
      font-size: 28px;
    }
  }
  
  .nav-menu {
    flex: 1;
    background: transparent;
    border-bottom: none;
    
    :deep(.el-menu-item) {
      color: white;
      border-bottom: none;
      
      &:hover, &.is-active {
        background: rgba(255, 255, 255, 0.2);
        color: white;
      }
    }
  }
  
  .user-actions {
    display: flex;
    align-items: center;
    gap: 10px;
    
    :deep(.el-button) {
      color: white;
      font-size: 14px;
    }
    
    .user-name {
      color: white;
      cursor: pointer;
    }
    
    .cart-badge {
      margin-left: -10px;
    }
  }
}
</style>
