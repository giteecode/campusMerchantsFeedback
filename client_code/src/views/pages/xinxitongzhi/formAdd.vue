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

        <el-col :span="12">
          <el-form-item label="通知时间" prop="tongzhishijian">
            <el-date-picker
              class="list_date"
              v-model="form.tongzhishijian"
              format="YYYY-MM-DD HH:mm:ss"
              value-format="YYYY-MM-DD HH:mm:ss"
              type="datetime"
              style="width: 100%"
              :readonly="!isAdd || disabledForm.tongzhishijian ? true : false"
              placeholder="请选择通知时间"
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

        <el-col :span="24">
          <el-form-item label="通知内容" prop="tongzhineirong">
            <editor
              class="list_editor"
              :value="form.tongzhineirong"
              placeholder="请输入通知内容"
              :readonly="!isAdd || disabledForm.tongzhineirong ? true : false"
              :key="!isAdd"
              @change="(e) => editorChange(e, 'tongzhineirong')"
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
const tableName = 'xinxitongzhi'
const formName = '信息通知'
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
  yonghuzhanghao: '',
  yonghuxingming: '',
  tongzhishijian: '',
  tongzhineirong: '',
  shangjiazhanghao: '',
  dianpumingcheng: '',
})
const formRef = ref(null)
const id = ref(0)
const type = ref('')
const disabledForm = ref({
  yonghuzhanghao: false,
  yonghuxingming: false,
  tongzhishijian: false,
  tongzhineirong: false,
  shangjiazhanghao: false,
  dianpumingcheng: false,
})
const isAdd = ref(false)
//表单验证
const rules = ref({
  yonghuzhanghao: [],
  yonghuxingming: [],
  tongzhishijian: [],
  tongzhineirong: [],
  shangjiazhanghao: [],
  dianpumingcheng: [],
})
//获取info
const getInfo = () => {
  context
    ?.$http({
      url: `${tableName}/info/${id.value}`,
      method: 'get',
    })
    .then((res) => {
      let reg = new RegExp('../../../file', 'g')
      res.data.data.tongzhineirong = res.data.data.tongzhineirong.replace(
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
  form.value.tongzhishijian = context?.$toolUtil.getCurDateTime()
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
      if (x == 'tongzhishijian') {
        form.value.tongzhishijian = row[x]
        disabledForm.value.tongzhishijian = true
        continue
      }
      if (x == 'tongzhineirong') {
        form.value.tongzhineirong = row[x]
        disabledForm.value.tongzhineirong = true
        continue
      }
      if (x == 'shangjiazhanghao') {
        form.value.shangjiazhanghao = row[x]
        disabledForm.value.shangjiazhanghao = true
        continue
      }
      if (x == 'dianpumingcheng') {
        form.value.dianpumingcheng = row[x]
        disabledForm.value.dianpumingcheng = true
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
  }
  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      var json = res.data.data
      if (
        json.hasOwnProperty('shangjiazhanghao') &&
        context?.$toolUtil.storageGet('frontSessionTable') != 'users'
      ) {
        form.value.shangjiazhanghao = json.shangjiazhanghao
        disabledForm.value.shangjiazhanghao = true
      }
      if (
        json.hasOwnProperty('dianpumingcheng') &&
        context?.$toolUtil.storageGet('frontSessionTable') != 'users'
      ) {
        form.value.dianpumingcheng = json.dianpumingcheng
        disabledForm.value.dianpumingcheng = true
      }
      if (localStorage.getItem('autoSave')) {
        localStorage.removeItem('autoSave')
        save()
      }
    })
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

.edit_view .list_date {
  line-height: 36px;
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
