<template>
    <div class="login_view">
<div class="form" style="z-index: 1;">
    <div class="form2">
    <div class="logo"></div>
    <div class="projectName">{{projectName}}</div>
    <div class="tip"></div>
				<div class="form-item userName" v-if="loginType==1">
					<div class="label">
						账号：
					</div>
					<el-input class="item-input" v-model="loginForm.username" placeholder="请输入账号" name="username" />
				</div>

				<div class="form-item password" v-if="loginType==1">
					<div class="label">
						密码：
					</div>
					<el-input class="item-input" v-model="loginForm.password" type="password" show-password placeholder="请输入密码" @keydown.enter.native="handleLogin"  />
				</div>


				<div class="form-item roles" v-if="userList.length>1">
				  <el-radio class="role" v-for="(item,index) in userList" :key="index" v-model="loginForm.role"
					:label="item.roleName">{{item.roleName}}</el-radio>
				</div>

				<el-button class="login" v-if="loginType==1" @click="handleLogin">登录</el-button>


                    <el-button class="register" @click="handleRegister('yonghu')">注册用户</el-button>

    <div class="forget-row">

    </div>
    <div class="card-decoration-1 bg-cream"></div>
    <div class="card-decoration-2 bg-mauve"></div>
</div>
</div>
<div class="circle1"></div>
<div class="circle2"></div>
    </div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		nextTick,
		onMounted,
	} from "vue";
	import {
		useStore
	} from 'vuex';
	const store = useStore()
    const projectName = ref(`基于Spring Boot的校园商户意见反馈系统的设计与实现`)
	import menu from '@/utils/menu'
	const userList = ref([])
	const menus = ref([])
	const loginForm = ref({
		role: '',
		username: '',
		password: ''
	})
	const tableName = ref('')
	const loginType = ref(1)
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	//注册
    const handleRegister = (tableName) => {
    	context?.$router.push(`/${tableName}Register`)
    }
	const handleLogin = () => {
		if (!loginForm.value.username) {
			context?.$toolUtil.message('请输入用户名', 'error')
			return;
		}
		if (!loginForm.value.password) {
			context?.$toolUtil.message('请输入密码', 'error')
			return;
		}
		if (userList.value.length > 1) {
			if (!loginForm.value.role) {
				context?.$toolUtil.message('请选择角色', 'error')
				verifySlider.reset()
				return;
			}
			for (let i = 0; i < menus.value.length; i++) {
				if (menus.value[i].roleName == loginForm.value.role) {
					tableName.value = menus.value[i].pathName||menus.value[i].tableName;
				}
			}
		} else {
			tableName.value = userList.value[0].pathName||userList.value[0].tableName;
			loginForm.value.role = userList.value[0].roleName;
		}
		login()
	}
	const login = () => {
		context?.$http({
			url: `${tableName.value}/login?username=${loginForm.value.username}&password=${loginForm.value.password}`,
			method: 'post'
		}).then(res => {
			context?.$toolUtil.storageSet("frontToken", res.data.token);
			context?.$toolUtil.storageSet("frontRole", loginForm.value.role);
			context?.$toolUtil.storageSet("frontSessionTable", tableName.value);
			store.dispatch('user/getSession')
			let path = context?.$toolUtil.storageGet('toPath')
			if (path && path!='/login') {
				context?.$router.replace(path)
				context?.$toolUtil.storageRemove('toPath')
				return
			}
			context?.$router.replace(`/index/${tableName.value}Center`)
		},err=>{
		})
	}
	//获取菜单
	const getMenu= async ()=> {
		let arr = menu.list()
		if(!arr){
			let res = await context?.$http.get("menu/list")
			context?.$toolUtil.storageSet("menus", res.data.data.list[0].menujson);
			arr = JSON.parse(res.data.data.list[0].menujson)
		}
		menus.value = arr
		for (let i = 0; i < menus.value.length; i++) {
			if (menus.value[i].hasFrontLogin=='是') {
				userList.value.push(menus.value[i])
			}
		}
    }
	//初始化
	const init = async () => {
		await getMenu();
		loginForm.value.role = userList.value[0].roleName
	}
	onMounted(()=>{
		init()

	})
</script>

<style lang="scss">
	.login_view {
        background-image: url("http://localhost:8080/campusMerchantsFeedback/file/8f33441e9e56443abe8355fd656234b1.jpg")!important;
	}
.login_view {
    background:url(http://localhost:8080/campusMerchantsFeedback/file/8f33441e9e56443abe8355fd656234b1.jpg) no-repeat center top / 100% 100%;
    min-height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    position: relative;
    overflow: hidden;
}

.login_view .form {
    background: rgba(255,255,255,.95);
    width: 660px;
    margin: 0 3% 0 auto;
    padding: 0;
    border-radius: 10px;
    display: flex;
    flex-wrap: wrap;
    justify-content: center;
    overflow: hidden;
    box-shadow: none;
    font-size: 16px;
}
.login_view .form2 {
    width: 100%;
    background: rgba(255,255,255,0);
    padding: 20px 40px;
    border: 0px solid #DDA0DD;
    position: relative;
    text-align: center;
}

.login_view .projectName {
    font-size: 24px;
    color: #333;
    font-weight: 700;
    width: 100%;
    text-align: center;
    margin: 20px auto 30px;
    text-shadow: 0px 0px 0px rgba(0, 0, 0, 0.3);
    padding: 0 0 20px;
    border-bottom: 2px dashed var(--theme);
}

.login_view .tip {
    font-size: 16px;
    width: 100%;
    text-align: center;
    margin-top: 10px;
    color: #6b7280;
}

.login_view .form-item {
    width: 100%;
    display: flex;
    align-items: center;
    margin-top: 20px;
    background: #F8F8F8 !important;
    padding: 0;
    border: 0px solid #d1d5db;
    border-radius: 0px;
}

.login_view .form-item .item-input{
    flex:1;
    font-size: inherit;
}

.login_view .el-input__wrapper {
    border: none;
    outline: none;
    box-shadow: none!important;
    padding: 0;
    background: none!important;
}

.login_view .form-item .el-input__inner {
    background:none;
    height: var(--input-height);
    line-height: var(--input-height);
    padding: 0 10px;
    border-radius: 6px;
    font-size: inherit;
    border: 1px solid #d1d5db;
    border-image: linear-gradient(90deg, rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 0), rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 1), rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 0)) 1 1;

}
.login_view .form-item .el-input__inner:focus {
    border: 1px solid #a7b5ca;
    border-image: linear-gradient(90deg, rgba(30.464601181447506, 247.51543521881104, 255, 0), rgba(30.464601181447506, 247.51543521881104, 255, 0), rgba(30.464601181447506, 247.51543521881104, 255, 1), rgba(30.464601181447506, 247.51543521881104, 255, 0), rgba(30.464601181447506, 247.51543521881104, 255, 0)) 1 1;

}
.login_view .form-item .el-select{
    flex: 1;
}
.login_view .form-item .el-select .el-select__wrapper{
    background: none;
    height: var(--input-height);
    line-height:var(--input-height);
    box-shadow:none;
    border: 1px solid #d1d5db;
    padding: 0 10px;
    border-radius: 6px;
    font-size: inherit;
    border-image: linear-gradient(90deg, rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 0), rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 1), rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 0)) 1 1;

}
.login_view .form-item .el-select .el-select__wrapper.is-focused {
    border: 1px solid #a7b5ca;
    border-image: linear-gradient(90deg, rgba(30.464601181447506, 247.51543521881104, 255, 0), rgba(30.464601181447506, 247.51543521881104, 255, 0), rgba(30.464601181447506, 247.51543521881104, 255, 1), rgba(30.464601181447506, 247.51543521881104, 255, 0), rgba(30.464601181447506, 247.51543521881104, 255, 0)) 1 1;

}
.el-select-dropdown__item.is-selected{
    color: var(--theme);
}

.login_view .label {
    background: none;
    color: #333;
    font-size: inherit;
    padding: 0 10px;
    white-space: nowrap;
    width: 130px;
    text-align: right;
}
.login_view .label .el-icon{
    font-size:18px;
    top: 4px;
}
.el-input .el-input__password {
    margin-right: 10px;
}


.login_view .code-info {
    width: 120px;
    background: #fffacd;
    flex-shrink: 0;
    display: flex;
    justify-content: space-around;
    font-size: 20px;
    border-radius: 10px;
    border: 0px solid var(--theme);
    height: var(--input-height);
    line-height: var(--input-height);
    margin:0 3px 0 0;
}

.login_view .form-item.code {
    position: relative;
}
.login_view .form-item.code .item-input{
    flex:1
}

.login_view .form-item.roles {
    position: relative;
    background: none;
    display: flex;
    gap: 0px;
    padding: 0 0 0 130px;
    height: 50px;
    line-height: 50px;
    border: 1px solid #d1d5db;
    border-image: linear-gradient(90deg, rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 0), rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 1), rgba(229.19643580913544, 229.19643580913544, 229.19643580913544, 0)) 1 1;

}

.login_view .el-radio.role {
    background: none;
    border: 0px solid #eee;
    padding: 10px;
    flex: 1;
    margin-right: 0;
    border-radius: 8px;
}
.el-radio__input.is-checked+.el-radio__label {
    color: var(--theme);
}
.el-radio__input.is-checked .el-radio__inner {
    background: var(--theme);
    border-color: var(--theme);
}

.login_view .el-radio .el-radio__label{
    font-size: 16px; 
}

.login_view .login {
    width: 100%;
    margin-top: 20px;
    height: 50px;
    background: var(--theme);
    border: none;
    color: #fff;
    font-size: 18px;
    border-radius: 0px;
    margin: 20px 20px 0 0;
    min-width: 100px;
}
.login_view .face{
    width: auto;
    height: 50px;
    line-height: 50px;
    background: #ADD8E6;
    border: none;
    color: #fff;
    font-size: 18px;
    text-align: center;
    margin-left: 0;
    border-radius: 8px;
    margin: 20px 20px 0 0;
}

.login_view .register-row{
    width: auto;
    display: inline-flex;
    flex-wrap: wrap;
    justify-content: center;
}

.login_view .register {
    background: #fff;
    border: none;
    font-size: 16px;
    border:1px solid var(--theme50);
    display: inlien-block;
    height: 50px;
    line-height: 50px;
    padding: 0 10px;
    border-radius: 8px;
    color:var(--theme);
    min-width: 100px;
    margin: 20px 20px 0 0;
}

.login_view .register:hover{
    opacity: 0.8;
}
.login_view .forget-row {
    width: 100%;
    display: flex;
    justify-content: center;
    margin-top: 20px;
    background: #AFE6E8;
}

.login_view .forget {
    background: none;
    border: 0;
    font-size: 16px;   
    color: #333;
    height: 50px;
    line-height: 50px;
}
.login_view .forget:hover{
    color:var(--theme);
}

.login_view .logo {
    background: url(http://localhost:8080/campusMerchantsFeedback/file/889d208e5ddd4107bce6600713cdf6d1.webp);
    background-size: 100% 100%;
    width: 80px;
    height: 80px;
    animation: float 3s ease-in-out infinite;
    display: none;
}


</style>