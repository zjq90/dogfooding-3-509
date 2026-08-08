<template>
  <div class="orders-page">
    <h1 class="page-title">订单管理</h1>
    
    <el-table :data="orders" v-loading="loading" stripe>
      <el-table-column prop="orderId" label="订单号" width="100" />
      <el-table-column prop="receiverName" label="收货人" />
      <el-table-column prop="phone" label="联系电话" />
      <el-table-column prop="address" label="收货地址" show-overflow-tooltip />
      <el-table-column prop="totalAmount" label="订单金额" width="120">
        <template #default="{ row }">
          <span style="color: #f56c6c; font-weight: bold;">¥{{ row.totalAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.status)">{{ getStatusText(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="下单时间" width="180">
        <template #default="{ row }">
          {{ formatDate(row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button type="primary" link @click="showDetail(row)">详情</el-button>
          <el-button 
            v-if="row.status === 0" 
            type="success" 
            link 
            @click="updateStatus(row, 1)"
          >
            处理
          </el-button>
          <el-button 
            v-if="row.status === 1" 
            type="warning" 
            link 
            @click="updateStatus(row, 2)"
          >
            发货
          </el-button>
          <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <div class="pagination">
      <el-pagination
        v-model:current-page="pageNum"
        v-model:page-size="pageSize"
        :total="total"
        :page-sizes="[10, 20, 50]"
        layout="total, sizes, prev, pager, next"
        @size-change="handleSizeChange"
        @current-change="handlePageChange"
      />
    </div>
    
    <!-- Order Detail Dialog -->
    <el-dialog v-model="detailVisible" title="订单详情" width="700px">
      <div v-if="currentOrder" class="order-detail">
        <div class="detail-section">
          <h4>订单信息</h4>
          <p><strong>订单号:</strong> {{ currentOrder.orderId }}</p>
          <p><strong>下单时间:</strong> {{ formatDate(currentOrder.createTime) }}</p>
          <p><strong>订单状态:</strong> <el-tag :type="getStatusType(currentOrder.status)">{{ getStatusText(currentOrder.status) }}</el-tag></p>
          <p v-if="currentOrder.remark"><strong>备注:</strong> {{ currentOrder.remark }}</p>
        </div>
        
        <div class="detail-section">
          <h4>收货信息</h4>
          <p><strong>收货人:</strong> {{ currentOrder.receiverName }}</p>
          <p><strong>联系电话:</strong> {{ currentOrder.phone }}</p>
          <p><strong>收货地址:</strong> {{ currentOrder.address }}</p>
          <p><strong>邮政编码:</strong> {{ currentOrder.postalCode }}</p>
        </div>
        
        <div class="detail-section">
          <h4>商品信息</h4>
          <el-table :data="currentOrder.orderItems" size="small">
            <el-table-column prop="productName" label="商品名称" />
            <el-table-column prop="price" label="单价" width="100">
              <template #default="{ row }">
                ¥{{ row.price }}
              </template>
            </el-table-column>
            <el-table-column prop="quantity" label="数量" width="80" />
            <el-table-column label="小计" width="100">
              <template #default="{ row }">
                <span style="color: #f56c6c;">¥{{ (row.price * row.quantity).toFixed(2) }}</span>
              </template>
            </el-table-column>
          </el-table>
        </div>
        
        <div class="detail-total">
          <span>订单总额:</span>
          <span class="total-price">¥{{ currentOrder.totalAmount }}</span>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

export default {
  name: 'AdminOrders',
  setup() {
    const loading = ref(false)
    const orders = ref([])
    const total = ref(0)
    const pageNum = ref(1)
    const pageSize = ref(10)
    const detailVisible = ref(false)
    const currentOrder = ref(null)
    
    const getStatusType = (status) => {
      const types = ['info', 'warning', 'success', 'success']
      return types[status] || 'info'
    }
    
    const getStatusText = (status) => {
      const texts = ['待处理', '已处理', '已发货', '已完成']
      return texts[status] || '未知'
    }
    
    const formatDate = (dateStr) => {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return date.toLocaleString('zh-CN')
    }
    
    const fetchOrders = async () => {
      loading.value = true
      try {
        const res = await axios.get(`/api/order/page?pageNum=${pageNum.value}&pageSize=${pageSize.value}`)
        if (res.data.code === 200) {
          orders.value = res.data.data.list
          total.value = res.data.data.total
        }
      } catch (e) {
        ElMessage.error('获取订单列表失败')
      } finally {
        loading.value = false
      }
    }
    
    const showDetail = (row) => {
      currentOrder.value = row
      detailVisible.value = true
    }
    
    const updateStatus = async (row, status) => {
      try {
        const statusText = status === 1 ? '处理' : '发货'
        await ElMessageBox.confirm(`确定要${statusText}该订单吗？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await axios.put(`/api/order/${row.orderId}/status?status=${status}`)
        ElMessage.success('操作成功')
        fetchOrders()
      } catch (e) {
        if (e !== 'cancel') {
          ElMessage.error('操作失败')
        }
      }
    }
    
    const handleDelete = async (row) => {
      try {
        await ElMessageBox.confirm('确定要删除该订单吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await axios.delete(`/api/order/${row.orderId}`)
        ElMessage.success('删除成功')
        fetchOrders()
      } catch (e) {
        if (e !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }
    
    const handleSizeChange = (val) => {
      pageSize.value = val
      fetchOrders()
    }
    
    const handlePageChange = (val) => {
      pageNum.value = val
      fetchOrders()
    }
    
    onMounted(() => {
      fetchOrders()
    })
    
    return {
      loading,
      orders,
      total,
      pageNum,
      pageSize,
      detailVisible,
      currentOrder,
      getStatusType,
      getStatusText,
      formatDate,
      showDetail,
      updateStatus,
      handleDelete,
      handleSizeChange,
      handlePageChange
    }
  }
}
</script>

<style scoped>
.orders-page {
  padding: 20px 0;
}

.page-title {
  font-size: 24px;
  margin-bottom: 24px;
  color: #333;
}

.pagination {
  margin-top: 24px;
  display: flex;
  justify-content: flex-end;
}

.order-detail {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.detail-section {
  padding: 16px;
  background: #f5f5f5;
  border-radius: 8px;
}

.detail-section h4 {
  margin-bottom: 12px;
  color: #333;
}

.detail-section p {
  margin: 8px 0;
  color: #666;
}

.detail-total {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  gap: 16px;
  padding-top: 16px;
  border-top: 1px solid #ebeef5;
  font-size: 16px;
}

.total-price {
  font-size: 24px;
  font-weight: bold;
  color: #f56c6c;
}
</style>
