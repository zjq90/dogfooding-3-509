<template>
  <div class="order-page">
    <div class="container">
      <div class="order-card">
        <h2 class="page-title">
          <el-icon><Edit /></el-icon>
          填写订单信息
        </h2>
        
        <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
          <el-form-item label="收货人" prop="name">
            <el-input v-model="form.name" placeholder="请输入收货人姓名" />
          </el-form-item>
          
          <el-form-item label="联系电话" prop="phone">
            <el-input v-model="form.phone" placeholder="请输入联系电话" />
          </el-form-item>
          
          <el-form-item label="邮编" prop="post">
            <el-input v-model="form.post" placeholder="请输入邮编" />
          </el-form-item>
          
          <el-form-item label="收货地址" prop="address">
            <el-input v-model="form.address" placeholder="请输入详细收货地址" />
          </el-form-item>
          
          <el-form-item label="备注">
            <el-input v-model="form.remark" type="textarea" placeholder="订单备注（选填）" />
          </el-form-item>
        </el-form>
        
        <div class="order-items">
          <h3>订单商品</h3>
          <el-table :data="cartStore.items" style="width: 100%">
            <el-table-column label="商品" min-width="200">
              <template #default="{ row }">
                <span>{{ row.name }}</span>
              </template>
            </el-table-column>
            <el-table-column label="单价" width="100" align="center">
              <template #default="{ row }">
                ¥{{ row.price }}
              </template>
            </el-table-column>
            <el-table-column label="数量" width="80" align="center">
              <template #default="{ row }">
                {{ row.number }}
              </template>
            </el-table-column>
            <el-table-column label="小计" width="100" align="center">
              <template #default="{ row }">
                ¥{{ (row.price * row.number).toFixed(2) }}
              </template>
            </el-table-column>
          </el-table>
        </div>
        
        <div class="order-total">
          订单总额：<span class="price">¥{{ cartStore.total.toFixed(2) }}</span>
        </div>
        
        <div class="order-actions">
          <el-button @click="$router.back()">返回</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="loading">提交订单</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useCartStore } from '@/stores/cart'
import { orderApi } from '@/api/order'
import { ElMessage } from 'element-plus'
import { Edit } from '@element-plus/icons-vue'

const router = useRouter()
const cartStore = useCartStore()

const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  name: '',
  phone: '',
  post: '',
  address: '',
  remark: ''
})

const rules = {
  name: [{ required: true, message: '请输入收货人姓名', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入联系电话', trigger: 'blur' }],
  post: [{ required: true, message: '请输入邮编', trigger: 'blur' }],
  address: [{ required: true, message: '请输入收货地址', trigger: 'blur' }]
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  
  loading.value = true
  try {
    const productIds = cartStore.items.map(item => item.productId)
    const numbers = cartStore.items.map(item => item.number)
    
    await orderApi.create(form, productIds, numbers)
    cartStore.clearCart()
    ElMessage.success('订单提交成功')
    router.push('/')
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.order-page {
  .order-card {
    background: #fff;
    padding: 30px;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
    
    .page-title {
      display: flex;
      align-items: center;
      gap: 10px;
      margin-bottom: 30px;
      padding-bottom: 15px;
      border-bottom: 1px solid #eee;
    }
    
    .order-items {
      margin-top: 30px;
      
      h3 {
        margin-bottom: 15px;
        color: #333;
      }
    }
    
    .order-total {
      text-align: right;
      margin-top: 20px;
      padding: 15px;
      background: #f5f5f5;
      border-radius: 4px;
      font-size: 16px;
      
      .price {
        font-size: 24px;
        color: #e4393c;
        font-weight: bold;
      }
    }
    
    .order-actions {
      display: flex;
      justify-content: flex-end;
      gap: 15px;
      margin-top: 30px;
    }
  }
}
</style>
