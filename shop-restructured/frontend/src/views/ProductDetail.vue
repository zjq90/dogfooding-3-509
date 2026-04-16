<template>
  <div class="product-detail">
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>商品详情</el-breadcrumb-item>
    </el-breadcrumb>
    
    <div v-if="product" class="product-content">
      <div class="product-gallery">
        <div class="main-image">
          <img :src="getImageUrl(product.picture)" :alt="product.productName">
        </div>
      </div>
      
      <div class="product-info">
        <h1 class="product-title">{{ product.productName }}</h1>
        <p class="product-desc">{{ product.description }}</p>
        
        <div class="product-price-box">
          <div class="price-row">
            <span class="price-label">售价</span>
            <span class="price-value">¥{{ product.salePrice }}</span>
          </div>
          <div class="price-row original">
            <span class="price-label">原价</span>
            <span class="original-value">¥{{ product.costPrice }}</span>
          </div>
        </div>
        
        <div class="product-meta">
          <div class="meta-item">
            <span class="meta-label">库存</span>
            <span class="meta-value">{{ product.stockQuantity }} 件</span>
          </div>
          <div class="meta-item">
            <span class="meta-label">销量</span>
            <span class="meta-value">热销中</span>
          </div>
        </div>
        
        <div class="quantity-selector">
          <span class="selector-label">数量</span>
          <el-input-number v-model="quantity" :min="1" :max="product.stockQuantity" size="large" />
        </div>
        
        <div class="action-buttons">
          <el-button type="primary" size="large" class="add-cart-btn" @click="addToCart">
            <el-icon><ShoppingCart /></el-icon> 加入购物车
          </el-button>
          <el-button type="danger" size="large" class="buy-btn" @click="buyNow">
            立即购买
          </el-button>
        </div>
      </div>
    </div>
    
    <div v-else class="loading">
      <el-skeleton :rows="10" animated />
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

export default {
  name: 'ProductDetail',
  setup() {
    const route = useRoute()
    const router = useRouter()
    const product = ref(null)
    const quantity = ref(1)
    
    const getImageUrl = (picture) => {
      if (!picture) return 'https://via.placeholder.com/500x500?text=No+Image'
      return `http://localhost:8080/upload/${picture}`
    }
    
    const fetchProduct = async () => {
      try {
        const res = await axios.get(`/api/product/${route.params.id}`)
        product.value = res.data.data
      } catch (e) {
        ElMessage.error('获取商品信息失败')
      }
    }
    
    const addToCart = async () => {
      try {
        const res = await axios.post(`/api/cart/add?productId=${product.value.productId}&quantity=${quantity.value}`, null, {
          withCredentials: true
        })
        if (res.data.code === 200) {
          ElMessage.success('已加入购物车')
        }
      } catch (e) {
        ElMessage.error('加入购物车失败')
      }
    }
    
    const buyNow = async () => {
      await addToCart()
      router.push('/cart')
    }
    
    onMounted(() => {
      fetchProduct()
    })
    
    return {
      product,
      quantity,
      getImageUrl,
      addToCart,
      buyNow
    }
  }
}
</script>

<style scoped>
.product-detail {
  padding: 20px 0;
}

.breadcrumb {
  margin-bottom: 24px;
}

.product-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 40px;
  background: #fff;
  border-radius: 12px;
  padding: 40px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.product-gallery {
  display: flex;
  justify-content: center;
  align-items: flex-start;
}

.main-image {
  width: 100%;
  max-width: 500px;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 16px rgba(0,0,0,0.1);
}

.main-image img {
  width: 100%;
  height: auto;
  display: block;
}

.product-info {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.product-title {
  font-size: 28px;
  font-weight: 600;
  color: #333;
  line-height: 1.4;
}

.product-desc {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.product-price-box {
  background: #f5f5f5;
  border-radius: 8px;
  padding: 20px;
}

.price-row {
  display: flex;
  align-items: baseline;
  gap: 16px;
}

.price-row.original {
  margin-top: 8px;
}

.price-label {
  font-size: 14px;
  color: #999;
  width: 40px;
}

.price-value {
  font-size: 32px;
  font-weight: bold;
  color: #f56c6c;
}

.original-value {
  font-size: 16px;
  color: #999;
  text-decoration: line-through;
}

.product-meta {
  display: flex;
  gap: 40px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.meta-label {
  font-size: 14px;
  color: #999;
}

.meta-value {
  font-size: 14px;
  color: #333;
}

.quantity-selector {
  display: flex;
  align-items: center;
  gap: 16px;
}

.selector-label {
  font-size: 14px;
  color: #666;
}

.action-buttons {
  display: flex;
  gap: 16px;
  margin-top: 16px;
}

.add-cart-btn,
.buy-btn {
  flex: 1;
  height: 48px;
  font-size: 16px;
}

.loading {
  background: #fff;
  border-radius: 12px;
  padding: 40px;
}

@media (max-width: 768px) {
  .product-content {
    grid-template-columns: 1fr;
  }
}
</style>
