<template>
  <div class="product-list-page">
    <Header />
    
    <div class="container">
      <div class="page-header">
        <h1>全部商品</h1>
      </div>
      
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="product in productList" :key="product.pid">
          <ProductCard :product="product" />
        </el-col>
      </el-row>
      
      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="pageNum"
          v-model:page-size="pageSize"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @current-change="loadProducts"
          @size-change="loadProducts"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import Header from '@/components/Header.vue'
import ProductCard from '@/components/ProductCard.vue'
import { getProductPage, searchProducts } from '@/api'

const route = useRoute()
const productList = ref([])
const pageNum = ref(1)
const pageSize = ref(12)
const total = ref(0)

onMounted(() => {
  if (route.query.keyword) {
    handleSearch()
  } else {
    loadProducts()
  }
})

const loadProducts = async () => {
  const res = await getProductPage({ pageNum: pageNum.value, pageSize: pageSize.value })
  productList.value = res.data.list
  total.value = res.data.total
}

const handleSearch = async () => {
  const res = await searchProducts(route.query.keyword)
  productList.value = res.data
  total.value = res.data.length
}
</script>

<style scoped lang="scss">
.product-list-page {
  min-height: 100vh;
  
  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 40px 20px;
  }
  
  .page-header {
    margin-bottom: 30px;
    
    h1 {
      font-size: 28px;
      color: #303133;
    }
  }
  
  .pagination-wrapper {
    display: flex;
    justify-content: center;
    margin-top: 40px;
  }
}
</style>
