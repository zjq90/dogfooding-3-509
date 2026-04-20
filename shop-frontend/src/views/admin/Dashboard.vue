<template>
  <div class="admin-layout">
    <el-container>
      <el-aside width="200px" class="sidebar">
        <div class="logo">
          <el-icon><Setting /></el-icon>
          <span>管理后台</span>
        </div>
        
        <el-menu
          :default-active="$route.path"
          router
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409eff"
        >
          <el-menu-item index="/admin/dashboard">
            <el-icon><DataAnalysis /></el-icon>
            <span>数据概览</span>
          </el-menu-item>
          <el-menu-item index="/admin/product">
            <el-icon><Goods /></el-icon>
            <span>商品管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/order">
            <el-icon><Document /></el-icon>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/user">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <el-container>
        <el-header class="admin-header">
          <span>欢迎使用电商商城管理后台</span>
          <el-button type="danger" link @click="handleLogout">退出登录</el-button>
        </el-header>
        
        <el-main class="admin-main">
          <el-row :gutter="20">
            <el-col :span="6">
              <el-card class="stat-card">
                <div class="stat-content">
                  <div class="stat-icon product">
                    <el-icon><Goods /></el-icon>
                  </div>
                  <div class="stat-info">
                    <div class="stat-value">{{ stats.productCount }}</div>
                    <div class="stat-label">商品总数</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="6">
              <el-card class="stat-card">
                <div class="stat-content">
                  <div class="stat-icon order">
                    <el-icon><Document /></el-icon>
                  </div>
                  <div class="stat-info">
                    <div class="stat-value">{{ stats.orderCount }}</div>
                    <div class="stat-label">订单总数</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="6">
              <el-card class="stat-card">
                <div class="stat-content">
                  <div class="stat-icon user">
                    <el-icon><User /></el-icon>
                  </div>
                  <div class="stat-info">
                    <div class="stat-value">{{ stats.userCount }}</div>
                    <div class="stat-label">用户总数</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="6">
              <el-card class="stat-card">
                <div class="stat-content">
                  <div class="stat-icon amount">
                    <el-icon><Money /></el-icon>
                  </div>
                  <div class="stat-info">
                    <div class="stat-value">¥{{ stats.totalAmount }}</div>
                    <div class="stat-label">销售总额</div>
                  </div>
                </div>
              </el-card>
            </el-col>
          </el-row>
          
          <div class="page-links">
            <el-button type="primary" @click="$router.push('/home')">
              <el-icon><House /></el-icon>
              返回商城首页
            </el-button>
          </div>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getProductList, getOrderPage, getUserList } from '@/api'

const router = useRouter()

const stats = ref({
  productCount: 0,
  orderCount: 0,
  userCount: 0,
  totalAmount: 0
})

onMounted(() => {
  loadStats()
})

const loadStats = async () => {
  const [productRes, orderRes, userRes] = await Promise.all([
    getProductList(),
    getOrderPage({ pageNum: 1, pageSize: 1000 }),
    getUserList()
  ])
  
  stats.value.productCount = productRes.data.length
  stats.value.orderCount = orderRes.data.total
  stats.value.userCount = userRes.data.length
  stats.value.totalAmount = orderRes.data.list
    .reduce((sum, order) => sum + (order.total || 0), 0)
    .toFixed(2)
}

const handleLogout = () => {
  localStorage.removeItem('admin')
  ElMessage.success('退出成功')
  router.push('/login')
}
</script>

<style scoped lang="scss">
.admin-layout {
  min-height: 100vh;
  
  .sidebar {
    background: #304156;
    
    .logo {
      height: 60px;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 10px;
      color: white;
      font-size: 18px;
      font-weight: bold;
      border-bottom: 1px solid rgba(255, 255, 255, 0.1);
    }
  }
  
  .admin-header {
    background: white;
    display: flex;
    justify-content: space-between;
    align-items: center;
    border-bottom: 1px solid #ebeef5;
    font-size: 16px;
  }
  
  .admin-main {
    background: #f5f7fa;
    
    .stat-card {
      .stat-content {
        display: flex;
        align-items: center;
        gap: 20px;
      }
      
      .stat-icon {
        width: 60px;
        height: 60px;
        border-radius: 10px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 28px;
        color: white;
        
        &.product {
          background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        
        &.order {
          background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
        }
        
        &.user {
          background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
        }
        
        &.amount {
          background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
        }
      }
      
      .stat-info {
        .stat-value {
          font-size: 28px;
          font-weight: bold;
          color: #303133;
        }
        
        .stat-label {
          color: #909399;
          font-size: 14px;
        }
      }
    }
    
    .page-links {
      margin-top: 40px;
      text-align: center;
    }
  }
}
</style>
