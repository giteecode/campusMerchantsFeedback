<template>
    <div class="forget_view">
<div class="form" style="z-index: 1;">
    <div class="pageTitle">{{pageTitle}}</div>
				<div class="tab_view">
					<div class="tab" :class="pageType==1?'tab_active':''">输入账号</div>
					<div class="tab" :class="pageType==2?'tab_active tab_active1':''"> 输入密保</div>
					<div class="tab" :class="pageType==3?'tab_active tab_active1 tab_active2':''">重置密码</div>
				</div>

            <div class="form-box">
            </div>

					<el-button v-if="pageType==1" class="get_btn" @click="getSecurity">获取密保</el-button>
					<el-button v-if="pageType==2" class="valid_btn" @click="validateSecurity">确认密保</el-button>
					<el-button v-if="pageType==3" class="update_btn" @click="updatePassword">重置密码</el-button>

    <div class="back" @click="close">已有账号，直接登录</div>
    <div class="form-circle1"></div>
    <div class="form-circle2"></div>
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
		computed,
	} from 'vue';
    import { useRoute } from 'vue-router'
    const route = useRoute()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const projectName = context.$project.projectName
    onMounted(()=>{
	})
	const pageType = ref(1)
	const pageTitle = computed(()=>{
		return pageType.value==1?'输入账号':pageType.value==2?'输入密保':'重置密码'
	})
	const forgetForm = ref({})
	const userForm = ref({})
	//返回登录
	const close = () => {
		context?.$router.push({
			path: "/login"
		});
	}
</script>

<style lang="scss">
	.forget_view {
        background-image: url("http://localhost:8080/campusMerchantsFeedback/file/8f33441e9e56443abe8355fd656234b1.jpg")!important;
	}
.forget_view {
    background:url(http://localhost:8080/campusMerchantsFeedback/file/8f33441e9e56443abe8355fd656234b1.jpg) no-repeat center top / 100% 100%;
    min-height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    position: relative;
    overflow: hidden;
    padding: 50px;
}

.forget_view .form {
    background: rgba(255,255,255,.95);
    width: 600px;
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

.forget_view .pageTitle {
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
.forget_view .logo {
    background: url(http://localhost:8080/campusMerchantsFeedback/file/889d208e5ddd4107bce6600713cdf6d1.webp);
    background-size: 100% 100%;
    width: 80px;
    height: 80px;
    animation: float 3s ease-in-out infinite;
    margin: 0 auto;
    display: none;
}
 @keyframes float{
    0%,  100% {
        transform: translateY(0);
    }
     50% {
        transform: translateY(-10px);
    }
}


.forget_view .register_form {
    text-align: left;
    display: flex;
    flex-direction: column;
    gap: 20px;
    margin-top: 40px;
    padding: 0 40px;
}

.forget_view .list_item {
    width: 100%;
    display: flex;
    align-items: center;
    padding: 10px;
}

.forget_view .item_label {
    min-width: 100px;
    text-align: right;
}

.forget_view .register {
    background: var(--theme);
    border: none;
    color: #fff;
    width: 60%;
    margin-top: 30px;
    height: 40px;
    font-size: 18px;
}

.forget_view .back {
    width: 100%;
    margin: 20px auto;
    text-align: center;
}

.forget_view .tab {
    width: calc(33.3333%);
    padding: 16px 0px;
    box-sizing: border-box;
    text-align: center;
}
.forget_view .tab.tab_active {
    width: calc(33.3333%);
    padding: 16px 0px;
    box-sizing: border-box;
    text-align: center;
    clip-path: polygon(0% 0%, 92% 0%, 100% 50%, 92% 100%, 0px 100%, 8% 50%);
    background: var(--theme);
    color: rgb(255, 255, 255);
}
.forget_view .tab_view {
    width: 100%;
    display: flex;
    align-items: center;
    padding: 30px 0px;
    font-size: 16px;
}

.forget_view .pageTitle {
    font-size: 24px;
    font-weight: 700;
    width: 100%;
    text-align: center;
    margin-top: 20px;
}

.forget_view .el-input.list_inp {
    height: 40px;
    font-size: inherit;
}

.forget_view .list_item .list_inp .el-input__wrapper{
    background: none;
    box-shadow: none;
    padding: 0;
}
.forget_view .list_item .list_inp .el-input__inner {
    background: #fff;
    height: var(--input-height);
    line-height: var(--input-height);
    border: 1px solid #d1d5db;
    padding: 0 10px;
    border-radius:0px;
}
.forget_view .list_item .list_inp .el-input__inner:focus {
    border: 1px solid #d1d5db;
}

.forget_view .list_sel{
    font-size: inherit;    
}
.forget_view .list_item .el-select .el-select__wrapper{
    background: #fff;
    height: var(--input-height);
    line-height:var(--input-height);
    box-shadow:none;
    border: 1px solid #d1d5db;
    padding: 0 10px;
    border-radius: 0px;
    font-size: inherit;
}
.forget_view .list_item .el-select .el-select__wrapper:focus {
    border: 1px solid #d1d5db;
}
.el-select-dropdown__item.is-selected {
    color: var(--theme);
}

.forget_view button.el-button {
    width: 100%;
    background: var(--theme);
    font-size: 16px;
    color: #fff;
    width: 100%;
    border: none;
    height: 50px;
    margin-top: 30px;
    border-radius: 0px;
}

</style>