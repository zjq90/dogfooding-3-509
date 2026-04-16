<template>
  <div class="product-card" @click="goDetail">
    <div class="image-wrapper">
      <el-image
        :src="product.pic"
        fit="cover"
        class="product-image"
        :preview-src-list="[product.pic]"
      >
        <template #error>
          <div class="image-slot">
            <el-icon><Picture /></el-icon>
          </div>
        </template>
      </el-image>
      <el-tag v-if="product.isHot" type="danger" class="hot-tag">热卖</el-tag>
    </div>
    
    <div class="product-info">
      <h3 class="product-name">{{ product.pname }}</h3>
      <p class="product-desc">{{ product.pdesc }}</p>
      <div class="product-bottom">
        <span class="price">¥{{ product.sprice }}</span>
        <el-button type="primary" size="small" @click.stop="handleAddCart">
          加入购物车
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useCartStore } from '@/stores/cart'

const props = defineProps({
  product: {
    type: Object,
    required: true
  }
})

const router = useRouter()
const cartStore = useCartStore()

const goDetail = () => {
  router.push(`/product/${props.product.pid}`)
}

const handleAddCart = () => {
  cartStore.addToCart(props.product, 1)
  ElMessage.success('已加入购物车')
}
</script>

<style scoped lang="scss">
.product-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  cursor: pointer;
  transition: all 0.3s;
  margin-bottom: 20px;
  
  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
  }
  
  .image-wrapper {
    position: relative;
    height: 200px;
    overflow: hidden;
    
    .product-image {
      width: 100%;
      height: 100%;
    }
    
    .image-slot {
      display: flex;
      align-items: center;
      justify-content: center;
      height: 100%;
      background: #f5f7fa;
      color: #909399;
      font-size: 40px;
    }
    
    .hot-tag {
      position: absolute;
      top: 10px;
      right: 10px;
    }
  }
  
  .product-info {
    padding: 15px;
    
    .product-name {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
      margin-bottom: 8px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }
    
    .product-desc {
      font-size: 13px;
      color: #909399;
      margin-bottom: 15px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }
    
    .product-bottom {
      display: flex;
      justify-content: space-between;
      align-items: center;
      
      .price {
        font-size: 20px;
        font-weight: bold;
        color: #f56c6c;
      }
    }
  }
}
</style>
