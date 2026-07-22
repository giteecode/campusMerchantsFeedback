<template>
  <div>
    <el-dialog
      modal-class="edit_form_modal"
      class="edit_form"
      v-model="formVisible"
      :title="formTitle"
      width="60%"
      destroy-on-close
      :fullscreen="false"
    >
      <el-form
        class="formModel_form"
        ref="formRef"
        :model="form"
        :rules="rules"
      >
        <el-row>
          <el-col :span="12">
            <el-form-item label="反馈单号" prop="fankuidanhao">
              <el-input
                class="list_inp"
                v-model="form.fankuidanhao"
                :readonly="true"
                placeholder="反馈单号"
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
                :readonly="
                  !isAdd || disabledForm.dianpumingcheng ? true : false
                "
              />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item prop="dianputupian" label="店铺图片">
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
                :readonly="
                  !isAdd || disabledForm.shangjiazhanghao ? true : false
                "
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
                :readonly="
                  !isAdd || disabledForm.fankuizhuangtai ? true : false
                "
              />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="内容" prop="neirong">
              <editor
                :value="form.neirong"
                placeholder="请输入内容"
                :readonly="!isAdd || disabledForm.neirong ? true : false"
                :key="!isAdd"
                class="list_editor"
                @change="(e) => editorChange(e, 'neirong')"
              ></editor>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer v-if="isAdd || type == 'logistics' || type == 'reply'">
        <span class="formModel_btn_box">
          <el-button class="cancel_btn" @click="closeClick">取消</el-button>
          <el-button class="confirm_btn" type="primary" @click="save">
            提交
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>
<script setup>
import {
  reactive,
  ref,
  getCurrentInstance,
  nextTick,
  computed,
  defineEmits,
} from 'vue'
import { useStore } from 'vuex'
const moment = window.moment
const store = useStore()
const user = computed(() => store.getters['user/session'])
const context = getCurrentInstance()?.appContext.config.globalProperties
const emit = defineEmits(['formModelChange'])
const isAdmin =
  localStorage.getItem('isAdmin') ||
  context.$toolUtil.storageGet('sessionTable') == 'users'
//基础信息
const tableName = 'yijianfankui'
const formName = '意见反馈'
//基础信息
//form表单
const form = ref({})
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
const formVisible = ref(false)
const isAdd = ref(false)
const formTitle = ref('')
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
//表单验证

const formRef = ref(null)
const id = ref(0)
const type = ref('')
//店铺图片上传回调
const dianputupianUploadSuccess = (e) => {
  form.value.dianputupian = e
}
//反馈类型列表
const fankuileixingLists = ref([])
//获取唯一标识
const getUUID = () => {
  return new Date().getTime()
}
//重置
const resetForm = () => {
  form.value = {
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
  }
}
//获取info
const getInfo = () => {
  context
    ?.$http({
      url: `${tableName}/info/${id.value}`,
      method: 'get',
    })
    .then((res) => {
      let reg = new RegExp('../../../file', 'g')
      res.data.data.neirong = res.data.data.neirong
        ? res.data.data.neirong.replace(
            reg,
            '../../../campusMerchantsFeedback/file',
          )
        : ''
      form.value = res.data.data
      formVisible.value = true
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
  resetForm()
  form.value.fankuishijian = context?.$toolUtil.getCurDateTime()
  if (formId) {
    id.value = formId
    type.value = formType
  }
  if (formType == 'add') {
    isAdd.value = true
    formTitle.value = '新增' + formName
    formVisible.value = true
  } else if (formType == 'info') {
    isAdd.value = false
    formTitle.value = '查看' + formName
    getInfo()
  } else if (formType == 'edit') {
    isAdd.value = true
    formTitle.value = '修改' + formName
    getInfo()
  } else if (formType == 'cross') {
    isAdd.value = true
    formTitle.value = formNames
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
    formVisible.value = true
  }
  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      var json = res.data.data
      if (
        json.hasOwnProperty('yonghuzhanghao') &&
        context?.$toolUtil.storageGet('sessionTable') != 'users'
      ) {
        form.value.yonghuzhanghao = json.yonghuzhanghao
        disabledForm.value.yonghuzhanghao = true
      }
      if (
        json.hasOwnProperty('yonghuxingming') &&
        context?.$toolUtil.storageGet('sessionTable') != 'users'
      ) {
        form.value.yonghuxingming = json.yonghuxingming
        disabledForm.value.yonghuxingming = true
      }
      if (
        context?.$toolUtil.storageGet('sessionTable') != 'users' &&
        !context?.$toolUtil.storageGet('isAdmin')
      ) {
        disabledForm.value.shuliang = true
      }
    })
  fankuileixingLists.value = '投诉,建议,表扬,问题报修'.split(',')
}
//初始化
//声明父级调用
defineExpose({
  init,
})
//关闭
const closeClick = () => {
  formVisible.value = false
}
//富文本
const editorChange = (e, name) => {
  form.value[name] = e
}
//提交
const save = async () => {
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
            crossUserId = user.value.id
            crossRefId = objcross['id']
            crossOptNum = crossColumnName.value
              .replace(/\[/, '')
              .replace(/\]/, '')
          }
        }
      }
      if (crossUserId && crossRefId) {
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
                  emit('formModelChange')
                  context?.$toolUtil.message(`操作成功`, 'success')
                  formVisible.value = false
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
            emit('formModelChange')
            context?.$toolUtil.message(`操作成功`, 'success')
            formVisible.value = false
          })
      }
    } else {
      context.$message.error('请完善信息')
    }
  })
}
//修改跨表数据
const changeCrossData = async (row, key) => {
  if (type.value == 'cross') {
    let data = row
    if (key) {
      //如果有指定key，则只更新key属性
      data = {
        id: row.id,
      }
      data[key] = row[key]
    }
    await context
      ?.$http({
        url: `${crossTable.value}/update`,
        method: 'post',
        data: data,
      })
      .then((res) => {})
  }
}
</script>
<style lang="scss" scoped></style>
