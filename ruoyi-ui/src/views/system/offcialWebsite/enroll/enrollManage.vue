<template>
    <div class="app-container">
      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
        <el-form-item label="项目名称" prop="enrollProName">
          <el-input
            v-model="queryParams.enrollProName"
            placeholder="请输入报名项目名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="报名企业" prop="enrollEnterprise">
          <el-input
            v-model="queryParams.enrollEnterprise"
            placeholder="请输入报名企业"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="联系人" prop="enrollContacts">
          <el-input
            v-model="queryParams.enrollContacts"
            placeholder="请输入联系人"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="报名时间" prop="enrollTime">
          <el-date-picker clearable
            v-model="queryParams.enrollTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择报名时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
  
      <el-row :gutter="10" class="mb8">
        <!-- <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="handleAdd"
            v-hasPermi="['system:enroll:add']"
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
            v-hasPermi="['system:enroll:edit']"
          >修改</el-button>
        </el-col> -->
        <!-- <el-col :span="1.5">
          <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['system:enroll:remove']"
          >删除</el-button>
        </el-col> -->
        <!-- <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['system:enroll:export']"
          >导出</el-button> -->
        <!-- </el-col> -->
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>
  
      <el-table v-loading="loading" :data="enrollList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="id" align="center" prop="id" v-if="true"/>
        <el-table-column label="报名项目名称" align="center" prop="enrollProName" />
        <el-table-column label="报名企业" align="center" prop="enrollEnterprise" />
        <el-table-column label="联系人" align="center" prop="enrollContacts" />
        <el-table-column label="报名时间" align="center" prop="enrollTime" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.enrollTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="报名审核状态" align="center" prop="enrollProcessStatus">
            <template slot-scope="scope">
                <dict-tag :options="dict.type.sys_enroll_status" :value="scope.row.enrollProcessStatus"/>
            </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template slot-scope="scope">
              <!-- <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['system:enroll:edit']"
              >修改</el-button> -->
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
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
  
      <!-- 添加或修改【请填写功能名称】对话框 -->
      <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
        <el-form ref="form" :model="form" :rules="rules" label-width="80px">
          <el-form-item label="报名项目名称" prop="enrollProName">
            <el-input v-model="form.enrollProName" placeholder="请输入报名项目名称" />
          </el-form-item>
          <el-form-item label="报名企业" prop="enrollEnterprise">
            <el-input v-model="form.enrollEnterprise" placeholder="请输入报名企业" />
          </el-form-item>
          <el-form-item label="联系人" prop="enrollContacts">
            <el-input v-model="form.enrollContacts" placeholder="请输入联系人" />
          </el-form-item>
          <el-form-item label="报名时间" prop="enrollTime">
            <el-date-picker clearable
              v-model="form.enrollTime"
              type="datetime"
              value-format="yyyy-MM-dd HH:mm:ss"
              placeholder="请选择报名时间">
            </el-date-picker>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </el-dialog>
    </div>
  </template>
  
  <script>
  import { listEnroll, getEnroll, delEnroll, addEnroll, updateEnroll } from "@/api/system/enroll";
  
  export default {
    name: "Enroll",
    dicts: ['sys_enroll_status'],
    data() {
      return {
        // 按钮loading
        buttonLoading: false,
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
        // 【请填写功能名称】表格数据
        enrollList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          enrollProName: undefined,
          enrollEnterprise: undefined,
          enrollContacts: undefined,
          enrollTime: undefined,
          enrollProcessStatus: undefined,
          enrollName: undefined
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
          id: [
            { required: true, message: "id不能为空", trigger: "blur" }
          ],
          enrollProName: [
            { required: true, message: "报名项目名称不能为空", trigger: "blur" }
          ],
          enrollEnterprise: [
            { required: true, message: "报名企业不能为空", trigger: "blur" }
          ],
          enrollContacts: [
            { required: true, message: "联系人不能为空", trigger: "blur" }
          ],
          enrollTime: [
            { required: true, message: "报名时间不能为空", trigger: "blur" }
          ],
          enrollProcessStatus: [
            { required: true, message: "报名审核状态不能为空", trigger: "change" }
          ]
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询【请填写功能名称】列表 */
      getList() {
        var username = this.$store.state.user
        this.queryParams.enrollName = username.name
        console.log(this.queryParams.enrollName);
        this.loading = true;
        listEnroll(this.queryParams).then(response => {
          this.enrollList = response.rows;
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
        this.form = {
          id: undefined,
          enrollProName: undefined,
          enrollEnterprise: undefined,
          enrollContacts: undefined,
          enrollTime: undefined,
          enrollProcessStatus: undefined
        };
        this.resetForm("form");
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
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加【请填写功能名称】";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.loading = true;
        this.reset();
        const id = row.id || this.ids
        getEnroll(id).then(response => {
          this.loading = false;
          this.form = response.data;
          this.open = true;
          this.title = "修改【请填写功能名称】";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.buttonLoading = true;
            if (this.form.id != null) {
              updateEnroll(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              }).finally(() => {
                this.buttonLoading = false;
              });
            } else {
              addEnroll(this.form).then(response => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              }).finally(() => {
                this.buttonLoading = false;
              });
            }
          }
        });
      },
      /** 删除按钮操作 */
      handleDelete(row) {
        const ids = row.id || this.ids;
        this.$modal.confirm('是否确认删除【请填写功能名称】编号为"' + ids + '"的数据项？').then(() => {
          this.loading = true;
          return delEnroll(ids);
        }).then(() => {
          this.loading = false;
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {
        }).finally(() => {
          this.loading = false;
        });
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('system/enroll/export', {
          ...this.queryParams
        }, `enroll_${new Date().getTime()}.xlsx`)
      }
    }
  };
  </script>
  