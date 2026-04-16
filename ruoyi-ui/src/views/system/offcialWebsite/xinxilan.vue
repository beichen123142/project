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
            v-hasPermi="['system:info:updata']"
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
            v-hasPermi="['system:info:delete']"
          >删除</el-button>
        </el-col>
        <!-- <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['system:info:dao']"
          >导出</el-button>
        </el-col> -->
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>
  
      <el-table v-loading="loading" :data="postList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="id" align="center" prop="id" />
        <el-table-column label="发布周期" align="center" prop="releaseCycle" />
        <el-table-column label="所属栏目" align="center" prop="newsColumn" />
        <el-table-column label="新闻标题" align="center" prop="newsHeadlines" />
        <el-table-column label="发布时间" align="center" prop="releaseTime" />
        <el-table-column label="新闻信息" align="center" prop="detailedInformation" :show-overflow-tooltip="true" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['system:info:updata']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['system:info:delete']"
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
        <el-form-item label="发布周期" prop="releaseCycle">
          <el-input v-model="ruleForm.releaseCycle" placeholder="例:2023年第二期"></el-input>
        </el-form-item>
        <el-form-item label="新闻标题" prop="newsHeadlines">
          <el-input v-model="ruleForm.newsHeadlines" placeholder="请输入新闻标题"></el-input>
        </el-form-item>
        <el-form-item label="所属栏目" prop="newsColumn">
          <el-select v-model="ruleForm.newsColumn" placeholder="请选择所属栏目">
            <el-option label="公司简介" value="公司简介"></el-option>
            <el-option label="关于我们" value="关于我们"></el-option>
            <el-option label="公司信息" value="公司信息"></el-option>
            <el-option label="公司新闻" value="公司新闻"></el-option>
            <el-option label="行业动态" value="行业动态"></el-option>
            <el-option label="服务范围" value="服务范围"></el-option>
            <el-option label="服务宗旨" value="服务宗旨"></el-option>
            <el-option label="招标信息1" value="招标信息1"></el-option>
            <el-option label="招标信息2" value="招标信息2"></el-option>
            <el-option label="招标信息3" value="招标信息3"></el-option>
            <el-option label="招标信息4" value="招标信息4"></el-option>
            <el-option label="经典案例1" value="经典案例1"></el-option>
            <el-option label="经典案例2" value="经典案例2"></el-option>
            <el-option label="经典案例3" value="经典案例3"></el-option>
            <el-option label="新闻中心1" value="新闻中心1"></el-option>
            <el-option label="新闻中心2" value="新闻中心2"></el-option>
            <el-option label="新闻中心3" value="新闻中心3"></el-option>
            <el-option label="备案号" value="备案号"></el-option>
            <el-option label="公司地址" value="公司地址"></el-option>
            <el-option label="联系方式" value="联系方式"></el-option>
            <el-option label="技术支持" value="技术支持"></el-option>
            <el-option label="邮编" value="邮编"></el-option>
         </el-select>
        </el-form-item>
        <el-form-item label="发布时间" required>
          <el-col :span="11">
            <el-form-item prop="releaseTime">
              <el-date-picker type="date" placeholder="选择日期" value-format="yyyy-MM-dd HH:mm:ss" v-model="ruleForm.releaseTime" style="width: 100%;"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-form-item>
        <el-form-item label="信息" prop="detailedInformation">
          <el-input type="textarea" v-model="ruleForm.detailedInformation" rows="10"></el-input>
        </el-form-item>
      </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </el-dialog>
    </div>
  </template>
  
  <script>
  import { listNews, getNews, delNews, addNews, updateNews } from "@/api/system/news";
  
  export default {
    name: "Post",
    dicts: ['sys_normal_disable'],
    data() {
      return {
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
        // 表格数据
        postList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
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
          releaseCycle: [
            { required: true, message: '请输入发布周期', trigger: 'blur' },
          ],
          newsColumn: [
            { required: true, message: '请选择所属栏目', trigger: 'change' }
          ],
          newsHeadlines: [
            { required: true, message: '请输入新闻标题', trigger: 'blur' }
          ],
          releaseTime: [
            { required: true, message: '请选择日期', trigger: 'change' }
          ],
          detailedInformation: [
            { required: true, message: '请填写新闻内容', trigger: 'blur' }
          ]
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询信息列表 */
      getList() {
        this.loading = true;
        listNews(this.addDateRange(this.queryParams,this.publishTime)).then(response => {
          this.postList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      },
      // 取消按钮
      cancel() {
        this.open = false;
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
        this.reset();
        this.open = true;
        this.title = "添加信息";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.id
        getNews(id).then(response => {
          this.ruleForm = response.data;
          this.open = true;
          this.title = "修改信息";
        });
      },
      /** 提交按钮 */
      submitForm: function() {
        this.$refs["ruleForm"].validate(valid => {
          if (valid) {
            if (this.ruleForm.id != undefined) {
              updateNews(this.ruleForm).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addNews(this.ruleForm).then(response => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              });
            }
          }
        });
      },
      /** 删除按钮操作 */
      handleDelete(row) {
        const id = row.id || this.id;
        this.$modal.confirm('是否确认删除信息编号为"' + id + '"的数据项？').then(function() {
          return delNews(id);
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
      }
    }
  };
  </script>
  