<template>
  <div style="padding-top: 50px">
    <el-form ref="elForm" :model="formData" :rules="rules" size="medium" label-width="100px">
      <el-form-item label="公司名称" prop="field101">
        <el-input
          v-model="formData.field101"
          placeholder="请输入公司名称"
          :maxlength="20"
          show-word-limit
          clearable
          prefix-icon="el-icon-star-off"
          :style="{width: '300px'}"
        />
      </el-form-item>
      <el-form-item label="营业执照号" prop="field102">
        <el-input
          v-model="formData.field102"
          placeholder="请输入营业执照号"
          :maxlength="20"
          show-word-limit
          clearable
          prefix-icon="el-icon-star-off"
          :style="{width: '400px'}"
        />
      </el-form-item>
      <el-form-item label="营业执照" prop="field103" required>
        <el-upload
          ref="field103"
          :file-list="field103fileList"
          :action="field103Action"
          :auto-upload="false"
          :before-upload="field103BeforeUpload"
          list-type="picture-card"
          accept="image/*"
        >
          <i class="el-icon-plus" />
          <div slot="tip" class="el-upload__tip">只能上传不超过 10MB 的image/*文件</div>
        </el-upload>
      </el-form-item>
      <el-form-item size="large">
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="resetForm">重置</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
<script>
export default {
  components: {},
  props: [],
  data() {
    return {
      formData: {
        field101: undefined,
        field102: undefined,
        field103: null,
        field104: undefined
      },
      rules: {
        field101: [{
          required: true,
          message: '请输入公司名称',
          trigger: 'blur'
        }],
        field102: [{
          required: true,
          message: '请输入营业执照号',
          trigger: 'blur'
        }]
      },
      field103Action: 'https://jsonplaceholder.typicode.com/posts/',
      field103fileList: []
    }
  },
  computed: {},
  watch: {},
  created() {},
  mounted() {},
  methods: {
    submitForm() {
      this.$refs['elForm'].validate(valid => {
        if (!valid) return
        // TODO 提交表单
      })
    },
    resetForm() {
      this.$refs['elForm'].resetFields()
    },
    field103BeforeUpload(file) {
      const isRightSize = file.size / 1024 / 1024 < 10
      if (!isRightSize) {
        this.$message.error('文件大小超过 10MB')
      }
      const isAccept = new RegExp('image/*').test(file.type)
      if (!isAccept) {
        this.$message.error('应该选择image/*类型的文件')
      }
      return isRightSize && isAccept
    },
    submitUpload() {
      this.$refs['field103'].submit()
    }
  }
}

</script>
  <style>
  .el-upload__tip {
    line-height: 1.2;
  }

  </style>
