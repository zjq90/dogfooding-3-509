<template>
  <div class="product-detail-page">
    <Header />
    
    <div class="container" v-if="product">
      <el-breadcrumb separator="/" class="breadcrumb">
        <el-breadcrumb-item :to="{ path: '/home' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/product' }">商品</el-breadcrumb-item>
        <el-breadcrumb-item>{{ product.pname }}</el-breadcrumb-item>
      </el-breadcrumb>
      
      <el-row :gutter="40">
        <el-col :span="10">
          <div class="image-wrapper">
            <el-image
              :src="product.pic"
              fit="cover"
              class="main-image"
              :preview-src-list="[product.pic]"
            />
          </div>
        </el-col>
        
        <el-col :span="14">
          <h1 class="product-name">{{ product.pname }}</h1>
          <p class="product-desc">{{ product.pdesc }}</p>
          
          <div class="price-section">
            <span class="label">售价</span>
            <span class="price">¥{{ product.sprice }}</span>
            <span class="market-price">市场价 ¥{{ product.cprice }}</span>
          </div>
          
          <div class="info-row">
            <span class="label">库存</span>
            <span>{{ product.number }} 件</span>
          </div>
          
          <div class="action-row">
            <div class="quantity-selector">
              <el-button @click="quantity = Math.max(1, quantity - 1)">-</el-button>
              <el-input-number v-model="quantity" :min="1" :max="product.number" />
              <el-button @click="quantity = Math.min(product.number, quantity + 1)">+</el-button>
            </div>
            
            <el-button type="primary" size="large" @click="handleAddCart">
              <el-icon><ShoppingCart /></el-icon>
              加入购物车
            </el-button>
            <el-button type="success" size="large" @click="handleBuyNow">
              立即购买
            </el-button>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import Header from '@/components/Header.vue'
import { useCartStore } from '@/stores/cart'
import { getProductDetail } from '@/api'

const route = useRoute()
const router = useRouter()
const cartStore = useCartStore()
const product = ref(null)
const quantity = ref(1)

onMounted(() => {
  loadProductDetail()
})

const loadProductDetail = async () => {
  const res = await getProductDetail(route.params.id)
  product.value = res.data
}

const handleAddCart = () => {
  cartStore.addToCart(product.value, quantity.value)
  ElMessage.success('已加入购物车')
}

const handleBuyNow = () => {
  handleAddCart()
  router.push('/cart')
}
</script>

<style scoped lang="scss">
.product-detail-page {
  min-height: 100vh;
  
  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 40px 20px;
  }
  
  .breadcrumb {
    margin-bottom: 30px;
  }
  
  .image-wrapper {
    border: 1px solid #ebeef5;
    border-radius: 12px;
    padding: 20px;
    background: white;
    
    .main-image {
      width: 100%;
      height: 400px;
      border-radius: 8px;
    }
  }
  
  .product-name {
    font-size: 28px;
    font-weight: 600;
    color: #303133;
    margin-bottom: 15px;
  }
  
  .product-desc {
    font-size: 16px;
    color: #606266;
    margin-bottom: 30px;
    line-height: 1.6;
  }
  
  .price-section {
    background: linear-gradient(135deg, #ffecec 0%, #fff5e6 100%);
    padding: 20px;
    border-radius: 8px;
    margin-bottom: 20px;
    display: flex;
    align-items: baseline;
    gap: 15px;
    
    .label {
      color: #909399;
    }
    
    .price {
      font-size: 32px;
      font-weight: bold;
      color: #f56c6c;
    }
    
    .market-price {
      color: #909399;
      text-decoration: line-through;
    }
  }
  
  .info-row {
    margin-bottom: 20px;
    display: flex;
    align-items: center;
    gap: 15px;
    
    .label {
      color: #909399;
    }
  }
  
  .action-row {
    display: flex;
    align-items: center;
    gap: 20px;
    margin-top: 40px;
    
    .quantity-selector {
      display: flex;
      align-items: center;
      gap: 10px;
    }
  }
}
</style>
