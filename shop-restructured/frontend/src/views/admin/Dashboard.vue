<template>
  <div class="dashboard">
    <h1 class="page-title">数据概览</h1>
    
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background: #409EFF;">
          <el-icon size="32" color="#fff"><Goods /></el-icon>
        </div>
        <div class="stat-info">
          <p class="stat-label">商品总数</p>
          <p class="stat-value">{{ stats.productCount }}</p>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon" style="background: #67C23A;">
          <el-icon size="32" color="#fff"><List /></el-icon>
        </div>
        <div class="stat-info">
          <p class="stat-label">订单总数</p>
          <p class="stat-value">{{ stats.orderCount }}</p>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon" style="background: #E6A23C;">
          <el-icon size="32" color="#fff"><User /></el-icon>
        </div>
        <div class="stat-info">
          <p class="stat-label">用户总数</p>
          <p class="stat-value">{{ stats.userCount }}</p>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon" style="background: #F56C6C;">
          <el-icon size="32" color="#fff"><Money /></el-icon>
        </div>
        <div class="stat-info">
          <p class="stat-label">总销售额</p>
          <p class="stat-value">¥{{ stats.totalSales }}</p>
        </div>
      </div>
    </div>
    
    <div class="dashboard-sections">
      <div class="section-card">
        <h3>最近订单</h3>
        <el-table :data="recentOrders" style="width: 100%">
          <el-table-column prop="orderId" label="订单号" width="100" />
          <el-table-column prop="receiverName" label="收货人" />
          <el-table-column prop="totalAmount" label="金额">
            <template #default="{ row }">
              <span style="color: #f56c6c;">¥{{ row.totalAmount }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态">
            <template #default="{ row }">
              <el-tag :type="getStatusType(row.status)">{{ getStatusText(row.status) }}</el-tag>
            </template>
          </el-table-column>
        </el-table>
      </div>
      
      <div class="section-card">
        <h3>热销商品</h3>
        <el-table :data="hotProducts" style="width: 100%">
          <el-table-column prop="productName" label="商品名称" />
          <el-table-column prop="salePrice" label="售价">
            <template #default="{ row }">
              <span style="color: #f56c6c;">¥{{ row.salePrice }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="stockQuantity" label="库存" />
        </el-table>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import axios from 'axios'

export default {
  name: 'AdminDashboard',
  setup() {
    const stats = ref({
      productCount: 0,
      orderCount: 0,
      userCount: 0,
      totalSales: 0
    })
    const recentOrders = ref([])
    const hotProducts = ref([])
    
    const getStatusType = (status) => {
      const types = ['info', 'warning', 'success', 'success']
      return types[status] || 'info'
    }
    
    const getStatusText = (status) => {
      const texts = ['待处理', '已处理', '已发货', '已完成']
      return texts[status] || '未知'
    }
    
    const fetchData = async () => {
      try {
        const [productsRes, ordersRes] = await Promise.all([
          axios.get('/api/product/list'),
          axios.get('/api/order/list')
        ])
        
        const products = productsRes.data.data || []
        const orders = ordersRes.data.data || []
        
        stats.value.productCount = products.length
        stats.value.orderCount = orders.length
        stats.value.totalSales = orders.reduce((sum, order) => sum + (order.totalAmount || 0), 0).toFixed(2)
        
        recentOrders.value = orders.slice(0, 5)
        hotProducts.value = products.filter(p => p.isHot).slice(0, 5)
      } catch (e) {
        console.error('获取数据失败', e)
      }
    }
    
    onMounted(() => {
      fetchData()
    })
    
    return {
      stats,
      recentOrders,
      hotProducts,
      getStatusType,
      getStatusText
    }
  }
}
</script>

<style scoped>
.page-title {
  font-size: 24px;
  margin-bottom: 24px;
  color: #333;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 24px;
}

.stat-card {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 16px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.stat-icon {
  width: 64px;
  height: 64px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-label {
  font-size: 14px;
  color: #999;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
}

.dashboard-sections {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.section-card {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.section-card h3 {
  font-size: 18px;
  margin-bottom: 16px;
  color: #333;
}

@media (max-width: 1024px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .dashboard-sections {
    grid-template-columns: 1fr;
  }
}
</style>
