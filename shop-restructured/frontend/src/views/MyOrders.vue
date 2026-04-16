<template>
  <div class="my-orders-page">
    <h1 class="page-title">我的订单</h1>
    
    <div v-if="orders.length > 0" class="orders-list">
      <div v-for="order in orders" :key="order.orderId" class="order-card">
        <div class="order-header">
          <div class="order-info">
            <span class="order-id">订单号: {{ order.orderId }}</span>
            <span class="order-time">{{ formatDate(order.createTime) }}</span>
          </div>
          <el-tag :type="getStatusType(order.status)">{{ getStatusText(order.status) }}</el-tag>
        </div>
        
        <div class="order-items">
          <div v-for="item in order.orderItems" :key="item.itemId" class="order-item">
            <img :src="getImageUrl(item.product?.picture)" :alt="item.productName" class="item-image">
            <div class="item-info">
              <h4>{{ item.productName }}</h4>
              <p class="item-price">¥{{ item.price }} x {{ item.quantity }}</p>
            </div>
            <div class="item-total">¥{{ (item.price * item.quantity).toFixed(2) }}</div>
          </div>
        </div>
        
        <div class="order-footer">
          <div class="shipping-info">
            <p><strong>收货人:</strong> {{ order.receiverName }} {{ order.phone }}</p>
            <p><strong>收货地址:</strong> {{ order.address }}</p>
            <p v-if="order.remark"><strong>备注:</strong> {{ order.remark }}</p>
          </div>
          <div class="order-total">
            <span>订单总额:</span>
            <span class="total-price">¥{{ order.totalAmount }}</span>
          </div>
        </div>
      </div>
    </div>
    
    <div v-else class="empty-orders">
      <el-icon size="80" color="#dcdfe6"><Document /></el-icon>
      <p>暂无订单</p>
      <el-button type="primary" size="large" @click="$router.push('/')">去购物</el-button>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import axios from 'axios'

export default {
  name: 'MyOrders',
  setup() {
    const orders = ref([])
    
    const getImageUrl = (picture) => {
      if (!picture) return 'https://via.placeholder.com/60x60?text=No+Image'
      return `http://localhost:8080/upload/${picture}`
    }
    
    const formatDate = (dateStr) => {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return date.toLocaleString('zh-CN')
    }
    
    const getStatusType = (status) => {
      const types = ['info', 'warning', 'success', 'success']
      return types[status] || 'info'
    }
    
    const getStatusText = (status) => {
      const texts = ['待处理', '已处理', '已发货', '已完成']
      return texts[status] || '未知'
    }
    
    const fetchOrders = async () => {
      try {
        const res = await axios.get('/api/order/my', { withCredentials: true })
        if (res.data.code === 200) {
          orders.value = res.data.data
        }
      } catch (e) {
        ElMessage.error('获取订单失败')
      }
    }
    
    onMounted(() => {
      fetchOrders()
    })
    
    return {
      orders,
      getImageUrl,
      formatDate,
      getStatusType,
      getStatusText
    }
  }
}
</script>

<style scoped>
.my-orders-page {
  padding: 20px 0;
}

.page-title {
  font-size: 24px;
  margin-bottom: 24px;
  color: #333;
}

.orders-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.order-card {
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  overflow: hidden;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  background: #f5f5f5;
}

.order-info {
  display: flex;
  gap: 20px;
  color: #666;
  font-size: 14px;
}

.order-id {
  font-weight: 500;
}

.order-items {
  padding: 16px 20px;
}

.order-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 12px 0;
  border-bottom: 1px solid #ebeef5;
}

.order-item:last-child {
  border-bottom: none;
}

.item-image {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  object-fit: cover;
}

.item-info {
  flex: 1;
}

.item-info h4 {
  font-size: 14px;
  margin-bottom: 4px;
}

.item-price {
  color: #999;
  font-size: 13px;
}

.item-total {
  font-weight: bold;
  color: #f56c6c;
}

.order-footer {
  padding: 16px 20px;
  background: #fafafa;
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.shipping-info {
  font-size: 13px;
  color: #666;
  line-height: 1.8;
}

.order-total {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 14px;
}

.total-price {
  font-size: 20px;
  font-weight: bold;
  color: #f56c6c;
}

.empty-orders {
  background: #fff;
  border-radius: 12px;
  padding: 80px;
  text-align: center;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.empty-orders p {
  font-size: 16px;
  color: #999;
  margin: 24px 0;
}
</style>
