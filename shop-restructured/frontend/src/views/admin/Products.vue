<template>
  <div class="products-page">
    <div class="page-header">
      <h1 class="page-title">商品管理</h1>
      <el-button type="primary" @click="showAddDialog">
        <el-icon><Plus /></el-icon> 添加商品
      </el-button>
    </div>
    
    <div class="search-bar">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索商品名称"
        clearable
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button @click="handleSearch">
            <el-icon><Search /></el-icon>
          </el-button>
        </template>
      </el-input>
    </div>
    
    <el-table :data="products" v-loading="loading" stripe>
      <el-table-column prop="productId" label="ID" width="80" />
      <el-table-column label="图片" width="100">
        <template #default="{ row }">
          <img :src="getImageUrl(row.picture)" class="product-thumb" />
        </template>
      </el-table-column>
      <el-table-column prop="productName" label="商品名称" />
      <el-table-column prop="salePrice" label="售价" width="120">
        <template #default="{ row }">
          <span style="color: #f56c6c;">¥{{ row.salePrice }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="costPrice" label="成本价" width="120">
        <template #default="{ row }">
          ¥{{ row.costPrice }}
        </template>
      </el-table-column>
      <el-table-column prop="stockQuantity" label="库存" width="100" />
      <el-table-column prop="isHot" label="热门" width="80">
        <template #default="{ row }">
          <el-tag :type="row.isHot ? 'danger' : 'info'">{{ row.isHot ? '是' : '否' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button type="primary" link @click="showEditDialog(row)">编辑</el-button>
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
    
    <!-- Add/Edit Dialog -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑商品' : '添加商品'"
      width="600px"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="商品名称" prop="productName">
          <el-input v-model="form.productName" />
        </el-form-item>
        <el-form-item label="售价" prop="salePrice">
          <el-input-number v-model="form.salePrice" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="成本价" prop="costPrice">
          <el-input-number v-model="form.costPrice" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="库存" prop="stockQuantity">
          <el-input-number v-model="form.stockQuantity" :min="0" />
        </el-form-item>
        <el-form-item label="热门">
          <el-switch v-model="form.isHot" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" type="textarea" rows="3" />
        </el-form-item>
        <el-form-item label="图片">
          <el-upload
            class="avatar-uploader"
            action="/api/product/upload"
            :show-file-list="false"
            :on-success="handleUploadSuccess"
            :before-upload="beforeUpload"
          >
            <img v-if="form.picture" :src="getImageUrl(form.picture)" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

export default {
  name: 'AdminProducts',
  setup() {
    const loading = ref(false)
    const products = ref([])
    const total = ref(0)
    const pageNum = ref(1)
    const pageSize = ref(10)
    const searchKeyword = ref('')
    
    const dialogVisible = ref(false)
    const isEdit = ref(false)
    const submitting = ref(false)
    const formRef = ref(null)
    
    const form = reactive({
      productId: null,
      productName: '',
      salePrice: 0,
      costPrice: 0,
      stockQuantity: 0,
      isHot: false,
      description: '',
      picture: ''
    })
    
    const rules = {
      productName: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
      salePrice: [{ required: true, message: '请输入售价', trigger: 'blur' }],
      costPrice: [{ required: true, message: '请输入成本价', trigger: 'blur' }],
      stockQuantity: [{ required: true, message: '请输入库存', trigger: 'blur' }]
    }
    
    const getImageUrl = (picture) => {
      if (!picture) return 'https://via.placeholder.com/60x60?text=No+Image'
      return `http://localhost:8080/upload/${picture}`
    }
    
    const fetchProducts = async () => {
      loading.value = true
      try {
        const res = await axios.get(`/api/product/page?pageNum=${pageNum.value}&pageSize=${pageSize.value}`)
        if (res.data.code === 200) {
          products.value = res.data.data.list
          total.value = res.data.data.total
        }
      } catch (e) {
        ElMessage.error('获取商品列表失败')
      } finally {
        loading.value = false
      }
    }
    
    const handleSearch = async () => {
      if (!searchKeyword.value) {
        fetchProducts()
        return
      }
      try {
        const res = await axios.get(`/api/product/search?keyword=${searchKeyword.value}`)
        if (res.data.code === 200) {
          products.value = res.data.data
          total.value = res.data.data.length
        }
      } catch (e) {
        ElMessage.error('搜索失败')
      }
    }
    
    const showAddDialog = () => {
      isEdit.value = false
      Object.assign(form, {
        productId: null,
        productName: '',
        salePrice: 0,
        costPrice: 0,
        stockQuantity: 0,
        isHot: false,
        description: '',
        picture: ''
      })
      dialogVisible.value = true
    }
    
    const showEditDialog = (row) => {
      isEdit.value = true
      Object.assign(form, row)
      dialogVisible.value = true
    }
    
    const handleSubmit = async () => {
      const valid = await formRef.value.validate().catch(() => false)
      if (!valid) return
      
      submitting.value = true
      try {
        if (isEdit.value) {
          await axios.put(`/api/product/${form.productId}`, form)
          ElMessage.success('更新成功')
        } else {
          await axios.post('/api/product', form)
          ElMessage.success('添加成功')
        }
        dialogVisible.value = false
        fetchProducts()
      } catch (e) {
        ElMessage.error(isEdit.value ? '更新失败' : '添加失败')
      } finally {
        submitting.value = false
      }
    }
    
    const handleDelete = async (row) => {
      try {
        await ElMessageBox.confirm('确定要删除该商品吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await axios.delete(`/api/product/${row.productId}`)
        ElMessage.success('删除成功')
        fetchProducts()
      } catch (e) {
        if (e !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }
    
    const handleUploadSuccess = (res) => {
      if (res.code === 200) {
        form.picture = res.data
        ElMessage.success('上传成功')
      }
    }
    
    const beforeUpload = (file) => {
      const isJPG = file.type === 'image/jpeg' || file.type === 'image/png'
      const isLt2M = file.size / 1024 / 1024 < 2
      
      if (!isJPG) {
        ElMessage.error('只支持 JPG/PNG 格式!')
      }
      if (!isLt2M) {
        ElMessage.error('图片大小不能超过 2MB!')
      }
      return isJPG && isLt2M
    }
    
    const handleSizeChange = (val) => {
      pageSize.value = val
      fetchProducts()
    }
    
    const handlePageChange = (val) => {
      pageNum.value = val
      fetchProducts()
    }
    
    onMounted(() => {
      fetchProducts()
    })
    
    return {
      loading,
      products,
      total,
      pageNum,
      pageSize,
      searchKeyword,
      dialogVisible,
      isEdit,
      submitting,
      formRef,
      form,
      rules,
      getImageUrl,
      handleSearch,
      showAddDialog,
      showEditDialog,
      handleSubmit,
      handleDelete,
      handleUploadSuccess,
      beforeUpload,
      handleSizeChange,
      handlePageChange
    }
  }
}
</script>

<style scoped>
.products-page {
  padding: 20px 0;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.page-title {
  font-size: 24px;
  color: #333;
}

.search-bar {
  margin-bottom: 20px;
  max-width: 400px;
}

.product-thumb {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  object-fit: cover;
}

.pagination {
  margin-top: 24px;
  display: flex;
  justify-content: flex-end;
}

.avatar-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  width: 178px;
  height: 178px;
}

.avatar-uploader:hover {
  border-color: #409EFF;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
  line-height: 178px;
}

.avatar {
  width: 178px;
  height: 178px;
  display: block;
  object-fit: cover;
}
</style>
