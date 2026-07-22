<template>
    <div class="home_box">


			<!-- 店铺信息首页展示 -->
            <div class="homeList_view">
<div class="tableName"><span>店铺信息展示</span></div>
<div class="list">
    <div v-for="(item,index) in dianpuxinxiHomeList" @click="detailClick('dianpuxinxi',item.id)" class="item" style="cursor: pointer;">
        <img v-if="item.imgUrls" :src="item.imgUrls[0]" alt="">
        <div class="content">

<div class="title">{{item.dianpumingcheng}}</div>

            <div class="num-row">



            </div>
        </div>
    </div>
</div>
<div class="more" @click="moreClick('dianpuxinxi')" style="cursor: pointer;"><span>查看更多</span></div>
            </div>






    </div>
</template>

<script setup>
	import {
		ref,
        computed,
		getCurrentInstance
	} from 'vue';
    const moment = window.moment
	import {
		useRouter
	} from 'vue-router';
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
    const baseUrl = ref(context.$config.url)
	//店铺信息首页展示
	const dianpuxinxiCategorys = ref([])
	const dianpuxinxi_index = ref(-1)
	const getdianpuxinxiCategorys = () => {
		context?.$http({
			url: 'option/dianpuleixing/dianpuleixing',
			method: 'get',
		}).then(res => {
			dianpuxinxiCategorys.value = res.data.data
            dianpuxinxiCategorys.value = dianpuxinxiCategorys.value.splice(0,6)
		})
	}
	getdianpuxinxiCategorys()
	const dianpuxinxiCategoryChange = (index)=>{
		dianpuxinxi_index.value = index
		getdianpuxinxiHomeList()
	}
	const dianpuxinxiHomeList = ref([])
	const getdianpuxinxiHomeList = () => {
		let params = {
			page: 1,
			limit: 9,
            sort:'id',
            order:'desc',
		}
		if(dianpuxinxi_index.value>=0){
            params.dianpuleixing = dianpuxinxiCategorys.value[dianpuxinxi_index.value]
		}
		context?.$http({
			url: 'dianpuxinxi/list',
			method: 'get',
			params: params
		}).then(res => {
			dianpuxinxiHomeList.value = res.data.data.list
			dianpuxinxiHomeList.value.forEach(item=>{
				if(item.dianputupian!=null){
					item.imgUrls = item.dianputupian.split(',').map(item=>(isHttp(item)?'':context.$config.url)+item)
				}else{
                    item.imgUrls = []
                }
			})
		})
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		//店铺信息首页展示
		getdianpuxinxiHomeList()
	}
	init()
</script>

<style lang="scss">
.home_box {
    width: 100%;
    margin: 40px auto 0;
    padding: 0 10%;
}
.homeList_view {
    width: 100%;
    background: #fff;
    margin: 40px auto;
    padding: 20px;
    position: relative;
    order:16;
}
.homeList_view .tableName {
    text-align: left;
    letter-spacing: 1px;
}
.homeList_view .tableName span{
    background: url(http://localhost:8080/campusMerchantsFeedback/file/c7917f9c082e429fbbd5682c4adea103.png) no-repeat left center / auto 100%;
    padding:0 0 0 50px;
    font-size: 34px;
    font-weight: 600;
    height: 45px;
    line-height: 45px;
}

.homeList_view .list {
    width: calc(100% + 20px);
    display: flex;
    flex-wrap: wrap;
    margin: 30px 0 0 -10px;
}

.homeList_view .list .item {
    width: calc(16.66% - 20px);
    margin: 0 10px 20px;
    overflow: hidden;
    background: #f5f5f5;
    padding: 20px;
}
.homeList_view .list .item:nth-child(7), .homeList_view .list .item:nth-child(8),.homeList_view .list .item:nth-child(9){
    width: calc(33.33% - 20px);
    margin: 0 10px 20px;
    overflow: hidden;
    background: #f5f5f5;
    padding: 20px;
    display: flex;
    justify-content: space-between;
}
.homeList_view .item:nth-child(7) img,.homeList_view .item:nth-child(8) img,.homeList_view .item:nth-child(9) img{
    width: calc(50% - 10px);
    height: 200px;
    object-fit: cover;
}
.homeList_view .item:nth-child(7) .content,.homeList_view .item:nth-child(8) .content,.homeList_view .item:nth-child(9) .content{
    width: calc(50% - 10px);
    height: 100%;
    object-fit: cover;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    align-content: center;
}

.homeList_view .item img {
    width: 100%;
    height: 100px;
    object-fit: cover;
}

.homeList_view .thumbsupnum,.homeList_view  .storeupnum,.homeList_view .clicknum {
    display: flex;
    align-items: center;
    gap: 6px;
}

.homeList_view .categoryList .item {
    background: #f0f0f0;
    padding: 10px 20px;
    text-align: center;
    min-width: 100px;
}

.homeList_view .el-carousel {
    height: 100%;
}

.homeList_view .el-carousel img {
    height: 100%;
}

.homeList_view .el-carousel__container {
    height: 100%;
}

.homeList_view .content {
    width: 100%;
    padding: 0px;
    display: flex;
    flex-wrap: wrap;
}
.homeList_view .content .title{
    width: 100%;  
}
.homeList_view .price {
    width: 100%;
    text-align: left;
    color: #b4102c;
    font-weight: 600;
    line-height: 1.5;
    margin: 5px 0 0 0;
    order: 5;
}
.homeList_view .price .number {
    font-size: 16px;
}


.homeList_view .num-row {
    display: flex;
    flex-wrap: wrap;
    margin-top: 10px;
    order:8;
}

.homeList_view .thumbsupnum {
    color: #ff3d00;
    margin-right: 10px;
}

.homeList_view .storeupnum {
    color: #ff8400;
    margin-right: 10px;
}

.homeList_view .clicknum {
    color: #ff0015;
    margin-right: 10px;
}

.homeList_view .more {
    width: auto;
    position: absolute;
    top:20px;
    right:20px;
}
.homeList_view .more span{
    display: block;
    background: var(--theme);
    font-size: 16px;
    color: #fff;
    width: 160px;
    height: 40px;
    line-height: 40px;
    text-align: center;
    border-radius: 30px;
}

</style>