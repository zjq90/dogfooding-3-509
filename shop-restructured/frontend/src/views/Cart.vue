<template>
  <div class="cart-page">
    <h1 class="page-title">购物车</h1>
    
    <div v-if="cart && cart.items && cart.items.length > 0" class="cart-content">
      <div class="cart-items">
        <div v-for="item in cart.items" :key="item.productId" class="cart-item">
          <div class="item-image">
            <img :src="getImageUrl(item.picture)" :alt="item.productName">
          </div>
          <div class="item-info">
            <h3 class="item-name">{{ item.productName }}</h3>
            <p class="item-price">¥{{ item.price }}</p>
          </div>
          <div class="item-quantity">
            <el-input-number 
              v-model="item.quantity" 
              :min="1" 
              size="small"
              @change="updateQuantity(item)"
            />
          </div>
          <div class="item-total">
            <span class="total-price">¥{{ (item.price * item.quantity).toFixed(2) }}</span>
          </div>
          <div class="item-action">
            <el-button type="danger" link @click="removeItem(item.productId)">
              <el-icon><Delete /></el-icon> 删除
            </el-button>
          </div>
        </div>
      </div>
      
      <div class="cart-footer">
        <div class="cart-summary">
          <div class="summary-row">
            <span class="summary-label">商品总数:</span>
            <span class="summary-value">{{ totalCount }} 件</span>
          </div>
          <div class="summary-row total">
            <span class="summary-label">合计:</span>
            <span class="summary-value price">¥{{ cart.totalAmount }}</span>
          </div>
        </div>
        <div class="cart-actions">
          <el-button size="large" @click="$router.push('/')">继续购物</el-button>
          <el-button type="danger" size="large" @click="clearCart">清空购物车</el-button>
          <el-button type="primary" size="large" @click="checkout">去结算</el-button>
        </div>
      </div>
    </div>
    
    <div v-else class="empty-cart">
      <el-icon size="80" color="#dcdfe6"><ShoppingCart /></el-icon>
      <p>购物车是空的</p>
      <el-button type="primary" size="large" @click="$router.push('/')">去购物</el-button>
    </div>
  </div>
</template>

<script>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

export default {
  name: 'Cart',
  setup() {
    const router = useRouter()
    const cart = ref({ items: [], totalAmount: 0 })
    
    const totalCount = computed(() => {
      return cart.value.items.reduce((sum, item) => sum + item.quantity, 0)
    })
    
    const getImageUrl = (picture) => {
      if (!picture) return 'https://via.placeholder.com/100x100?text=No+Image'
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
    
    const updateQuantity = async (item) => {
      try {
        const res = await axios.post(`/api/cart/update?productId=${item.productId}&quantity=${item.quantity}`, null, {
          withCredentials: true
        })
        if (res.data.code === 200) {
          cart.value = res.data.data
        }
      } catch (e) {
        ElMessage.error('更新数量失败')
      }
    }
    
    const removeItem = async (productId) => {
      try {
        const res = await axios.post(`/api/cart/remove?productId=${productId}`, null, {
          withCredentials: true
        })
        if (res.data.code === 200) {
          cart.value = res.data.data
          ElMessage.success('已删除')
        }
      } catch (e) {
        ElMessage.error('删除失败')
      }
    }
    
    const clearCart = async () => {
      try {
        await ElMessageBox.confirm('确定要清空购物车吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        const res = await axios.post('/api/cart/clear', null, { withCredentials: true })
        if (res.data.code === 200) {
          cart.value = { items: [], totalAmount: 0 }
          ElMessage.success('购物车已清空')
        }
      } catch (e) {
        if (e !== 'cancel') {
          ElMessage.error('清空失败')
        }
      }
    }
    
    const checkout = () => {
      router.push('/order')
    }
    
    onMounted(() => {
      fetchCart()
    })
    
    return {
      cart,
      totalCount,
      getImageUrl,
      updateQuantity,
      removeItem,
      clearCart,
      checkout
    }
  }
}
</script>

<style scoped>
.cart-page {
  padding: 20px 0;
}

.page-title {
  font-size: 24px;
  margin-bottom: 24px;
  color: #333;
}

.cart-content {
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  overflow: hidden;
}

.cart-items {
  padding: 20px;
}

.cart-item {
  display: grid;
  grid-template-columns: 100px 1fr 150px 120px 100px;
  align-items: center;
  gap: 20px;
  padding: 20px;
  border-bottom: 1px solid #ebeef5;
}

.cart-item:last-child {
  border-bottom: none;
}

.item-image {
  width: 100px;
  height: 100px;
  border-radius: 8px;
  overflow: hidden;
}

.item-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.item-name {
  font-size: 16px;
  color: #333;
  margin-bottom: 8px;
}

.item-price {
  font-size: 14px;
  color: #f56c6c;
}

.total-price {
  font-size: 16px;
  font-weight: bold;
  color: #f56c6c;
}

.cart-footer {
  background: #f5f5f5;
  padding: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.cart-summary {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.summary-row {
  display: flex;
  align-items: center;
  gap: 16px;
}

.summary-row.total {
  font-size: 18px;
}

.summary-label {
  color: #666;
}

.summary-value {
  color: #333;
}

.summary-value.price {
  font-size: 24px;
  font-weight: bold;
  color: #f56c6c;
}

.cart-actions {
  display: flex;
  gap: 12px;
}

.empty-cart {
  background: #fff;
  border-radius: 12px;
  padding: 80px;
  text-align: center;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.empty-cart p {
  font-size: 16px;
  color: #999;
  margin: 24px 0;
}

@media (max-width: 768px) {
  .cart-item {
    grid-template-columns: 80px 1fr;
    gap: 12px;
  }
  
  .item-quantity,
  .item-total,
  .item-action {
    grid-column: 2;
  }
  
  .cart-footer {
    flex-direction: column;
    gap: 20px;
  }
}
</style>
