<template>
	<div class="home_view">
<div class="projectTitle">欢迎使用 {{projectName}}</div>

		<div class="countList">
			<el-collapse-transition v-if="btnAuth('yonghu','首页总数')">
				<el-card v-show="countTypeList.closeyonghuCountType" class="count-item">
					<template #header>
						<div class="card_head_title">
							用户
						</div>
						<div class="card_head_right">
							<el-icon @click="countTypeClick('hiddenyonghuCountType')" class="showIcons"
								:class="countTypeList.hiddenyonghuCountType?'showIcons1':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="countTypeClick('closeyonghuCountType')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenyonghuCountType">
							<div class="count_title"><span>用户总数</span></div>
							<div class="count_num"><countTo :startVal="0" :endVal="yonghuCount" :duration="1000"></countTo></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yijianfankui','首页总数')">
				<el-card v-show="countTypeList.closeyijianfankuiCountType" class="count-item">
					<template #header>
						<div class="card_head_title">
							意见反馈
						</div>
						<div class="card_head_right">
							<el-icon @click="countTypeClick('hiddenyijianfankuiCountType')" class="showIcons"
								:class="countTypeList.hiddenyijianfankuiCountType?'showIcons1':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="countTypeClick('closeyijianfankuiCountType')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenyijianfankuiCountType">
							<div class="count_title"><span>意见反馈总数</span></div>
							<div class="count_num"><countTo :startVal="0" :endVal="yijianfankuiCount" :duration="1000"></countTo></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('wanchengchuli','首页总数')">
				<el-card v-show="countTypeList.closewanchengchuliCountType" class="count-item">
					<template #header>
						<div class="card_head_title">
							完成处理
						</div>
						<div class="card_head_right">
							<el-icon @click="countTypeClick('hiddenwanchengchuliCountType')" class="showIcons"
								:class="countTypeList.hiddenwanchengchuliCountType?'showIcons1':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="countTypeClick('closewanchengchuliCountType')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenwanchengchuliCountType">
							<div class="count_title"><span>完成处理总数</span></div>
							<div class="count_num"><countTo :startVal="0" :endVal="wanchengchuliCount" :duration="1000"></countTo></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('fankuijubao','首页总数')">
				<el-card v-show="countTypeList.closefankuijubaoCountType" class="count-item">
					<template #header>
						<div class="card_head_title">
							反馈举报
						</div>
						<div class="card_head_right">
							<el-icon @click="countTypeClick('hiddenfankuijubaoCountType')" class="showIcons"
								:class="countTypeList.hiddenfankuijubaoCountType?'showIcons1':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="countTypeClick('closefankuijubaoCountType')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenfankuijubaoCountType">
							<div class="count_title"><span>反馈举报总数</span></div>
							<div class="count_num"><countTo :startVal="0" :endVal="fankuijubaoCount" :duration="1000"></countTo></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>

		<div class="chartList">
			<el-collapse-transition v-if="btnAuth('yijianfankui','首页统计')">
				<el-card v-show="cardTypeList.closeyijianfankuiChartType1" class="chart-item">
					<template #header>
						<div class="card_head_title">
							意见反馈
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenyijianfankuiChartType1')" class="showIcons"
									 :class="cardTypeList.hiddenyijianfankuiChartType1?'showIcons1':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closeyijianfankuiChartType1')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyijianfankuiChartType1">
							<div class="chart-title"><span>反馈类型统计</span></div>
							<div id="yijianfankuifankuileixingEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yijianfankui','首页统计')">
				<el-card v-show="cardTypeList.closeyijianfankuiChartType2" class="chart-item">
					<template #header>
						<div class="card_head_title">
							意见反馈
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenyijianfankuiChartType2')" class="showIcons"
									 :class="cardTypeList.hiddenyijianfankuiChartType2?'showIcons2':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closeyijianfankuiChartType2')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyijianfankuiChartType2">
							<div class="chart-title"><span>热门问题</span></div>
							<div id="yijianfankuifankuibiaotiEchart2" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yijianfankui','首页统计')">
				<el-card v-show="cardTypeList.closeyijianfankuiChartType3" class="chart-item">
					<template #header>
						<div class="card_head_title">
							意见反馈
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenyijianfankuiChartType3')" class="showIcons"
									 :class="cardTypeList.hiddenyijianfankuiChartType3?'showIcons3':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closeyijianfankuiChartType3')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyijianfankuiChartType3">
							<div class="chart-title"><span>月反馈量统计</span></div>
							<div id="yijianfankuishuliangEchart3" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yijianfankui','首页统计')">
				<el-card v-show="cardTypeList.closeyijianfankuiChartType4" class="chart-item">
					<template #header>
						<div class="card_head_title">
							意见反馈
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenyijianfankuiChartType4')" class="showIcons"
									 :class="cardTypeList.hiddenyijianfankuiChartType4?'showIcons4':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closeyijianfankuiChartType4')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyijianfankuiChartType4">
							<div class="chart-title"><span>店铺反馈量统计</span></div>
							<div id="yijianfankuishuliangEchart4" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('wanchengchuli','首页统计')">
				<el-card v-show="cardTypeList.closewanchengchuliChartType1" class="chart-item">
					<template #header>
						<div class="card_head_title">
							完成处理
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenwanchengchuliChartType1')" class="showIcons"
									 :class="cardTypeList.hiddenwanchengchuliChartType1?'showIcons1':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closewanchengchuliChartType1')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenwanchengchuliChartType1">
							<div class="chart-title"><span>反馈处理量统计</span></div>
							<div id="wanchengchulishuliangEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('wanchengchuli','首页统计')">
				<el-card v-show="cardTypeList.closewanchengchuliChartType2" class="chart-item">
					<template #header>
						<div class="card_head_title">
							完成处理
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenwanchengchuliChartType2')" class="showIcons"
									 :class="cardTypeList.hiddenwanchengchuliChartType2?'showIcons2':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closewanchengchuliChartType2')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenwanchengchuliChartType2">
							<div class="chart-title"><span>商家评分统计</span></div>
							<div id="wanchengchuliscoreEchart2" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('wanchengchuli','首页统计')">
				<el-card v-show="cardTypeList.closewanchengchuliChartType3" class="chart-item">
					<template #header>
						<div class="card_head_title">
							完成处理
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenwanchengchuliChartType3')" class="showIcons"
									 :class="cardTypeList.hiddenwanchengchuliChartType3?'showIcons3':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closewanchengchuliChartType3')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenwanchengchuliChartType3">
							<div class="chart-title"><span>反馈月处理量统计</span></div>
							<div id="wanchengchulishuliangEchart3" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('fankuijubao','首页统计')">
				<el-card v-show="cardTypeList.closefankuijubaoChartType1" class="chart-item">
					<template #header>
						<div class="card_head_title">
							反馈举报
						</div>
						<div class="card_head_right">
							<el-icon @click="cardTypeClick('hiddenfankuijubaoChartType1')" class="showIcons"
									 :class="cardTypeList.hiddenfankuijubaoChartType1?'showIcons1':''">
								<ArrowUpBold />
							</el-icon>
							<el-icon @click="cardTypeClick('closefankuijubaoChartType1')" class="closeIcons">
								<CloseBold />
							</el-icon>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenfankuijubaoChartType1">
							<div class="chart-title"><span>用户举报量统计</span></div>
							<div id="fankuijubaoshuliangEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>

<div class="row3">


</div>

	</div>
</template>

<script setup>
	import {
		inject,
		nextTick,
		ref,
		getCurrentInstance,
		computed,
		onMounted,
	} from 'vue';
	import {
		useStore
	} from 'vuex';
	const moment = window.moment
	const store = useStore()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const projectName = context.$project.projectName
	const user = computed(()=>store.getters['user/session'])
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	import countTo from '@/components/count-to/vue-countTo.vue';
	const countTypeList = ref({
	})
	const getCountList=()=>{
		countTypeList.value.closeyonghuCountType = true
		countTypeList.value.hiddenyonghuCountType = true
		if(btnAuth('yonghu','首页总数')){
			getyonghuCount()
		}
		countTypeList.value.closeyijianfankuiCountType = true
		countTypeList.value.hiddenyijianfankuiCountType = true
		if(btnAuth('yijianfankui','首页总数')){
			getyijianfankuiCount()
		}
		countTypeList.value.closewanchengchuliCountType = true
		countTypeList.value.hiddenwanchengchuliCountType = true
		if(btnAuth('wanchengchuli','首页总数')){
			getwanchengchuliCount()
		}
		countTypeList.value.closefankuijubaoCountType = true
		countTypeList.value.hiddenfankuijubaoCountType = true
		if(btnAuth('fankuijubao','首页总数')){
			getfankuijubaoCount()
		}
	}
	const yonghuCount = ref(0)
	const getyonghuCount = () => {
		context?.$http({
			url:'yonghu/count',
			method: 'get'
		}).then(res=>{
			yonghuCount.value = res.data.data
		})
	}
	const yijianfankuiCount = ref(0)
	const getyijianfankuiCount = () => {
		context?.$http({
			url:'yijianfankui/count',
			method: 'get'
		}).then(res=>{
			yijianfankuiCount.value = res.data.data
		})
	}
	const wanchengchuliCount = ref(0)
	const getwanchengchuliCount = () => {
		context?.$http({
			url:'wanchengchuli/count',
			method: 'get'
		}).then(res=>{
			wanchengchuliCount.value = res.data.data
		})
	}
	const fankuijubaoCount = ref(0)
	const getfankuijubaoCount = () => {
		context?.$http({
			url:'fankuijubao/count',
			method: 'get'
		}).then(res=>{
			fankuijubaoCount.value = res.data.data
		})
	}
	const countTypeClick = (e) => {
		countTypeList.value[e] = !countTypeList.value[e]
	}
	//获取总数
	getCountList()
	const cardTypeClick = (e) =>{
		cardTypeList.value[e] = !cardTypeList.value[e]
		setTimeout(()=>{
			getChartList()
		},1000)
	}
	const cardTypeList = ref({
		closeyijianfankuiChartType1: true,
		hiddenyijianfankuiChartType1: true,
		closeyijianfankuiChartType2: true,
		hiddenyijianfankuiChartType2: true,
		closeyijianfankuiChartType3: true,
		hiddenyijianfankuiChartType3: true,
		closeyijianfankuiChartType4: true,
		hiddenyijianfankuiChartType4: true,
		closewanchengchuliChartType1: true,
		hiddenwanchengchuliChartType1: true,
		closewanchengchuliChartType2: true,
		hiddenwanchengchuliChartType2: true,
		closewanchengchuliChartType3: true,
		hiddenwanchengchuliChartType3: true,
		closefankuijubaoChartType1: true,
		hiddenfankuijubaoChartType1: true,
	})
	//判断是否有统计图筛选权限
	const changeStatQuery = (arr)=>{
		if(!arr){	//不传限制条件，默认都可见
			return true
		}
		let role = localStorage.getItem('role')
		for(let x in arr){
			if(arr[x] == role) {
				return true
			}
		}
		return false
	}
	import '@/assets/js/echarts-theme'
	const getyijianfankuiChart1 = () => {
		nextTick(async ()=>{
			var fankuileixingEchart1 = echarts.init(document.getElementById("yijianfankuifankuileixingEchart1"),'theme');
			let params = {}
			context?.$http({
				url: "yijianfankui/group/fankuileixing?order=desc",
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].fankuileixing);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].fankuileixing				    })
				}

				var option = {};
				option = {
    title:{
        show:false,
        text: '反馈类型统计',
        left: 'center'
    },
    legend: {
        orient: 'horizontal',
        type: 'scroll', // 启用滚动条
        left: 'center',
        padding:[20,0,0,0]
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c} ({d}%)'
    },
    series: [
        {
            left: '10%',
            type: 'pie',
            radius: '55%',
            center: ['50%', '60%'],
            data: dataList.slice(0,12), 
            emphasis: {
                itemStyle: {
                  shadowBlur: 10,
                  shadowOffsetX: 0,
                  shadowColor: 'rgba(0, 0, 0, 0.5)'
                }
            }
        }
    ]
}
				fankuileixingEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				fankuileixingEchart1.setOption(option);
				//根据窗口的大小变动图表
				fankuileixingEchart1.resize();
			})
		})
	}
	const getyijianfankuiChart2 = () => {
		nextTick(async ()=>{
			var fankuibiaotiEchart2 = echarts.init(document.getElementById("yijianfankuifankuibiaotiEchart2"),'theme');
			let params = {}
			context?.$http({
				url: "wordCloud/yijianfankui/fankuibiaoti",
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].fankuibiaoti);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].fankuibiaoti				    })
				}

				var option = {};
				option = {
    "tooltip": {
        "show": false
    },
    "backgroundColor": "transparent",
    "series": [
        {
            "sizeRange": [12,32],
            "layoutAnimation": true,
            "shape": "circle",
            "keepAspect": false,  //是否保持长宽比
            "type": "wordCloud",
            "rotationRange": [-45,45],
            "gridSize": 1,  //词间距
            "shrinkToFit": false, //超出画布时是否缩小
            "top": "center",
            "left": "center",
            "width": "80%",
            "emphasis": {
                "focus": "self",
                "textStyle": {
                    "textShadowColor": "#333",
                    "textShadowBlur": 0
                }
            },
            "drawOutOfBound": false,  //是否运行超出画布
            "rotationStep": 45, //旋转步长
            "textStyle": {
                "fontWeight": 600,
                "color": function () {  //可以随机取色，也可以通过颜色数组随机取值进行取色
                  // 生成随机十六进制颜色
                  const colors = ['0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'];
                  let color = '#';
                  for (let i = 0; i < 6; i++) {
                    color += colors[Math.floor(Math.random() * 16)];
                  }
                  return color;
                }
            },
            "height": "100%",
        }
    ]
}
				option.series[0].data = dataList
				let img = new Image()
				img.src = 'data:image/png;base64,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'
				img.onload = ()=>{
					option.series[0].maskImage = img
					fankuibiaotiEchart2.clear()
					// 使用刚指定的配置项和数据显示图表。
					fankuibiaotiEchart2.setOption(option);
					//根据窗口的大小变动图表
					fankuibiaotiEchart2.resize();
				}
			})
		})
	}
	const getyijianfankuiChart3 = () => {
		nextTick(async ()=>{
			var shuliangEchart3 = echarts.init(document.getElementById("yijianfankuishuliangEchart3"),'theme');
			let params = {}
			context?.$http({
				url: `yijianfankui/value/fankuishijian/shuliang/月`,
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].fankuishijian);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].fankuishijian				    })
				}

				var option = {};
				option = {
    title: {
        show:false,
        text: '月反馈量统计',
        left: 'center'
    },
    grid:{
        containLabel:true
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis.slice(0,12), 
        type: 'category',
        axisLabel: {
        "interval": 0,
        "rotate": 30,
        "width": 120,
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    series:{
        data: yAxis.slice(0,12), 
        type: 'line'
    }
}
				shuliangEchart3.clear()
				// 使用刚指定的配置项和数据显示图表。
				shuliangEchart3.setOption(option);
				//根据窗口的大小变动图表
				shuliangEchart3.resize();
			})
		})
	}
	const getyijianfankuiChart4 = () => {
		nextTick(async ()=>{
			var shuliangEchart4 = echarts.init(document.getElementById("yijianfankuishuliangEchart4"),'theme');
			let params = {}
			context?.$http({
				url: `yijianfankui/value/dianpumingcheng/shuliang?order=desc`,
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].dianpumingcheng);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].dianpumingcheng				    })
				}

				var option = {};
				option = {
    title: {
        show:false,
        text: '店铺反馈量统计',
        left: 'center'
    },
    grid:{
        containLabel:true
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis.slice(0,12), 
        type: 'category',
        axisLabel: {
        "interval": 0,
        "rotate": 30,
        "width": 120,
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    series:{
        data: yAxis.slice(0,12), 
        type: 'bar',
        colorBy:'data',
        barWidth: 40
    }
}
				shuliangEchart4.clear()
				// 使用刚指定的配置项和数据显示图表。
				shuliangEchart4.setOption(option);
				//根据窗口的大小变动图表
				shuliangEchart4.resize();
			})
		})
	}
	const getwanchengchuliChart1 = () => {
		nextTick(async ()=>{
			var shuliangEchart1 = echarts.init(document.getElementById("wanchengchulishuliangEchart1"),'theme');
			let params = {}
			context?.$http({
				url: `wanchengchuli/value/dianpumingcheng/shuliang?order=desc`,
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].dianpumingcheng);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].dianpumingcheng				    })
				}

				var option = {};
				option = {
    title: {
        show:false,
        text: '反馈处理量统计',
        left: 'center'
    },
    grid:{
        containLabel:true
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis.slice(0,12), 
        type: 'category',
        axisLabel: {
        "interval": 0,
        "rotate": 30,
        "width": 120,
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    series:{
        data: yAxis.slice(0,12), 
        type: 'line'
    }
}
                Object.assign(option.series,{areaStyle: {}, smooth: true})
				shuliangEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				shuliangEchart1.setOption(option);
				//根据窗口的大小变动图表
				shuliangEchart1.resize();
			})
		})
	}
	const getwanchengchuliChart2 = () => {
		nextTick(async ()=>{
			var scoreEchart2 = echarts.init(document.getElementById("wanchengchuliscoreEchart2"),'theme');
			let params = {}
			context?.$http({
				url: `wanchengchuli/value/dianpumingcheng/score?order=desc`,
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].dianpumingcheng);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].dianpumingcheng				    })
				}

				var option = {};
				option = {
    title: {
        show:false,
        text: '商家评分统计',
        left: 'center'
    },
    grid:{
        containLabel:true
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis.slice(0,12), 
        type: 'category',
        axisLabel: {
        "interval": 0,
        "rotate": 30,
        "width": 120,
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    series:{
        data: yAxis.slice(0,12), 
        type: 'bar',
        colorBy:'data',
        barWidth: 40
    }
}
                let middle = option.xAxis
                option.xAxis = option.yAxis
                option.yAxis = middle
				scoreEchart2.clear()
				// 使用刚指定的配置项和数据显示图表。
				scoreEchart2.setOption(option);
				//根据窗口的大小变动图表
				scoreEchart2.resize();
			})
		})
	}
	const getwanchengchuliChart3 = () => {
		nextTick(async ()=>{
			var shuliangEchart3 = echarts.init(document.getElementById("wanchengchulishuliangEchart3"),'theme');
			let params = {}
			context?.$http({
				url: `wanchengchuli/value/wanchengshijian/shuliang/月`,
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].wanchengshijian);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].wanchengshijian				    })
				}

				var option = {};
				option = {
    title: {
        show:false,
        text: '反馈月处理量统计',
        left: 'center'
    },
    grid:{
        containLabel:true
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis.slice(0,12), 
        type: 'category',
        axisLabel: {
        "interval": 0,
        "rotate": 30,
        "width": 120,
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    series:{
        data: yAxis.slice(0,12), 
        type: 'bar',
        colorBy:'data',
        barWidth: 40
    }
}
				shuliangEchart3.clear()
				// 使用刚指定的配置项和数据显示图表。
				shuliangEchart3.setOption(option);
				//根据窗口的大小变动图表
				shuliangEchart3.resize();
			})
		})
	}
	const getfankuijubaoChart1 = () => {
		nextTick(async ()=>{
			var shuliangEchart1 = echarts.init(document.getElementById("fankuijubaoshuliangEchart1"),'theme');
			let params = {}
			if(params.conditionColumn) {
				params.conditionColumn += ';' + 'sfsh'
				params.conditionValue += ';' + '是'
			}else {
				params.conditionColumn = 'sfsh'
				params.conditionValue = '是'
			}
			context?.$http({
				url: `fankuijubao/value/yonghuxingming/shuliang?order=desc`,
				method: "get",
				params
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].yonghuxingming);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].yonghuxingming				    })
				}

				var option = {};
				option = {
    title: {
        show:false,
        text: '用户举报量统计',
        left: 'center'
    },
    grid:{
        containLabel:true
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis.slice(0,12), 
        type: 'category',
        axisLabel: {
        "interval": 0,
        "rotate": 30,
        "width": 120,
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    series:{
        data: yAxis.slice(0,12), 
        type: 'line'
    }
}
				shuliangEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				shuliangEchart1.setOption(option);
				//根据窗口的大小变动图表
				shuliangEchart1.resize();
			})
		})
	}
	const getChartList = () => {
		if(btnAuth('yijianfankui','首页统计')){
			getyijianfankuiChart1()
		}
		if(btnAuth('yijianfankui','首页统计')){
			getyijianfankuiChart2()
		}
		if(btnAuth('yijianfankui','首页统计')){
			getyijianfankuiChart3()
		}
		if(btnAuth('yijianfankui','首页统计')){
			getyijianfankuiChart4()
		}
		if(btnAuth('wanchengchuli','首页统计')){
			getwanchengchuliChart1()
		}
		if(btnAuth('wanchengchuli','首页统计')){
			getwanchengchuliChart2()
		}
		if(btnAuth('wanchengchuli','首页统计')){
			getwanchengchuliChart3()
		}
		if(btnAuth('fankuijubao','首页统计')){
			getfankuijubaoChart1()
		}
	}
	//获取统计图数据
	getChartList()
</script>
<style lang="scss" scoped>
	// 首页盒子
	.home_view {
        background-image: url("http://localhost:8080/campusMerchantsFeedback/file/efa8c4527e0d4b5fa31b9fa123463b16.webp")!important;
	}

	.showIcons {
		transition: transform 0.3s;
		margin-right: 10px;
	}

	.showIcons1 {
		transform: rotate(-180deg);
	}
</style>
<style>
.condition-box {
	display: flex;
	gap: 10px;
	justify-content: center;
}

.condition-box>* {
	max-width: 300px;
}
.home_view {
    padding: 30px;
    background: #fafafa !important;
}
/* 轮播图 */
.home_view .el-carousel{
    width: 100%;
    display: block;
    margin: 0 0 30px !important;
}
.home_view .el-carousel .el-carousel__container{
    height: 300px !important;
}
.home_view .el-carousel .el-carousel__container .el-carousel__item img{
    border-radius: 10px;
}

.home_view .projectTitle{
    font-size: 24px;
    color: #333;
    margin-bottom: 30px;
    text-align: center;
}

.home_view .countList {
    display: flex;
    flex-wrap: wrap;
    gap: 30px;
    margin: 0 0 30px;
}
.home_view .count-item {
    min-width: 16%;
    position: relative;
    border-radius: 14px;
    border:none;
    box-shadow:none;
    box-shadow: 0 2px 3px -1px rgba(0, 0, 0, 0.03), 0 2px 4px -1px rgba(0, 0, 0, 0.05);
    transition: transform 0.3s ease, box-shadow 0.3s ease;
    border-width: 0px;
    border-style: solid;
    border-color: #eee;
    padding: 0 0 0 60px;
}

.home_view .el-card__header {
    display: none;
}

.home_view .count_title {
    color: #999;
}

.home_view .count_num {
    font-size: 26px;
    font-weight: 700;
    line-height: 1.5;
}

.home_view .count-item:before {
    content:'';
    width: 48px;
    height: 48px;
    line-height: 48px;
    text-align: center;
    background-size:100% 100%;
    border-radius: 100%;
    padding: 0px;
    position: absolute;
    top: 30px;
    left: 20px;
    background-image: url(http://localhost:8080/campusMerchantsFeedback/file/ad45bfcb13364fa7b8da737057b37544.png);
}
.home_view .count-item:nth-child(4n+1):before{
    background: url(http://localhost:8080/campusMerchantsFeedback/file/c58bf847dba74e2692dd45f605836e09.png) no-repeat center center,#3472fe20;
}
.home_view .count-item:nth-child(4n+2):before{
    background: url(http://localhost:8080/campusMerchantsFeedback/file/7732734e8d8a45a3b8d380c38187f23f.png) no-repeat center center,#16a34a20;
}
.home_view .count-item:nth-child(4n+3):before{
    background: url(http://localhost:8080/campusMerchantsFeedback/file/5935e19d1b03400fafb4daa0576783fe.png) no-repeat center center / 30px,#9333ea20;
}
.home_view .count-item:nth-child(4n+4):before{
    background: url(http://localhost:8080/campusMerchantsFeedback/file/0c8f3adab0c842558afe60438f413933.png) no-repeat center center / 28px,#ea580c20;
}
.home_view .count-item:nth-child(4n+5):before{
    background: url(http://localhost:8080/campusMerchantsFeedback/file/45b59adbdd3d44caac61b8e449e7cd5d.png) no-repeat center center,#dc262620;
}
.home_view .count-item:nth-child(4n+6):before{
    background: url(http://localhost:8080/campusMerchantsFeedback/file/a802cc2af24d41278511ea6b6e94fefc.png) no-repeat center center,#ca8a0420;
}

.home_view {
    padding: 30px;
    background: #fef7db;
}

.home_view .chartList {
    display: flex;
    flex-wrap: wrap;
    gap: 30px;
    margin:0px;
}

.home_view .chartList .chart-item {
    flex: 1;
    min-width: 40%;
    background:#fff;
    border-radius: 16px;
    border: none !important;
    box-shadow: 0 2px 3px -1px rgba(0, 0, 0, 0.03), 0 2px 4px -1px rgba(0, 0, 0, 0.05) !important;
}
.home_view .chartList .chart-item .chart-title{
     font-size: 18px;
     color: #333;
     font-weight:500;
     margin-bottom: 10px;
}

.home_view .row3 {
    display: flex;
    margin-top: 30px;
    gap: 30px;
}
.home_view .el-carousel img {
    object-fit: cover;
}

.home_view .el-carousel {
    margin-bottom: 20px;
}

.home_newsDialog .newImg{
    text-align: center;
}
.home_newsDialog .newImg img{
    width: auto;
    height: auto;
    max-width: 100%;
    max-height: auto;
}

/* 后台首页新闻详情图片*/
.home_newsDialog .newImg{
    width: 100%;
    text-align: center;
    margin: 0 0 5px;
}
.home_newsDialog .newImg img{
    width: auto !important;
    height: auto !important;
    object-fit: contain !important;
    max-height: 400px !important;
    max-width: 100%;
}

.home-calendar{
    border: 0px solid #ddd;
    margin: 0px auto 0px;
    width: 48%;
    min-width: 480px;
    height: auto;
    background: #fff;
    border-radius: 16px;
    padding:20px;
    box-shadow: 0 2px 4px -1px rgba(0, 0, 0, 0.03), 0 2px 4px -1px rgba(0, 0, 0, 0.06); 
    flex:1;
    order:2;
}
.home-calendar .header{
    width: 100%;
    height: auto;
    background: none;
    padding: 5px 10px;
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
    border-radius: 6px;
    border-width: 0px 0px 0px;
    border-style: solid;
    border-color: rgba(126, 96, 16, 0.1);
}
.home-calendar .header .btn{
  cursor: pointer;
  border: 0px solid rgb(153, 153, 153);
  padding: 0px 0px 0px 12px;
  align-items: center;
  color: rgb(102, 102, 102);
  border-radius: 4px;
  display: flex;
  width: auto;
  font-size: inherit;
  justify-content: center;
  order: 2;
}
.home-calendar .header .title{
  padding: 0px 10px;
  font-size: 24px;
  align-items: center;
  justify-content: center;
  display: flex;
  color: rgb(51, 51, 51);
}
.home-calendar table{
  width: 100%;
  padding: 0px 0px 0px;
  height: auto;
  background: #fff;
}
.home-calendar tbody,.home-calendar thead{
  width: 100%;
}
.home-calendar tr{
  width: 100%;
  align-items: center;
  justify-content: center;
  display: flex;
}
.home-calendar th{
  align-items: center;
  flex: 1;
  display: flex;
  line-height: 60px;
  justify-content: center;
}
.home-calendar td{
  cursor: pointer;
  padding:16px 12px 16px;
  flex: 1;
  display: flex;
  justify-content: center;
  text-align: center;
}

.home-calendar .header .btn.lastYear,.home-calendar .header .btn.nextYear {
    display: none;
}

.home-calendar .btn.lastMonth {
    margin-left: auto;
}

.home-calendar:before {
    content: '系统日历';
    font-size: 20px;
    color: #333;
    line-height: 60px;
    display: none;
}

.home-calendar .header .btn .text {
    display: none;
}

.home-calendar .lastMonth .iconfont {
    transform: rotate(180deg);
}

.home-calendar .iconfont {
    font-size: 16px;
    background: none;
    border-radius: 50%;
}
/*节日*/
.home-calendar td.festival{
  padding: 10px 5px;
  background: var(--theme50);
  border-radius:6px;
}
.home-calendar td.festival .text .old{
    white-space: nowrap;
}
/*今天*/
.home-calendar table td.today{
    padding: 10px 5px;
    background:var(--theme);
    color: #fff;
    border-radius: 6px;
}

</style>