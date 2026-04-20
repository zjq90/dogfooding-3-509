<template>
  <div class="product-manage">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>商品管理</span>
          <el-button type="primary" @click="handleAdd">添加商品</el-button>
        </div>
      </template>
      
      <el-table :data="products" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column label="图片" width="100">
          <template #default="{ row }">
            <img :src="getImageUrl(row.pic)" style="width: 60px; height: 60px; object-fit: cover; border-radius: 4px;">
          </template>
        </el-table-column>
        <el-table-column prop="pname" label="商品名称" min-width="150" />
        <el-table-column prop="sprice" label="售价" width="100">
          <template #default="{ row }">
            ¥{{ row.sprice }}
          </template>
        </el-table-column>
        <el-table-column prop="cprice" label="原价" width="100">
          <template #default="{ row }">
            ¥{{ row.cprice }}
          </template>
        </el-table-column>
        <el-table-column prop="number" label="库存" width="80" />
        <el-table-column prop="isHot" label="热门" width="80">
          <template #default="{ row }">
            <el-tag :type="row.isHot ? 'danger' : 'info'">
              {{ row.isHot ? '是' : '否' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" text @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" text @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑商品' : '添加商品'" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="名称" prop="pname">
          <el-input v-model="form.pname" placeholder="请输入商品名称" />
        </el-form-item>
        
        <el-form-item label="售价" prop="sprice">
          <el-input-number v-model="form.sprice" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        
        <el-form-item label="原价" prop="cprice">
          <el-input-number v-model="form.cprice" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        
        <el-form-item label="库存" prop="number">
          <el-input-number v-model="form.number" :min="0" style="width: 100%" />
        </el-form-item>
        
        <el-form-item label="描述" prop="pdesc">
          <el-input v-model="form.pdesc" type="textarea" placeholder="请输入商品描述" />
        </el-form-item>
        
        <el-form-item label="热门">
          <el-switch v-model="form.isHot" />
        </el-form-item>
        
        <el-form-item label="图片">
          <el-upload
            class="avatar-uploader"
            :show-file-list="false"
            :before-upload="beforeUpload"
          >
            <img v-if="imageUrl" :src="imageUrl" class="avatar">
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

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { productApi } from '@/api/product'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'

const loading = ref(false)
const products = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const submitting = ref(false)
const formRef = ref(null)
const file = ref(null)
const imageUrl = ref('')

const form = reactive({
  id: null,
  pname: '',
  sprice: 0,
  cprice: 0,
  number: 0,
  pdesc: '',
  isHot: false,
  pic: ''
})

const rules = {
  pname: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
  sprice: [{ required: true, message: '请输入售价', trigger: 'blur' }],
  cprice: [{ required: true, message: '请输入原价', trigger: 'blur' }],
  number: [{ required: true, message: '请输入库存', trigger: 'blur' }]
}

const getImageUrl = (pic) => {
  if (!pic) return 'https://via.placeholder.com/60x60?text=No+Image'
  return `/api/upload/${pic}`
}

const loadProducts = async () => {
  loading.value = true
  try {
    const res = await productApi.getList()
    products.value = res.data
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  Object.assign(form, {
    id: null,
    pname: '',
    sprice: 0,
    cprice: 0,
    number: 0,
    pdesc: '',
    isHot: false,
    pic: ''
  })
  imageUrl.value = ''
  file.value = null
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(form, row)
  imageUrl.value = getImageUrl(row.pic)
  file.value = null
  dialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该商品吗？', '提示', { type: 'warning' })
    await productApi.delete(row.id)
    ElMessage.success('删除成功')
    loadProducts()
  } catch (e) {
    if (e !== 'cancel') console.error(e)
  }
}

const beforeUpload = (uploadFile) => {
  file.value = uploadFile
  imageUrl.value = URL.createObjectURL(uploadFile)
  return false
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  
  submitting.value = true
  try {
    if (isEdit.value) {
      await productApi.update(form, file.value)
      ElMessage.success('更新成功')
    } else {
      await productApi.add(form, file.value)
      ElMessage.success('添加成功')
    }
    dialogVisible.value = false
    loadProducts()
  } catch (e) {
    console.error(e)
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  loadProducts()
})
</script>

<style lang="scss" scoped>
.product-manage {
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }
  
  .avatar-uploader {
    :deep(.el-upload) {
      border: 1px dashed #d9d9d9;
      border-radius: 6px;
      cursor: pointer;
      position: relative;
      overflow: hidden;
      
      &:hover {
        border-color: #409EFF;
      }
    }
    
    .avatar {
      width: 100px;
      height: 100px;
      display: block;
      object-fit: cover;
    }
    
    .avatar-uploader-icon {
      font-size: 28px;
      color: #8c939d;
      width: 100px;
      height: 100px;
      text-align: center;
      line-height: 100px;
    }
  }
}
</style>
