<template>
  <div class="order-manage">
    <el-card>
      <template #header>
        <span>订单管理</span>
      </template>
      
      <el-table :data="orders" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="订单号" width="120" />
        <el-table-column prop="name" label="收货人" width="100" />
        <el-table-column prop="phone" label="电话" width="120" />
        <el-table-column prop="address" label="地址" min-width="150" />
        <el-table-column prop="total" label="金额" width="100">
          <template #default="{ row }">
            ¥{{ row.total }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 0 ? 'warning' : 'success'">
              {{ row.status === 0 ? '待发货' : '已发货' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="date" label="下单时间" width="180">
          <template #default="{ row }">
            {{ formatDate(row.date) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" text @click="handleView(row)">详情</el-button>
            <el-button 
              v-if="row.status === 0" 
              type="success" 
              text 
              @click="handleShip(row)"
            >发货</el-button>
            <el-button type="danger" text @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog v-model="detailVisible" title="订单详情" width="600px">
      <el-descriptions :column="2" border v-if="currentOrder">
        <el-descriptions-item label="订单号">{{ currentOrder.id }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="currentOrder.status === 0 ? 'warning' : 'success'">
            {{ currentOrder.status === 0 ? '待发货' : '已发货' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="收货人">{{ currentOrder.name }}</el-descriptions-item>
        <el-descriptions-item label="电话">{{ currentOrder.phone }}</el-descriptions-item>
        <el-descriptions-item label="地址" :span="2">{{ currentOrder.address }}</el-descriptions-item>
        <el-descriptions-item label="邮编">{{ currentOrder.post }}</el-descriptions-item>
        <el-descriptions-item label="备注">{{ currentOrder.remark || '无' }}</el-descriptions-item>
        <el-descriptions-item label="下单时间" :span="2">{{ formatDate(currentOrder.date) }}</el-descriptions-item>
      </el-descriptions>
      
      <h4 style="margin: 20px 0 10px">订单商品</h4>
      <el-table :data="currentOrder?.sorderList || []" style="width: 100%">
        <el-table-column prop="name" label="商品名称" />
        <el-table-column prop="price" label="单价" width="100">
          <template #default="{ row }">
            ¥{{ row.price }}
          </template>
        </el-table-column>
        <el-table-column prop="number" label="数量" width="80" />
        <el-table-column label="小计" width="100">
          <template #default="{ row }">
            ¥{{ (row.price * row.number).toFixed(2) }}
          </template>
        </el-table-column>
      </el-table>
      
      <div style="text-align: right; margin-top: 15px; font-size: 16px">
        订单总额：<span style="color: #e4393c; font-weight: bold">¥{{ currentOrder?.total }}</span>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { orderApi } from '@/api/order'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const orders = ref([])
const detailVisible = ref(false)
const currentOrder = ref(null)

const formatDate = (date) => {
  if (!date) return ''
  return new Date(date).toLocaleString()
}

const loadOrders = async () => {
  loading.value = true
  try {
    const res = await orderApi.getList()
    orders.value = res.data
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}

const handleView = (row) => {
  currentOrder.value = row
  detailVisible.value = true
}

const handleShip = async (row) => {
  try {
    await ElMessageBox.confirm('确定要发货吗？', '提示', { type: 'warning' })
    await orderApi.updateStatus(row.id, 1)
    ElMessage.success('发货成功')
    loadOrders()
  } catch (e) {
    if (e !== 'cancel') console.error(e)
  }
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该订单吗？', '提示', { type: 'warning' })
    await orderApi.delete(row.id)
    ElMessage.success('删除成功')
    loadOrders()
  } catch (e) {
    if (e !== 'cancel') console.error(e)
  }
}

onMounted(() => {
  loadOrders()
})
</script>

<style lang="scss" scoped>
.order-manage {
  h4 {
    color: #333;
    font-weight: bold;
  }
}
</style>
