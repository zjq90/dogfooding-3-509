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
          <span>商品管理</span>
          <el-button type="danger" link @click="handleLogout">退出登录</el-button>
        </el-header>
        
        <el-main class="admin-main">
          <div class="toolbar">
            <el-button type="primary" @click="openDialog()">
              <el-icon><Plus /></el-icon>
              添加商品
            </el-button>
          </div>
          
          <el-table :data="tableData" border>
            <el-table-column prop="pid" label="ID" width="80" />
            <el-table-column prop="pname" label="商品名称" />
            <el-table-column label="图片" width="100">
              <template #default="scope">
                <el-image :src="scope.row.pic" class="table-image" fit="cover" />
              </template>
            </el-table-column>
            <el-table-column prop="sprice" label="售价" width="100" />
            <el-table-column prop="cprice" label="市场价" width="100" />
            <el-table-column prop="number" label="库存" width="100" />
            <el-table-column label="是否热门" width="100">
              <template #default="scope">
                <el-tag :type="scope.row.isHot ? 'danger' : 'info'">
                  {{ scope.row.isHot ? '是' : '否' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="180">
              <template #default="scope">
                <el-button type="primary" link @click="openDialog(scope.row)">编辑</el-button>
                <el-button type="danger" link @click="handleDelete(scope.row.pid)">删除</el-button>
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
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑商品' : '添加商品'" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="商品名称">
          <el-input v-model="form.pname" />
        </el-form-item>
        <el-form-item label="售价">
          <el-input-number v-model="form.sprice" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="市场价">
          <el-input-number v-model="form.cprice" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="库存">
          <el-input-number v-model="form.number" :min="0" />
        </el-form-item>
        <el-form-item label="商品图片">
          <el-upload
            :action="uploadUrl"
            :on-success="handleUploadSuccess"
            :show-file-list="false"
          >
            <el-image v-if="form.pic" :src="form.pic" class="upload-image" fit="cover" />
            <el-icon v-else class="upload-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item label="商品描述">
          <el-input v-model="form.pdesc" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="是否热门">
          <el-switch v-model="form.isHot" />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getProductPage, addProduct, updateProduct, deleteProduct } from '@/api'

const router = useRouter()

const tableData = ref([])
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const isEdit = ref(false)
const submitLoading = ref(false)
const uploadUrl = '/api/product/upload'

const form = reactive({
  pid: null,
  pname: '',
  sprice: 0,
  cprice: 0,
  pic: '',
  pdesc: '',
  isHot: false,
  number: 0
})

onMounted(() => {
  loadData()
})

const loadData = async () => {
  const res = await getProductPage({ pageNum: pageNum.value, pageSize: pageSize.value })
  tableData.value = res.data.list
  total.value = res.data.total
}

const openDialog = (row = null) => {
  isEdit.value = !!row
  if (row) {
    Object.assign(form, row)
  } else {
    Object.assign(form, {
      pid: null,
      pname: '',
      sprice: 0,
      cprice: 0,
      pic: '',
      pdesc: '',
      isHot: false,
      number: 0
    })
  }
  dialogVisible.value = true
}

const handleUploadSuccess = (res) => {
  form.pic = res.data
  ElMessage.success('上传成功')
}

const handleSubmit = async () => {
  submitLoading.value = true
  try {
    if (isEdit.value) {
      await updateProduct(form)
      ElMessage.success('编辑成功')
    } else {
      await addProduct(form)
      ElMessage.success('添加成功')
    }
    dialogVisible.value = false
    loadData()
  } finally {
    submitLoading.value = false
  }
}

const handleDelete = async (pid) => {
  await ElMessageBox.confirm('确定删除该商品吗？', '提示', { type: 'warning' })
  await deleteProduct(pid)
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
    
    .toolbar {
      margin-bottom: 20px;
    }
    
    .table-image {
      width: 50px;
      height: 50px;
      border-radius: 4px;
    }
    
    .pagination-wrapper {
      display: flex;
      justify-content: center;
      margin-top: 20px;
    }
    
    .upload-image {
      width: 100px;
      height: 100px;
      border: 1px dashed #dcdfe6;
      border-radius: 4px;
    }
    
    .upload-icon {
      font-size: 28px;
      color: #8c939d;
      width: 100px;
      height: 100px;
      display: flex;
      align-items: center;
      justify-content: center;
      border: 1px dashed #dcdfe6;
      border-radius: 4px;
    }
  }
}
</style>
