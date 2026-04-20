<template>
  <div class="cart-page">
    <div class="container">
      <div class="cart-card">
        <h2 class="page-title">
          <el-icon><ShoppingCart /></el-icon>
          购物车
        </h2>
        
        <el-empty v-if="cartStore.items.length === 0" description="购物车是空的">
          <el-button type="primary" @click="$router.push('/')">去购物</el-button>
        </el-empty>
        
        <template v-else>
          <el-table :data="cartStore.items" style="width: 100%">
            <el-table-column label="商品信息" min-width="300">
              <template #default="{ row }">
                <div class="product-cell">
                  <img :src="getImageUrl(row.pic)" class="product-img">
                  <div class="product-info">
                    <span class="product-name">{{ row.name }}</span>
                  </div>
                </div>
              </template>
            </el-table-column>
            
            <el-table-column label="单价" width="120" align="center">
              <template #default="{ row }">
                <span class="price">¥{{ row.price }}</span>
              </template>
            </el-table-column>
            
            <el-table-column label="数量" width="150" align="center">
              <template #default="{ row }">
                <el-input-number 
                  v-model="row.number" 
                  :min="1" 
                  size="small"
                  @change="handleNumberChange(row)"
                />
              </template>
            </el-table-column>
            
            <el-table-column label="小计" width="120" align="center">
              <template #default="{ row }">
                <span class="price">¥{{ (row.price * row.number).toFixed(2) }}</span>
              </template>
            </el-table-column>
            
            <el-table-column label="操作" width="100" align="center">
              <template #default="{ row }">
                <el-button type="danger" text @click="handleRemove(row.productId)">
                  删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
          
          <div class="cart-footer">
            <div class="total-info">
              共 <span class="count">{{ cartStore.count }}</span> 件商品，
              合计：<span class="price">¥{{ cartStore.total.toFixed(2) }}</span>
            </div>
            <div class="action-btns">
              <el-button @click="handleClear">清空购物车</el-button>
              <el-button type="primary" @click="handleCheckout">去结算</el-button>
            </div>
          </div>
        </template>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useCartStore } from '@/stores/cart'
import { useUserStore } from '@/stores/user'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ShoppingCart } from '@element-plus/icons-vue'

const router = useRouter()
const cartStore = useCartStore()
const userStore = useUserStore()

const getImageUrl = (pic) => {
  if (!pic) return 'https://via.placeholder.com/80x80?text=No+Image'
  return `/api/upload/${pic}`
}

const handleNumberChange = (row) => {
  cartStore.updateNumber(row.productId, row.number)
}

const handleRemove = (productId) => {
  cartStore.removeItem(productId)
  ElMessage.success('已删除')
}

const handleClear = () => {
  ElMessageBox.confirm('确定要清空购物车吗？', '提示', {
    type: 'warning'
  }).then(() => {
    cartStore.clearCart()
    ElMessage.success('购物车已清空')
  }).catch(() => {})
}

const handleCheckout = () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  router.push('/order')
}
</script>

<style lang="scss" scoped>
.cart-page {
  .cart-card {
    background: #fff;
    padding: 30px;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
    
    .page-title {
      display: flex;
      align-items: center;
      gap: 10px;
      margin-bottom: 20px;
      padding-bottom: 15px;
      border-bottom: 1px solid #eee;
    }
    
    .product-cell {
      display: flex;
      align-items: center;
      gap: 15px;
      
      .product-img {
        width: 80px;
        height: 80px;
        object-fit: cover;
        border-radius: 4px;
      }
      
      .product-info {
        .product-name {
          color: #333;
        }
      }
    }
    
    .cart-footer {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-top: 20px;
      padding-top: 20px;
      border-top: 1px solid #eee;
      
      .total-info {
        font-size: 16px;
        
        .count {
          color: #409EFF;
          font-weight: bold;
        }
        
        .price {
          font-size: 24px;
          color: #e4393c;
          font-weight: bold;
        }
      }
      
      .action-btns {
        display: flex;
        gap: 15px;
      }
    }
  }
}
</style>
