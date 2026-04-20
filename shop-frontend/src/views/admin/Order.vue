<template>
  <div class="admin-layout">
    <el-container>
      <el-aside width="200px" class="sidebar">
        <div class="logo">
          <el-icon><Setting /></el-icon>
          <span>管理后台</span>
        </div>
        
        <el-menu
          :default-active="$route.path"
          router
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409eff"
        >
          <el-menu-item index="/admin/dashboard">
            <el-icon><DataAnalysis /></el-icon>
            <span>数据概览</span>
          </el-menu-item>
          <el-menu-item index="/admin/product">
            <el-icon><Goods /></el-icon>
            <span>商品管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/order">
            <el-icon><Document /></el-icon>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/user">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <el-container>
        <el-header class="admin-header">
          <span>订单管理</span>
          <el-button type="danger" link @click="handleLogout">退出登录</el-button>
        </el-header>
        
        <el-main class="admin-main">
          <el-table :data="tableData" border>
            <el-table-column prop="fid" label="订单号" width="120" />
            <el-table-column prop="name" label="收货人" width="120" />
            <el-table-column prop="phone" label="电话" width="130" />
            <el-table-column prop="address" label="地址" />
            <el-table-column prop="total" label="金额" width="100">
              <template #default="scope">
                <span class="price">¥{{ scope.row.total }}</span>
              </template>
            </el-table-column>
            <el-table-column label="状态" width="100">
              <template #default="scope">
                <el-tag :type="scope.row.status === 1 ? 'success' : 'warning'">
                  {{ scope.row.status === 1 ? '已完成' : '待处理' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="date" label="下单时间" width="180" />
            <el-table-column label="操作" width="180">
              <template #default="scope">
                <el-button 
                  type="success" 
                  link 
                  v-if="scope.row.status === 0"
                  @click="handleComplete(scope.row.fid)"
                >
                  完成订单
                </el-button>
                <el-button type="danger" link @click="handleDelete(scope.row.fid)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
          
          <div class="pagination-wrapper">
            <el-pagination
              v-model:current-page="pageNum"
              v-model:page-size="pageSize"
              :total="total"
              layout="total, prev, pager, next"
              @current-change="loadData"
            />
          </div>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getOrderPage, updateOrderStatus, deleteOrder } from '@/api'

const router = useRouter()

const tableData = ref([])
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)

onMounted(() => {
  loadData()
})

const loadData = async () => {
  const res = await getOrderPage({ pageNum: pageNum.value, pageSize: pageSize.value })
  tableData.value = res.data.list
  total.value = res.data.total
}

const handleComplete = async (fid) => {
  await ElMessageBox.confirm('确定完成该订单吗？', '提示', { type: 'warning' })
  await updateOrderStatus(fid, 1)
  ElMessage.success('订单已完成')
  loadData()
}

const handleDelete = async (fid) => {
  await ElMessageBox.confirm('确定删除该订单吗？', '提示', { type: 'warning' })
  await deleteOrder(fid)
  ElMessage.success('删除成功')
  loadData()
}

const handleLogout = () => {
  localStorage.removeItem('admin')
  ElMessage.success('退出成功')
  router.push('/login')
}
</script>

<style scoped lang="scss">
.admin-layout {
  min-height: 100vh;
  
  .sidebar {
    background: #304156;
    
    .logo {
      height: 60px;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 10px;
      color: white;
      font-size: 18px;
      font-weight: bold;
      border-bottom: 1px solid rgba(255, 255, 255, 0.1);
    }
  }
  
  .admin-header {
    background: white;
    display: flex;
    justify-content: space-between;
    align-items: center;
    border-bottom: 1px solid #ebeef5;
    font-size: 16px;
  }
  
  .admin-main {
    background: #f5f7fa;
    
    .price {
      color: #f56c6c;
      font-weight: 600;
    }
    
    .pagination-wrapper {
      display: flex;
      justify-content: center;
      margin-top: 20px;
    }
  }
}
</style>
