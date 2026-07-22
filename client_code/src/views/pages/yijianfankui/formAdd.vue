<template>
  <div class="edit_view">
    <div class="breadcrumb-wrapper" style="width: 100%">
      <div class="bread_view">
        <el-breadcrumb separator="/" class="breadcrumb">
          <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }"
            >首页</el-breadcrumb-item
          >
          <el-breadcrumb-item
            class="second_breadcrumb"
            v-for="(item, index) in breadList"
            :key="index"
            >{{ item.name }}</el-breadcrumb-item
          >
        </el-breadcrumb>
      </div>
    </div>
    <el-form
      ref="formRef"
      :model="form"
      class="add_form"
      label-width="120px"
      :rules="rules"
    >
      <el-row>
        <el-col :span="12">
          <el-form-item label="反馈单号" prop="fankuidanhao">
            <el-input
              class="list_inp"
              v-model="form.fankuidanhao"
              placeholder="请输入反馈单号"
              readonly
            ></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="店铺名称" prop="dianpumingcheng">
            <el-input
              class="list_inp"
              v-model="form.dianpumingcheng"
              placeholder="店铺名称"
              type="text"
              :readonly="!isAdd || disabledForm.dianpumingcheng ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="店铺图片" prop="dianputupian">
            <uploads
              :disabled="!isAdd || disabledForm.dianputupian ? true : false"
              action="file/upload"
              tip="请上传店铺图片"
              style="width: 100%; text-align: left"
              :fileUrls="form.dianputupian ? form.dianputupian : ''"
              @change="dianputupianUploadSuccess"
            >
            </uploads>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="店铺类型" prop="dianpuleixing">
            <el-input
              class="list_inp"
              v-model="form.dianpuleixing"
              placeholder="店铺类型"
              type="text"
              :readonly="!isAdd || disabledForm.dianpuleixing ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="商家账号" prop="shangjiazhanghao">
            <el-input
              class="list_inp"
              v-model="form.shangjiazhanghao"
              placeholder="商家账号"
              type="text"
              :readonly="!isAdd || disabledForm.shangjiazhanghao ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="反馈时间" prop="fankuishijian">
            <el-date-picker
              class="list_date"
              v-model="form.fankuishijian"
              format="YYYY-MM-DD HH:mm:ss"
              value-format="YYYY-MM-DD HH:mm:ss"
              type="datetime"
              style="width: 100%"
              :readonly="!isAdd || disabledForm.fankuishijian ? true : false"
              placeholder="请选择反馈时间"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="反馈类型" prop="fankuileixing">
            <el-select
              class="list_sel"
              :disabled="!isAdd || disabledForm.fankuileixing ? true : false"
              v-model="form.fankuileixing"
              placeholder="请选择反馈类型"
              style="width: 100%"
            >
              <el-option
                v-for="(item, index) in fankuileixingLists"
                :label="item"
                :value="item"
              >
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="反馈标题" prop="fankuibiaoti">
            <el-input
              class="list_inp"
              v-model="form.fankuibiaoti"
              placeholder="反馈标题"
              type="text"
              :readonly="!isAdd || disabledForm.fankuibiaoti ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="反馈状态" prop="fankuizhuangtai">
            <el-input
              class="list_inp"
              v-model="form.fankuizhuangtai"
              placeholder="反馈状态"
              type="text"
              :readonly="!isAdd || disabledForm.fankuizhuangtai ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="用户账号" prop="yonghuzhanghao">
            <el-input
              class="list_inp"
              v-model="form.yonghuzhanghao"
              placeholder="用户账号"
              type="text"
              :readonly="!isAdd || disabledForm.yonghuzhanghao ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="用户姓名" prop="yonghuxingming">
            <el-input
              class="list_inp"
              v-model="form.yonghuxingming"
              placeholder="用户姓名"
              type="text"
              :readonly="!isAdd || disabledForm.yonghuxingming ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="24">
          <el-form-item label="内容" prop="neirong">
            <editor
              class="list_editor"
              :value="form.neirong"
              placeholder="请输入内容"
              :readonly="!isAdd || disabledForm.neirong ? true : false"
              :key="!isAdd"
              @change="(e) => editorChange(e, 'neirong')"
            ></editor>
          </el-form-item>
        </el-col>
      </el-row>
      <div class="formModel_btn_box">
        <el-button class="formModel_cancel" @click="backClick">取消</el-button>
        <el-button class="formModel_confirm" @click="save" type="success">
          保存
        </el-button>
      </div>
    </el-form>
  </div>
</template>
<script setup>
import {
  ref,
  getCurrentInstance,
  watch,
  onUnmounted,
  onMounted,
  nextTick,
  computed,
} from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useStore } from 'vuex'
const store = useStore()
const user = computed(() => store.getters['user/session'])
const moment = window.moment
const context = getCurrentInstance()?.appContext.config.globalProperties
const route = useRoute()
const router = useRouter()
//基础信息
const tableName = 'yijianfankui'
const formName = '意见反馈'
//基础信息
const breadList = ref([
  {
    name: formName,
  },
])
//获取唯一标识
const getUUID = () => {
  return new Date().getTime()
}
//form表单
const form = ref({
  fankuidanhao: getUUID(),
  dianpumingcheng: '',
  dianputupian: '',
  dianpuleixing: '',
  shangjiazhanghao: '',
  fankuishijian: '',
  fankuileixing: '',
  fankuibiaoti: '',
  neirong: '',
  fankuizhuangtai: '待处理',
  yonghuzhanghao: '',
  yonghuxingming: '',
  shuliang: '1',
})
const formRef = ref(null)
const id = ref(0)
const type = ref('')
const disabledForm = ref({
  fankuidanhao: false,
  dianpumingcheng: false,
  dianputupian: false,
  dianpuleixing: false,
  shangjiazhanghao: false,
  fankuishijian: false,
  fankuileixing: false,
  fankuibiaoti: false,
  neirong: false,
  fankuizhuangtai: false,
  yonghuzhanghao: false,
  yonghuxingming: false,
  shuliang: false,
})
const isAdd = ref(false)
//表单验证
const rules = ref({
  fankuidanhao: [],
  dianpumingcheng: [],
  dianputupian: [],
  dianpuleixing: [],
  shangjiazhanghao: [],
  fankuishijian: [],
  fankuileixing: [],
  fankuibiaoti: [],
  neirong: [],
  fankuizhuangtai: [],
  yonghuzhanghao: [],
  yonghuxingming: [],
  shuliang: [
    { validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
  ],
})
//店铺图片上传回调
const dianputupianUploadSuccess = (e) => {
  form.value.dianputupian = e
}
//反馈类型列表
const fankuileixingLists = ref([])
//获取info
const getInfo = () => {
  context
    ?.$http({
      url: `${tableName}/info/${id.value}`,
      method: 'get',
    })
    .then((res) => {
      let reg = new RegExp('../../../file', 'g')
      res.data.data.neirong = res.data.data.neirong.replace(
        reg,
        '../../../campusMerchantsFeedback/file',
      )
      form.value = res.data.data
    })
}
const crossRow = ref('')
const crossTable = ref('')
const crossTips = ref('')
const crossColumnName = ref('')
const crossColumnValue = ref('')
//初始化
const init = (
  formId = null,
  formType = 'add',
  formNames = '',
  row = null,
  table = null,
  statusColumnName = null,
  tips = null,
  statusColumnValue = null,
) => {
  form.value.fankuishijian = context?.$toolUtil.getCurDateTime()
  if (formId) {
    id.value = formId
    type.value = formType
  }
  if (formType == 'add') {
    isAdd.value = true
  } else if (formType == 'info') {
    isAdd.value = false
    getInfo()
  } else if (formType == 'edit') {
    isAdd.value = true
    getInfo()
  } else if (formType == 'cross') {
    isAdd.value = true
    // getInfo()
    for (let x in row) {
      if (x == 'fankuidanhao') {
        form.value.fankuidanhao = row[x]
        disabledForm.value.fankuidanhao = true
        continue
      }
      if (x == 'dianpumingcheng') {
        form.value.dianpumingcheng = row[x]
        disabledForm.value.dianpumingcheng = true
        continue
      }
      if (x == 'dianputupian') {
        form.value.dianputupian = row[x]
        disabledForm.value.dianputupian = true
        continue
      }
      if (x == 'dianpuleixing') {
        form.value.dianpuleixing = row[x]
        disabledForm.value.dianpuleixing = true
        continue
      }
      if (x == 'shangjiazhanghao') {
        form.value.shangjiazhanghao = row[x]
        disabledForm.value.shangjiazhanghao = true
        continue
      }
      if (x == 'fankuishijian') {
        form.value.fankuishijian = row[x]
        disabledForm.value.fankuishijian = true
        continue
      }
      if (x == 'fankuileixing') {
        form.value.fankuileixing = row[x]
        disabledForm.value.fankuileixing = true
        continue
      }
      if (x == 'fankuibiaoti') {
        form.value.fankuibiaoti = row[x]
        disabledForm.value.fankuibiaoti = true
        continue
      }
      if (x == 'neirong') {
        form.value.neirong = row[x]
        disabledForm.value.neirong = true
        continue
      }
      if (x == 'fankuizhuangtai') {
        form.value.fankuizhuangtai = row[x]
        disabledForm.value.fankuizhuangtai = true
        continue
      }
      if (x == 'yonghuzhanghao') {
        form.value.yonghuzhanghao = row[x]
        disabledForm.value.yonghuzhanghao = true
        continue
      }
      if (x == 'yonghuxingming') {
        form.value.yonghuxingming = row[x]
        disabledForm.value.yonghuxingming = true
        continue
      }
      if (x == 'shuliang') {
        form.value.shuliang = row[x]
        disabledForm.value.shuliang = true
        continue
      }
    }
    if (row) {
      crossRow.value = row
    }
    if (table) {
      crossTable.value = table
    }
    if (tips) {
      crossTips.value = tips
    }
    if (statusColumnName) {
      crossColumnName.value = statusColumnName
    }
    if (statusColumnValue) {
      crossColumnValue.value = statusColumnValue
    }
    form.value.fankuizhuangtai = '待处理'
    form.value.shuliang = '1'
  }
  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      var json = res.data.data
      if (
        json.hasOwnProperty('yonghuzhanghao') &&
        context?.$toolUtil.storageGet('frontSessionTable') != 'users'
      ) {
        form.value.yonghuzhanghao = json.yonghuzhanghao
        disabledForm.value.yonghuzhanghao = true
      }
      if (
        json.hasOwnProperty('yonghuxingming') &&
        context?.$toolUtil.storageGet('frontSessionTable') != 'users'
      ) {
        form.value.yonghuxingming = json.yonghuxingming
        disabledForm.value.yonghuxingming = true
      }
      if (context?.$toolUtil.storageGet('frontSessionTable') != 'users') {
        disabledForm.value.shuliang = true
      }
      if (localStorage.getItem('autoSave')) {
        localStorage.removeItem('autoSave')
        save()
      }
    })
  fankuileixingLists.value = '投诉,建议,表扬,问题报修'.split(',')
}
//初始化
//取消
const backClick = () => {
  history.back()
}
//富文本数据回调
const editorChange = (e, name) => {
  form.value[name] = e
}
//提交
const save = () => {
  if (form.value.dianputupian != null) {
    form.value.dianputupian = form.value.dianputupian.replace(
      new RegExp(context?.$config.url, 'g'),
      '',
    )
  }
  var table = crossTable.value
  var objcross = JSON.parse(JSON.stringify(crossRow.value))
  let crossUserId = ''
  let crossRefId = ''
  let crossOptNum = ''
  formRef.value.validate(async (valid) => {
    if (valid) {
      if (type.value == 'cross') {
        if (crossColumnName.value != '') {
          if (!crossColumnName.value.startsWith('[')) {
            for (let o in objcross) {
              if (o == crossColumnName.value) {
                objcross[o] = crossColumnValue.value
              }
            }
            //修改跨表数据
            await changeCrossData(objcross)
          } else {
            crossUserId = context?.$toolUtil.storageGet('userid')
            crossRefId = objcross['id']
            crossOptNum = crossColumnName.value
              .replace(/\[/, '')
              .replace(/\]/, '')
          }
        }
      }
      if (crossUserId && crossRefId) {
        //限制用户操作次数
        form.value.crossuserid = crossUserId
        form.value.crossrefid = crossRefId
        let params = {
          page: 1,
          limit: 1000,
          crossuserid: form.value.crossuserid,
          crossrefid: form.value.crossrefid,
        }
        context
          ?.$http({
            url: `${tableName}/page`,
            method: 'get',
            params: params,
          })
          .then(async (res) => {
            if (res.data.data.total >= crossOptNum) {
              context?.$toolUtil.message(`${crossTips.value}`, 'error')
              return false
            } else {
              context
                ?.$http({
                  url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
                  method: 'post',
                  data: form.value,
                })
                .then(async (res) => {
                  context?.$toolUtil.message(`操作成功`, 'success')
                  history.back()
                })
            }
          })
      } else {
        context
          ?.$http({
            url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
            method: 'post',
            data: form.value,
          })
          .then(async (res) => {
            context?.$toolUtil.message(`操作成功`, 'success')
            history.back()
          })
      }
    }
  })
}
//修改跨表数据
const changeCrossData = (row, key) => {
  if (type.value == 'cross') {
    let data = row
    if (key) {
      //如果有指定key，则只更新key属性
      data = {
        id: row.id,
      }
      data[key] = row[key]
    }
    context
      ?.$http({
        url: `${crossTable.value}/update`,
        method: 'post',
        data: data,
      })
      .then((res) => {})
  }
}
onMounted(() => {
  type.value = route.query.type ? route.query.type : 'add'
  let row = null
  let table = null
  let statusColumnName = null
  let tips = null
  let statusColumnValue = null
  if (type.value == 'cross') {
    row = context?.$toolUtil.storageGet('crossObj')
      ? JSON.parse(context?.$toolUtil.storageGet('crossObj'))
      : {}
    table = context?.$toolUtil.storageGet('crossTable')
    statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
    tips = context?.$toolUtil.storageGet('crossTips')
    statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
  }
  init(
    route.query.id ? route.query.id : null,
    type.value,
    '',
    row,
    table,
    statusColumnName,
    tips,
    statusColumnValue,
  )
})
onUnmounted(() => {
  Object.keys(localStorage).map((item) => {
    if (item.startsWith('cross')) {
      localStorage.removeItem(item)
    }
  })
})
</script>
<style lang="scss" scoped></style>
<style lang="scss">
.edit_view {
  width: 100%;
  padding: 0 10%;
  margin: 0 auto;
  position: relative;
  font-size: 16px;
  color: #666;
}
.edit_view .add_form {
  width: 100%;
  margin: 30px auto;
  background: #fff;
  padding: 50px 100px;
  border: 0px solid #eee;
  border-radius: 12px;
}
.edit_view .add_form .el-form-item {
  margin: 0px 0px 20px;
  display: flex;
}
.edit_view .add_form .el-form-item .el-form-item__label {
  width: 150px;
  background: none;
  text-align: right;
  display: block;
  font-size: 16px;
  color: rgb(51, 51, 51);
  font-weight: 500;
}
.edit_view .add_form .el-form-item .el-form-item__content {
  display: flex;
  justify-content: flex-start;
  align-items: center;
  flex-wrap: wrap;
  width: calc(100% - 120px);
}
.edit_view .list_inp .el-input__wrapper {
  height: 36px;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_sel {
  line-height: 36px;

  box-sizing: border-box;
  width: calc(100% - 120px);
  padding: 0px 10px;
  border-radius: 0px;
  background: rgb(255, 255, 255);
  font-size: 16px;
}

.edit_view .list_date {
  line-height: 36px;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--picture-card {
  background-color: rgb(255, 255, 255);
  width: 100px;
  height: 90px;
  line-height: 100px;
  text-align: center;

  border-radius: 0px;
  cursor: pointer;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--picture-card
  .el-icon {
  font-size: 32px;
  color: #999;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .img-uploader
  .el-upload__tip {
  font-size: 15px;
  color: #666;
  margin: 0;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_editor {
  width: 100%;
  height: auto;
  margin: 0px;
  padding: 0px;
  border-radius: 0px;
  border-width: 0px;
  border-style: solid;
  border-color: var(--theme);
  background-color: rgb(255, 255, 255);
}
</style>
