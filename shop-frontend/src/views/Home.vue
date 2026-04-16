<template>
  <div class="home">
    <Header />
    
    <div class="banner">
      <div class="banner-content">
        <h1>欢迎来到电商商城</h1>
        <p>精选优质商品，畅享购物体验</p>
        <el-button type="primary" size="large" @click="$router.push('/product')">
          立即选购
        </el-button>
      </div>
    </div>
    
    <div class="container">
      <div class="section">
        <h2 class="section-title">
          <el-icon><Fire /></el-icon>
          热门商品
        </h2>
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="product in hotProducts" :key="product.pid">
            <ProductCard :product="product" />
          </el-col>
        </el-row>
      </div>
      
      <div class="section">
        <h2 class="section-title">
          <el-icon><Star /></el-icon>
          最新上架
        </h2>
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="product in newProducts" :key="product.pid">
            <ProductCard :product="product" />
          </el-col>
        </el-row>
      </div>
    </div>
    
    <el-footer class="footer">
      <p>© 2024 电商商城 - 专业的购物平台</p>
    </el-footer>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import Header from '@/components/Header.vue'
import ProductCard from '@/components/ProductCard.vue'
import { getHotProducts, getNewProducts } from '@/api'

const hotProducts = ref([])
const newProducts = ref([])

onMounted(() => {
  loadHotProducts()
  loadNewProducts()
})

const loadHotProducts = async () => {
  const res = await getHotProducts()
  hotProducts.value = res.data
}

const loadNewProducts = async () => {
  const res = await getNewProducts()
  newProducts.value = res.data
}
</script>

<style scoped lang="scss">
.home {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.banner {
  height: 400px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  text-align: center;
  
  h1 {
    font-size: 48px;
    margin-bottom: 20px;
  }
  
  p {
    font-size: 20px;
    margin-bottom: 30px;
    opacity: 0.9;
  }
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
  flex: 1;
}

.section {
  margin-bottom: 50px;
  
  .section-title {
    font-size: 24px;
    font-weight: bold;
    margin-bottom: 25px;
    display: flex;
    align-items: center;
    gap: 10px;
    color: #333;
    
    .el-icon {
      color: #f56c6c;
    }
  }
}

.footer {
  background: #303133;
  color: white;
  text-align: center;
  padding: 30px;
}
</style>
