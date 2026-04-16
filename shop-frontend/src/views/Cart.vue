<template>
  <div class="cart-page">
    <Header />
    
    <div class="container">
      <h1 class="page-title">我的购物车</h1>
      
      <el-card v-if="cartStore.items.length > 0">
        <el-table :data="cartStore.items" border>
          <el-table-column prop="pname" label="商品名称" width="300">
            <template #default="scope">
              <div class="product-cell">
                <el-image :src="scope.row.pic" class="item-image" fit="cover" />
                <span>{{ scope.row.pname }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="sprice" label="单价" width="150">
            <template #default="scope">
              <span class="price">¥{{ scope.row.sprice }}</span>
            </template>
          </el-table-column>
          <el-table-column label="数量" width="150">
            <template #default="scope">
              <el-input-number
                v-model="scope.row.number"
                :min="1"
                :max="100"
                @change="cartStore.saveToLocal()"
              />
            </template>
          </el-table-column>
          <el-table-column label="小计" width="150">
            <template #default="scope">
              <span class="price">¥{{ (scope.row.sprice * scope.row.number).toFixed(2) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100">
            <template #default="scope">
              <el-button type="danger" link @click="cartStore.removeFromCart(scope.row.pid)">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        
        <div class="cart-footer">
          <el-button type="danger" @click="cartStore.clearCart()">清空购物车</el-button>
          <div class="total-section">
            <span>共 {{ cartStore.totalCount }} 件商品</span>
            <span class="total-label">总计：</span>
            <span class="total-price">¥{{ cartStore.totalPrice.toFixed(2) }}</span>
            <el-button type="primary" size="large" @click="handleCheckout">
              去结算
            </el-button>
          </div>
        </div>
      </el-card>
      
      <el-empty v-else description="购物车是空的">
        <el-button type="primary" @click="$router.push('/product')">去购物</el-button>
      </el-empty>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import Header from '@/components/Header.vue'
import { useCartStore } from '@/stores/cart'
import { addOrder } from '@/api'

const router = useRouter()
const cartStore = useCartStore()

const user = reactive(JSON.parse(localStorage.getItem('user') || '{}'))

const handleCheckout = async () => {
  if (!user) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  
  const orderItems = cartStore.items.map(item => ({
    pid: item.pid,
    name: item.pname,
    price: item.sprice,
    number: item.number
  }))
  
  const order = {
    uid: user.uid,
    name: user.realname || user.username,
    phone: user.phone || '',
    address: user.addr || '',
    total: cartStore.totalPrice,
    post: '顺丰快递',
    remark: '',
    orderItems
  }
  
  await addOrder(order)
  cartStore.clearCart()
  ElMessage.success('下单成功')
  router.push('/order')
}
</script>

<style scoped lang="scss">
.cart-page {
  min-height: 100vh;
  
  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 40px 20px;
  }
  
  .page-title {
    font-size: 28px;
    margin-bottom: 20px;
    color: #303133;
  }
  
  .product-cell {
    display: flex;
    align-items: center;
    gap: 10px;
    
    .item-image {
      width: 60px;
      height: 60px;
      border-radius: 4px;
    }
  }
  
  .price {
    color: #f56c6c;
    font-weight: 600;
  }
  
  .cart-footer {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-top: 20px;
    padding-top: 20px;
    border-top: 1px solid #ebeef5;
    
    .total-section {
      display: flex;
      align-items: center;
      gap: 20px;
      
      .total-label {
        font-size: 16px;
      }
      
      .total-price {
        font-size: 24px;
        font-weight: bold;
        color: #f56c6c;
      }
    }
  }
}
</style>
