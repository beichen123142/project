<template>
    <div class="app-container">
      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
        <!-- <el-form-item label="信息编码" prop="postCode">
          <el-input
            v-model="queryParams.postCode"
            placeholder="请输入信息编码"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item> -->
        <el-form-item label="发布周期" prop="releaseCycle">
          <el-input
            v-model="queryParams.releaseCycle"
            placeholder="请输入发布周期"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="发布时间">
        <el-date-picker
          v-model="publishTime"
          size="small"
          style="width: 240px"
          value-format="yyyy-MM-dd HH:mm:ss"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="['00:00:00', '23:59:59']"
        ></el-date-picker>
      </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
  
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="handleAdd"
            v-hasPermi="['system:info:insert']"
          >新增</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['business:updata']"
          >修改</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['business:delete']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleImage"
   
        >上传图标</el-button>
      </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>
  
      <el-table v-loading="loading" :data="allList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="id" align="center" prop="id" />
        <el-table-column label="图标" align="center" prop="icon" >
        <template slot-scope="scope">
          <ImagePreview
            v-if="previewListResource && checkFileSuffix(scope.row.fileSuffix)"
            :width=100 :height=100
            :src="scope.row.icon"
            :preview-src-list="[scope.row.icon]"/>
          <span v-text="scope.row.icon"
                v-if="!checkFileSuffix(scope.row.fileSuffix) || !previewListResource"/>
        </template>
        </el-table-column>
        <el-table-column label="业务名称" align="center" prop="businessName" />
        <el-table-column label="名称英文" align="center" prop="businessEnglish" />
        <el-table-column label="业务介绍" align="center" prop="businessIntroduce" />
        <el-table-column label="创建时间" align="center" prop="createDate" />
        <!-- <el-table-column label="新闻信息" align="center" prop="detailedInformation" :show-overflow-tooltip="true" /> -->
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:updata']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:delete']"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
  
      <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
  
      <!-- 添加或修改信息对话框 -->
      <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
        <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="demo-ruleForm">
          <el-form-item label="id" prop="id" :style="{'display':'none'}">
            <el-input v-model="ruleForm.id" ></el-input>
        </el-form-item>
        <el-form-item label="图标" prop="icon">
          <el-select v-model="ruleForm.icon" placeholder="请选择所属栏目"  >
            <el-option :label=item.iconName :value=item.iconUrl v-for="item,index in businessOss" :key="index"></el-option>
          </el-select>    
        </el-form-item>
        <el-form-item label="业务名称" prop="businessName">
          <el-input v-model="ruleForm.businessName" placeholder="请输入新闻标题"></el-input>
        </el-form-item>
        <el-form-item label="名称英文" prop="businessEnglish">
            <el-input v-model="ruleForm.businessEnglish" placeholder="例:2023年第二期"></el-input>
        </el-form-item>
        <el-form-item label="业务介绍" prop="businessIntroduce">
          <el-input type="textarea" v-model="ruleForm.businessIntroduce" rows="10"></el-input>
        </el-form-item>
      </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </el-dialog>

        <!-- 添加或修改OSS对象存储对话框 -->
    <el-dialog :title="title" :visible.sync="openUp" width="500px" append-to-body>
      <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="80px">
        <el-form-item label="文件名">
          <fileBusiness v-model="ruleForm.file" v-if="type === 0"/>
          <imageBusiness v-model="ruleForm.file" v-if="type === 1"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitFormUp">确 定</el-button>
        <el-button @click="cancelFile">取 消</el-button>
      </div>
    </el-dialog>
    </div>
  </template>
  
  <script>
  import { businessList ,delbusiness,businessOssList,addBusiness,updateBusiness,selectBusinessId} from "@/api/system/yewu";
  
  export default {
    name: "Post",
    dicts: ['sys_normal_disable'],
    data() {
      return {
         // 按钮loading
        buttonLoading: false,
        //图标
        businessOss: [],
        // 预览列表图片
        previewListResource: true,
        // 遮罩层
        loading: true,
        // 选中数组
        ids: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 弹出层标题
        type: 0,
        // 表格数据
        allList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 是否显示弹出层
        openUp: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          postCode: undefined,
          postName: undefined,
          status: undefined
        },
        // 创建时间时间范围
          publishTime: [],
        // 表单参数
        ruleForm: {},
        // 表单校验
        rules: {
            icon: [
            { required: true, message: '请选择图标', trigger: 'blur' },
          ],
          businessName: [
            { required: true, message: '请输入业务名称', trigger: 'blur' }
          ],
          businessEnglish: [
            { required: true, message: '请输入英文名称', trigger: 'blur' }
          ],
          businessIntroduce: [
            { required: true, message: '请输入业务介绍', trigger: 'blur' }
          ]
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      handleImage() {
        this.reset();
        this.openUp = true;
        this.title = "上传图片";
        this.type = 1;
      },

      checkFileSuffix(fileSuffix) {
        let arr = ["png", "jpg", "jpeg"];
        return arr.some(type => {
         return fileSuffix.indexOf(type) > -1;
        });
        },
      /** 查询信息列表 */
      getList() {
        this.loading = true;
        businessList(this.queryParams).then(response => {
          this.allList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      },
      // 取消按钮
      cancel() {
        this.open = false;
        this.reset();
      },
      // 取消按钮
      cancelFile() {
        this.openUp = false;
        this.reset();
      },
      // 表单重置
      reset() {
          this.ruleForm = this.$options.data().ruleForm
      },
      /** 搜索按钮操作 */
      handleQuery() {
        this.queryParams.pageNum = 1;
        this.getList();
      },
      /** 重置按钮操作 */
      resetQuery() {
        this.resetForm("queryForm");
        this.handleQuery();
      },
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.id = selection.map(item => item.id)
        this.single = selection.length!=1
        this.multiple = !selection.length
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.busiOss();
        this.reset();
        this.open = true;
        this.title = "添加信息";
       
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.busiOss();
        this.reset();
        const id = row.id || this.id
        selectBusinessId(id).then(response => {
          this.ruleForm = response.data;
          this.open = true;
          this.title = "修改信息";
        });
      },
      /** 提交按钮 */
      submitForm: function() {
        this.busiOss();
        this.$refs["ruleForm"].validate(valid => {
          if (valid) {
            if (this.ruleForm.id != undefined) {
              updateBusiness(this.ruleForm).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addBusiness(this.ruleForm).then(response => {
                if(response.code ===200){
                  this.$modal.msgSuccess("新增成功");
                  this.open = false;
                  this.getList();
                }
              });
            }
          }
        });
      },
      /** 提交按钮 */
     submitFormUp() {
        this.openUp = false;
        this.getList();
      },
      /** 删除按钮操作 */
      handleDelete(row) {
        const id = row.id || this.id;
        this.$modal.confirm('是否确认删除信息编号为"' + id + '"的数据项？').then(function() {
          return delbusiness(id);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('system/post/export', {
          ...this.queryParams
        }, `post_${new Date().getTime()}.xlsx`)
      },
      /** 加载图标 */
      busiOss() {
        businessOssList().then(response => {
          this.businessOss = response.data;
        });
      },
    }
  };
  </script>
  