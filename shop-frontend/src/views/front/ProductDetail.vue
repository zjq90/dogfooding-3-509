<template>
  <div class="product-detail">
    <div class="container">
      <div class="detail-card" v-if="product">
        <div class="product-image">
          <img :src="getImageUrl(product.pic)" :alt="product.pname">
        </div>
        
        <div class="product-info">
          <h1 class="product-name">{{ product.pname }}</h1>
          <p class="product-desc">{{ product.pdesc }}</p>
          
          <div class="price-box">
            <span class="label">价格</span>
            <span class="price">¥{{ product.sprice }}</span>
            <span class="original-price">¥{{ product.cprice }}</span>
          </div>
          
          <div class="stock-box">
            <span class="label">库存</span>
            <span>{{ product.number }} 件</span>
          </div>
          
          <div class="status-box">
            <span class="label">状态</span>
            <el-tag v-if="product.isHot" type="danger">热卖</el-tag>
            <el-tag v-else type="info">在售</el-tag>
          </div>
          
          <div class="number-box">
            <span class="label">数量</span>
            <el-input-number 
              v-model="number" 
              :min="1" 
              :max="product.number"
              size="large"
            />
          </div>
          
          <div class="action-box">
            <el-button type="primary" size="large" :icon="ShoppingCart" @click="addToCart">
              加入购物车
            </el-button>
            <el-button type="danger" size="large" :icon="ShoppingBag" @click="buyNow">
              立即购买
            </el-button>
          </div>
        </div>
      </div>
      
      <el-empty v-else description="商品不存在" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { productApi } from '@/api/product'
import { useCartStore } from '@/stores/cart'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'
import { ShoppingCart, ShoppingBag } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const cartStore = useCartStore()
const userStore = useUserStore()

const product = ref(null)
const number = ref(1)

const getImageUrl = (pic) => {
  if (!pic) return 'https://via.placeholder.com/400x400?text=No+Image'
  return `/api/upload/${pic}`
}

const loadProduct = async () => {
  try {
    const res = await productApi.getById(route.params.id)
    product.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const addToCart = () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  cartStore.addItem(product.value, number.value)
  ElMessage.success('已添加到购物车')
}

const buyNow = () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  cartStore.addItem(product.value, number.value)
  router.push('/cart')
}

onMounted(() => {
  loadProduct()
})
</script>

<style lang="scss" scoped>
.product-detail {
  .detail-card {
    display: flex;
    gap: 40px;
    background: #fff;
    padding: 30px;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
    
    @media (max-width: 768px) {
      flex-direction: column;
    }
    
    .product-image {
      flex: 0 0 400px;
      
      img {
        width: 100%;
        border-radius: 8px;
      }
    }
    
    .product-info {
      flex: 1;
      
      .product-name {
        font-size: 24px;
        color: #333;
        margin-bottom: 15px;
      }
      
      .product-desc {
        color: #666;
        margin-bottom: 20px;
        line-height: 1.6;
      }
      
      .price-box, .stock-box, .status-box, .number-box {
        display: flex;
        align-items: center;
        margin-bottom: 20px;
        
        .label {
          width: 60px;
          color: #999;
        }
      }
      
      .price-box {
        background: #fff5f5;
        padding: 15px;
        border-radius: 4px;
        
        .price {
          font-size: 28px;
          color: #e4393c;
          font-weight: bold;
        }
        
        .original-price {
          font-size: 16px;
          color: #999;
          text-decoration: line-through;
          margin-left: 15px;
        }
      }
      
      .action-box {
        margin-top: 30px;
        display: flex;
        gap: 15px;
      }
    }
  }
}
</style>
