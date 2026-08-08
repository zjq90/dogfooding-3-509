<template>
  <div class="order-page">
    <h1 class="page-title">确认订单</h1>
    
    <div v-if="cart && cart.items && cart.items.length > 0" class="order-content">
      <!-- Order Items -->
      <div class="order-section">
        <h2 class="section-title">商品信息</h2>
        <div class="order-items">
          <div v-for="item in cart.items" :key="item.productId" class="order-item">
            <img :src="getImageUrl(item.picture)" :alt="item.productName" class="item-image">
            <div class="item-info">
              <h3>{{ item.productName }}</h3>
              <p class="item-price">¥{{ item.price }} x {{ item.quantity }}</p>
            </div>
            <div class="item-total">¥{{ (item.price * item.quantity).toFixed(2) }}</div>
          </div>
        </div>
      </div>
      
      <!-- Shipping Info -->
      <div class="order-section">
        <h2 class="section-title">收货信息</h2>
        <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
          <el-form-item label="收货人" prop="receiverName">
            <el-input v-model="form.receiverName" placeholder="请输入收货人姓名" />
          </el-form-item>
          <el-form-item label="联系电话" prop="phone">
            <el-input v-model="form.phone" placeholder="请输入联系电话" />
          </el-form-item>
          <el-form-item label="收货地址" prop="address">
            <el-input v-model="form.address" placeholder="请输入收货地址" />
          </el-form-item>
          <el-form-item label="邮政编码" prop="postalCode">
            <el-input v-model="form.postalCode" placeholder="请输入邮政编码" />
          </el-form-item>
          <el-form-item label="备注">
            <el-input v-model="form.remark" type="textarea" placeholder="请输入订单备注（选填）" />
          </el-form-item>
        </el-form>
      </div>
      
      <!-- Order Summary -->
      <div class="order-section summary">
        <div class="summary-row">
          <span>商品总额:</span>
          <span>¥{{ cart.totalAmount }}</span>
        </div>
        <div class="summary-row">
          <span>运费:</span>
          <span>¥0</span>
        </div>
        <div class="summary-row total">
          <span>应付总额:</span>
          <span class="total-price">¥{{ cart.totalAmount }}</span>
        </div>
      </div>
      
      <!-- Actions -->
      <div class="order-actions">
        <el-button size="large" @click="$router.push('/cart')">返回购物车</el-button>
        <el-button type="primary" size="large" :loading="submitting" @click="submitOrder">
          提交订单
        </el-button>
      </div>
    </div>
    
    <div v-else class="empty-order">
      <el-icon size="80" color="#dcdfe6"><ShoppingCart /></el-icon>
      <p>购物车是空的，无法提交订单</p>
      <el-button type="primary" size="large" @click="$router.push('/')">去购物</el-button>
    </div>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

export default {
  name: 'Order',
  setup() {
    const router = useRouter()
    const formRef = ref(null)
    const cart = ref({ items: [], totalAmount: 0 })
    const submitting = ref(false)
    
    const form = reactive({
      receiverName: '',
      phone: '',
      address: '',
      postalCode: '',
      remark: ''
    })
    
    const rules = {
      receiverName: [
        { required: true, message: '请输入收货人姓名', trigger: 'blur' }
      ],
      phone: [
        { required: true, message: '请输入联系电话', trigger: 'blur' }
      ],
      address: [
        { required: true, message: '请输入收货地址', trigger: 'blur' }
      ],
      postalCode: [
        { required: true, message: '请输入邮政编码', trigger: 'blur' }
      ]
    }
    
    const getImageUrl = (picture) => {
      if (!picture) return 'https://via.placeholder.com/80x80?text=No+Image'
      return `http://localhost:8080/upload/${picture}`
    }
    
    const fetchCart = async () => {
      try {
        const res = await axios.get('/api/cart', { withCredentials: true })
        if (res.data.code === 200) {
          cart.value = res.data.data
        }
      } catch (e) {
        console.error('获取购物车失败')
      }
    }
    
    const submitOrder = async () => {
      const valid = await formRef.value.validate().catch(() => false)
      if (!valid) return
      
      submitting.value = true
      try {
        const res = await axios.post('/api/order', form, { withCredentials: true })
        if (res.data.code === 200) {
          ElMessage.success(res.data.data)
          router.push('/my-orders')
        } else {
          ElMessage.error(res.data.message)
        }
      } catch (e) {
        ElMessage.error('提交订单失败')
      } finally {
        submitting.value = false
      }
    }
    
    onMounted(() => {
      fetchCart()
    })
    
    return {
      form,
      formRef,
      cart,
      rules,
      submitting,
      getImageUrl,
      submitOrder
    }
  }
}
</script>

<style scoped>
.order-page {
  padding: 20px 0;
}

.page-title {
  font-size: 24px;
  margin-bottom: 24px;
  color: #333;
}

.order-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.order-section {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.section-title {
  font-size: 18px;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #ebeef5;
}

.order-items {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.order-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px;
  background: #f5f5f5;
  border-radius: 8px;
}

.item-image {
  width: 80px;
  height: 80px;
  border-radius: 8px;
  object-fit: cover;
}

.item-info {
  flex: 1;
}

.item-info h3 {
  font-size: 16px;
  margin-bottom: 8px;
}

.item-price {
  color: #666;
  font-size: 14px;
}

.item-total {
  font-size: 16px;
  font-weight: bold;
  color: #f56c6c;
}

.order-section.summary {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.summary-row {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  color: #666;
}

.summary-row.total {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  padding-top: 12px;
  border-top: 1px solid #ebeef5;
}

.total-price {
  color: #f56c6c;
  font-size: 24px;
}

.order-actions {
  display: flex;
  justify-content: flex-end;
  gap: 16px;
}

.empty-order {
  background: #fff;
  border-radius: 12px;
  padding: 80px;
  text-align: center;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.empty-order p {
  font-size: 16px;
  color: #999;
  margin: 24px 0;
}
</style>
