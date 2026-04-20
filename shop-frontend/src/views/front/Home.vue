<template>
  <div class="home-page">
    <div class="container">
      <el-carousel height="400px" class="banner">
        <el-carousel-item v-for="item in banners" :key="item.id">
          <div class="banner-item" :style="{ background: item.color }">
            <h2>{{ item.title }}</h2>
            <p>{{ item.desc }}</p>
          </div>
        </el-carousel-item>
      </el-carousel>
      
      <section class="section hot-products">
        <div class="section-header">
          <h2>
            <el-icon><Star /></el-icon>
            热门商品
          </h2>
          <router-link to="/" class="more">查看更多 ></router-link>
        </div>
        <div class="product-grid">
          <div 
            v-for="product in hotProducts" 
            :key="product.id" 
            class="product-card"
            @click="goToDetail(product.id)"
          >
            <div class="product-image">
              <img :src="getImageUrl(product.pic)" :alt="product.pname">
              <span v-if="product.isHot" class="hot-tag">热卖</span>
            </div>
            <div class="product-info">
              <h3 class="product-name">{{ product.pname }}</h3>
              <p class="product-desc">{{ product.pdesc }}</p>
              <div class="product-price">
                <span class="price">¥{{ product.sprice }}</span>
                <span class="original-price">¥{{ product.cprice }}</span>
              </div>
            </div>
          </div>
        </div>
      </section>
      
      <section class="section new-products">
        <div class="section-header">
          <h2>
            <el-icon><Clock /></el-icon>
            最新上架
          </h2>
          <router-link to="/" class="more">查看更多 ></router-link>
        </div>
        <div class="product-grid">
          <div 
            v-for="product in newProducts" 
            :key="product.id" 
            class="product-card"
            @click="goToDetail(product.id)"
          >
            <div class="product-image">
              <img :src="getImageUrl(product.pic)" :alt="product.pname">
              <span class="new-tag">新品</span>
            </div>
            <div class="product-info">
              <h3 class="product-name">{{ product.pname }}</h3>
              <p class="product-desc">{{ product.pdesc }}</p>
              <div class="product-price">
                <span class="price">¥{{ product.sprice }}</span>
                <span class="original-price">¥{{ product.cprice }}</span>
              </div>
            </div>
          </div>
        </div>
      </section>
      
      <section class="section all-products">
        <div class="section-header">
          <h2>
            <el-icon><Goods /></el-icon>
            全部商品
          </h2>
        </div>
        
        <div class="filter-bar">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索商品"
            style="width: 300px"
            @keyup.enter="handleSearch"
          >
            <template #append>
              <el-button :icon="Search" @click="handleSearch" />
            </template>
          </el-input>
        </div>
        
        <div class="product-grid">
          <div 
            v-for="product in products" 
            :key="product.id" 
            class="product-card"
            @click="goToDetail(product.id)"
          >
            <div class="product-image">
              <img :src="getImageUrl(product.pic)" :alt="product.pname">
            </div>
            <div class="product-info">
              <h3 class="product-name">{{ product.pname }}</h3>
              <p class="product-desc">{{ product.pdesc }}</p>
              <div class="product-price">
                <span class="price">¥{{ product.sprice }}</span>
                <span class="original-price">¥{{ product.cprice }}</span>
              </div>
            </div>
          </div>
        </div>
        
        <div class="pagination" v-if="total > 0">
          <el-pagination
            v-model:current-page="currentPage"
            :page-size="pageSize"
            :total="total"
            layout="prev, pager, next"
            @current-change="loadProducts"
          />
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { productApi } from '@/api/product'
import { Star, Clock, Goods, Search } from '@element-plus/icons-vue'

const router = useRouter()

const banners = ref([
  { id: 1, title: '新品上市', desc: '春季新款，限时优惠', color: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' },
  { id: 2, title: '品质生活', desc: '精选好物，品质保证', color: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' },
  { id: 3, title: '会员专享', desc: '注册会员享更多优惠', color: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)' }
])

const hotProducts = ref([])
const newProducts = ref([])
const products = ref([])
const currentPage = ref(1)
const pageSize = ref(8)
const total = ref(0)
const searchKeyword = ref('')

const getImageUrl = (pic) => {
  if (!pic) return 'https://via.placeholder.com/200x200?text=No+Image'
  return `/api/upload/${pic}`
}

const goToDetail = (id) => {
  router.push(`/product/${id}`)
}

const loadHotProducts = async () => {
  try {
    const res = await productApi.getHot()
    hotProducts.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const loadNewProducts = async () => {
  try {
    const res = await productApi.getNew()
    newProducts.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const loadProducts = async () => {
  try {
    const res = await productApi.getPage(currentPage.value, pageSize.value)
    products.value = res.data.list
    total.value = res.data.total
  } catch (e) {
    console.error(e)
  }
}

const handleSearch = async () => {
  if (!searchKeyword.value.trim()) {
    loadProducts()
    return
  }
  try {
    const res = await productApi.search(searchKeyword.value)
    products.value = res.data
    total.value = res.data.length
  } catch (e) {
    console.error(e)
  }
}

onMounted(() => {
  loadHotProducts()
  loadNewProducts()
  loadProducts()
})
</script>

<style lang="scss" scoped>
.home-page {
  .banner {
    border-radius: 8px;
    overflow: hidden;
    margin-bottom: 30px;
    
    .banner-item {
      height: 100%;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      color: #fff;
      
      h2 {
        font-size: 36px;
        margin-bottom: 10px;
      }
      
      p {
        font-size: 18px;
        opacity: 0.9;
      }
    }
  }
  
  .section {
    margin-bottom: 40px;
    
    .section-header {
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin-bottom: 20px;
      padding-bottom: 10px;
      border-bottom: 2px solid #409EFF;
      
      h2 {
        display: flex;
        align-items: center;
        gap: 8px;
        font-size: 20px;
        color: #333;
      }
      
      .more {
        color: #409EFF;
        font-size: 14px;
        
        &:hover {
          text-decoration: underline;
        }
      }
    }
    
    .filter-bar {
      margin-bottom: 20px;
    }
    
    .product-grid {
      display: grid;
      grid-template-columns: repeat(4, 1fr);
      gap: 20px;
      
      @media (max-width: 992px) {
        grid-template-columns: repeat(3, 1fr);
      }
      
      @media (max-width: 768px) {
        grid-template-columns: repeat(2, 1fr);
      }
    }
    
    .product-card {
      background: #fff;
      border-radius: 8px;
      overflow: hidden;
      cursor: pointer;
      transition: all 0.3s;
      box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
      
      &:hover {
        transform: translateY(-5px);
        box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
      }
      
      .product-image {
        position: relative;
        height: 200px;
        background: #f5f5f5;
        
        img {
          width: 100%;
          height: 100%;
          object-fit: cover;
        }
        
        .hot-tag, .new-tag {
          position: absolute;
          top: 10px;
          left: 10px;
          padding: 2px 8px;
          border-radius: 4px;
          font-size: 12px;
          color: #fff;
        }
        
        .hot-tag {
          background: #f56c6c;
        }
        
        .new-tag {
          background: #67c23a;
        }
      }
      
      .product-info {
        padding: 15px;
        
        .product-name {
          font-size: 16px;
          color: #333;
          margin-bottom: 8px;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
        
        .product-desc {
          font-size: 12px;
          color: #999;
          margin-bottom: 10px;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
        
        .product-price {
          .price {
            font-size: 18px;
            color: #e4393c;
            font-weight: bold;
          }
          
          .original-price {
            font-size: 14px;
            color: #999;
            text-decoration: line-through;
            margin-left: 10px;
          }
        }
      }
    }
    
    .pagination {
      display: flex;
      justify-content: center;
      margin-top: 30px;
    }
  }
}
</style>
