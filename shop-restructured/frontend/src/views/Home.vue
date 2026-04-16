<template>
  <div class="home">
    <!-- Banner -->
    <div class="banner">
      <el-carousel height="400px">
        <el-carousel-item v-for="(banner, index) in banners" :key="index">
          <div class="banner-item" :style="{ background: banner.bg }">
            <div class="banner-content">
              <h2>{{ banner.title }}</h2>
              <p>{{ banner.subtitle }}</p>
              <el-button type="primary" size="large" @click="$router.push('/product/1')">立即选购</el-button>
            </div>
          </div>
        </el-carousel-item>
      </el-carousel>
    </div>
    
    <!-- Hot Products -->
    <section class="section">
      <div class="section-header">
        <h2 class="section-title">
          <el-icon><Fire /></el-icon>
          热门商品
        </h2>
        <router-link to="/" class="view-more">查看更多 <el-icon><ArrowRight /></el-icon></router-link>
      </div>
      <div class="product-grid">
        <div v-for="product in hotProducts" :key="product.productId" class="product-card" @click="goToDetail(product.productId)">
          <div class="product-image">
            <img :src="getImageUrl(product.picture)" :alt="product.productName">
            <div v-if="product.isHot" class="hot-tag">HOT</div>
          </div>
          <div class="product-info">
            <h3 class="product-name">{{ product.productName }}</h3>
            <p class="product-desc">{{ product.description }}</p>
            <div class="product-price">
              <span class="price">¥{{ product.salePrice }}</span>
              <span class="original-price">¥{{ product.costPrice }}</span>
            </div>
            <el-button type="primary" class="add-cart-btn" @click.stop="addToCart(product)">
              <el-icon><ShoppingCart /></el-icon> 加入购物车
            </el-button>
          </div>
        </div>
      </div>
    </section>
    
    <!-- New Products -->
    <section class="section">
      <div class="section-header">
        <h2 class="section-title">
          <el-icon><Clock /></el-icon>
          新品上市
        </h2>
        <router-link to="/" class="view-more">查看更多 <el-icon><ArrowRight /></el-icon></router-link>
      </div>
      <div class="product-grid">
        <div v-for="product in newProducts" :key="product.productId" class="product-card" @click="goToDetail(product.productId)">
          <div class="product-image">
            <img :src="getImageUrl(product.picture)" :alt="product.productName">
            <div class="new-tag">NEW</div>
          </div>
          <div class="product-info">
            <h3 class="product-name">{{ product.productName }}</h3>
            <p class="product-desc">{{ product.description }}</p>
            <div class="product-price">
              <span class="price">¥{{ product.salePrice }}</span>
            </div>
            <el-button type="primary" class="add-cart-btn" @click.stop="addToCart(product)">
              <el-icon><ShoppingCart /></el-icon> 加入购物车
            </el-button>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

export default {
  name: 'Home',
  setup() {
    const router = useRouter()
    const hotProducts = ref([])
    const newProducts = ref([])
    
    const banners = [
      { title: '新品上市', subtitle: '精选好物，品质生活', bg: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' },
      { title: '限时特惠', subtitle: '爆款商品低至5折', bg: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' },
      { title: '品质保证', subtitle: '正品保障，售后无忧', bg: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)' }
    ]
    
    const getImageUrl = (picture) => {
      if (!picture) return 'https://via.placeholder.com/300x300?text=No+Image'
      return `http://localhost:8080/upload/${picture}`
    }
    
    const goToDetail = (id) => {
      router.push(`/product/${id}`)
    }
    
    const addToCart = async (product) => {
      try {
        const res = await axios.post(`/api/cart/add?productId=${product.productId}&quantity=1`, null, {
          withCredentials: true
        })
        if (res.data.code === 200) {
          ElMessage.success('已加入购物车')
        }
      } catch (e) {
        ElMessage.error('加入购物车失败')
      }
    }
    
    const fetchProducts = async () => {
      try {
        const [hotRes, newRes] = await Promise.all([
          axios.get('/api/product/hot?limit=4'),
          axios.get('/api/product/new?limit=4')
        ])
        hotProducts.value = hotRes.data.data
        newProducts.value = newRes.data.data
      } catch (e) {
        console.error('获取商品失败', e)
      }
    }
    
    onMounted(() => {
      fetchProducts()
    })
    
    return {
      banners,
      hotProducts,
      newProducts,
      getImageUrl,
      goToDetail,
      addToCart
    }
  }
}
</script>

<style scoped>
.home {
  padding-bottom: 40px;
}

.banner {
  margin-bottom: 40px;
  border-radius: 12px;
  overflow: hidden;
}

.banner-item {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  text-align: center;
}

.banner-content h2 {
  font-size: 48px;
  margin-bottom: 16px;
  text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
}

.banner-content p {
  font-size: 20px;
  margin-bottom: 24px;
  opacity: 0.9;
}

.section {
  margin-bottom: 40px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.section-title {
  font-size: 24px;
  display: flex;
  align-items: center;
  gap: 8px;
  color: #333;
}

.section-title .el-icon {
  color: #409EFF;
}

.view-more {
  color: #409EFF;
  text-decoration: none;
  display: flex;
  align-items: center;
  gap: 4px;
  transition: opacity 0.3s;
}

.view-more:hover {
  opacity: 0.8;
}

.product-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.product-card {
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
}

.product-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.product-image {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.product-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.product-card:hover .product-image img {
  transform: scale(1.05);
}

.hot-tag,
.new-tag {
  position: absolute;
  top: 12px;
  left: 12px;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: bold;
  color: #fff;
}

.hot-tag {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.new-tag {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.product-info {
  padding: 16px;
}

.product-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.product-desc {
  font-size: 13px;
  color: #999;
  margin-bottom: 12px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.product-price {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}

.price {
  font-size: 20px;
  font-weight: bold;
  color: #f56c6c;
}

.original-price {
  font-size: 14px;
  color: #999;
  text-decoration: line-through;
}

.add-cart-btn {
  width: 100%;
}

@media (max-width: 1024px) {
  .product-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 768px) {
  .product-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
