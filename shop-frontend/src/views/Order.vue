<template>
  <div class="order-page">
    <Header />
    
    <div class="container">
      <h1 class="page-title">我的订单</h1>
      
      <el-card v-for="order in orderList" :key="order.fid" class="order-card">
        <div class="order-header">
          <span class="order-no">订单号：{{ order.fid }}</span>
          <span class="order-date">{{ order.date }}</span>
          <el-tag :type="order.status === 1 ? 'success' : 'warning'">
            {{ order.status === 1 ? '已完成' : '待处理' }}
          </el-tag>
        </div>
        
        <el-table :data="order.orderItems" border>
          <el-table-column prop="name" label="商品名称" />
          <el-table-column prop="price" label="单价" width="120">
            <template #default="scope">
              <span class="price">¥{{ scope.row.price }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="number" label="数量" width="100" />
          <el-table-column label="小计" width="120">
            <template #default="scope">
              <span class="price">¥{{ (scope.row.price * scope.row.number).toFixed(2) }}</span>
            </template>
          </el-table-column>
        </el-table>
        
        <div class="order-footer">
          <span>收货人：{{ order.name }} {{ order.phone }}</span>
          <span>收货地址：{{ order.address }}</span>
          <span class="total">订单总额：<span class="price">¥{{ order.total }}</span></span>
        </div>
      </el-card>
      
      <el-empty v-if="orderList.length === 0" description="暂无订单" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import Header from '@/components/Header.vue'
import { getOrderByUserId } from '@/api'

const orderList = ref([])
const user = reactive(JSON.parse(localStorage.getItem('user') || '{}'))

onMounted(() => {
  loadOrders()
})

const loadOrders = async () => {
  if (user.uid) {
    const res = await getOrderByUserId(user.uid)
    orderList.value = res.data
  }
}
</script>

<style scoped lang="scss">
.order-page {
  min-height: 100vh;
  
  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 40px 20px;
  }
  
  .page-title {
    font-size: 28px;
    margin-bottom: 20px;
    color: #303133;
  }
  
  .order-card {
    margin-bottom: 20px;
    
    .order-header {
      display: flex;
      align-items: center;
      gap: 20px;
      margin-bottom: 15px;
      padding-bottom: 15px;
      border-bottom: 1px solid #ebeef5;
      
      .order-no {
        font-weight: 600;
      }
      
      .order-date {
        color: #909399;
      }
    }
    
    .order-footer {
      display: flex;
      align-items: center;
      gap: 30px;
      margin-top: 15px;
      padding-top: 15px;
      border-top: 1px solid #ebeef5;
      color: #606266;
      
      .total {
        margin-left: auto;
        font-size: 16px;
      }
      
      .price {
        font-size: 20px;
        font-weight: bold;
        color: #f56c6c;
      }
    }
  }
  
  .price {
    color: #f56c6c;
    font-weight: 600;
  }
}
</style>
