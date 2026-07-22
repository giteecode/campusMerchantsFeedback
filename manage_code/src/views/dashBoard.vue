<template>
<div class="board_view">
<div class="board-header">
    <div class="board-header-left">
    </div>
    <div class="board-projectName animate__animated animate__slideInDown">{{projectName}}</div>
    <div class="board-header-right">
        <div class="board-back" @click="backClick">管理界面</div>
    </div>
</div>
<div class="board-content">
    <div class="board-left">
    <div class="block block1">
        <div class="block-title"><span>反馈类型统计</span></div>
        <div class="chart" id="chart1"></div>
    </div>

    <div class="block block2">
        <div class="block-title"><span>热门问题</span></div>
        <div class="chart" id="chart2"></div>
    </div>

    <div class="block block3">
        <div class="block-title"><span>月反馈量统计</span></div>
        <div class="chart" id="chart3"></div>
    </div>

    </div>
    <div class="board-center">
        <div class="count-list">
            <div class="count-item">
                <div class="count-title"><span>用户总数</span></div>
                <div class="count-number"><countTo :startVal="0" :endVal="yonghuCount" :duration="1000"></countTo></div>
            </div>
            <div class="count-item">
                <div class="count-title"><span>意见反馈总数</span></div>
                <div class="count-number"><countTo :startVal="0" :endVal="yijianfankuiCount" :duration="1000"></countTo></div>
            </div>
            <div class="count-item">
                <div class="count-title"><span>完成处理总数</span></div>
                <div class="count-number"><countTo :startVal="0" :endVal="wanchengchuliCount" :duration="1000"></countTo></div>
            </div>
            <div class="count-item">
                <div class="count-title"><span>反馈举报总数</span></div>
                <div class="count-number"><countTo :startVal="0" :endVal="fankuijubaoCount" :duration="1000"></countTo></div>
            </div>
        </div>


        <div class="board-center-bottom">
    <div class="block block4">
        <div class="block-title"><span>店铺反馈量统计</span></div>
        <div class="chart" id="chart4"></div>
    </div>

    <div class="block block5">
        <div class="block-title"><span>用户举报量统计</span></div>
        <div class="chart" id="chart5"></div>
    </div>

        </div>
    </div>
    <div class="board-right">
    <div class="block block6">
        <div class="block-title"><span>反馈处理量统计</span></div>
        <div class="chart" id="chart6"></div>
    </div>


    <div class="block block7">
        <div class="block-title"><span>商家评分统计</span></div>
        <div class="chart" id="chart7"></div>
    </div>

    <div class="block block8">
        <div class="block-title"><span>反馈月处理量统计</span></div>
        <div class="chart" id="chart8"></div>
    </div>

    </div>
</div>

</div>
</template>
<script setup>
    import {
        inject,
        nextTick,
        ref,
        getCurrentInstance,
        onMounted,
        onUnmounted,
        computed
    } from 'vue';
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
    const moment = window.moment
    const context = getCurrentInstance()?.appContext.config.globalProperties;
    const projectName = context.$project.projectName
    const baseUrl = context.$config.url

    //时间
    const now = ref(new Date())
    const initDate = ()=>{
        const timer = setInterval(() => {
            now.value = new Date()
        }, 1000)
        onUnmounted(() => {
            clearInterval(timer)
        })
    }
    initDate()

    const backClick = ()=>{
        context?.$router.push('/')
    }
import countTo from '@/components/count-to/vue-countTo.vue';
	const yonghuCount = ref(0)
    //数量统计
	const getyonghuCount = () => {
		context.$http({
			url:'yonghu/count',
			method: 'get'
		}).then(res=>{
			yonghuCount.value = res.data.data
		})
	}
	const yijianfankuiCount = ref(0)
    //数量统计
	const getyijianfankuiCount = () => {
		context.$http({
			url:'yijianfankui/count',
			method: 'get'
		}).then(res=>{
			yijianfankuiCount.value = res.data.data
		})
	}
	const wanchengchuliCount = ref(0)
    //数量统计
	const getwanchengchuliCount = () => {
		context.$http({
			url:'wanchengchuli/count',
			method: 'get'
		}).then(res=>{
			wanchengchuliCount.value = res.data.data
		})
	}
	const fankuijubaoCount = ref(0)
    //数量统计
	const getfankuijubaoCount = () => {
		context.$http({
			url:'fankuijubao/count',
			method: 'get'
		}).then(res=>{
			fankuijubaoCount.value = res.data.data
		})
	}
    //判断是否有统计图筛选权限
    const changeStatQuery = (arr)=>{
        if(!arr){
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
    import '@/assets/js/echarts-theme1'
    //获取数据并渲染图表
    const getChart1 = () =>{
        nextTick(async ()=>{
            var fankuileixingEchart1 = echarts.init(document.getElementById("chart1"),'theme1');
			let params = {}
            context.$http({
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
                        name: res[i].fankuileixing                    })
                }
                var option = {};
                option = {
    title:{
        show: false,
        text: '反馈类型统计',
        left: 'center'
    },
    legend: {
        orient: 'vertical',
        left: 'left',
        itemWidth: 4,
        itemHeight: 4
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c} ({d}%)'
    },
    series: [
        {
            left: '20%',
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
    //获取数据并渲染图表
    const getChart2 = () =>{
        nextTick(async ()=>{
            var fankuibiaotiEchart2 = echarts.init(document.getElementById("chart2"),'theme1');
			let params = {}
            context.$http({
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
                        name: res[i].fankuibiaoti                    })
                }
                var option = {};
				option = {
    "tooltip": {
        "show": false
    },
    "backgroundColor": "transparent",
    "series": [
        {
            "sizeRange": [8,20],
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
    //获取数据并渲染图表
    const getChart3 = () =>{
        nextTick(async ()=>{
            var shuliangEchart3 = echarts.init(document.getElementById("chart3"),'theme1');
			let params = {}
            context.$http({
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
                        name: res[i].fankuishijian                    })
                }
                var option = {};
                option = {
    title: {
        show: false,
        text: '月反馈量统计',
        left: 'center'
    },
    grid:{
    left: "20",
    top: "10",
    right: "20",
    bottom: "10",
    containLabel: true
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
        "rotate": 25,
        "width": 120,
        "height": "",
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
    //获取数据并渲染图表
    const getChart4 = () =>{
        nextTick(async ()=>{
            var shuliangEchart4 = echarts.init(document.getElementById("chart4"),'theme1');
			let params = {}
            context.$http({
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
                        name: res[i].dianpumingcheng                    })
                }
                var option = {};
                option = {
    title: {
        show: false,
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
        "rotate": 25,
        "width": 120,
        "height": "",
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    grid:{
    left: "20",
    top: "10",
    right: "20",
    bottom: "10",
    containLabel: true
    },
    series:{
        bottom: '5',
        data: yAxis.slice(0,12), 
        type: 'bar',
        colorBy:'data',
        barWidth: 20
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
    //获取数据并渲染图表
    const getChart6 = () =>{
        nextTick(async ()=>{
            var shuliangEchart1 = echarts.init(document.getElementById("chart6"),'theme1');
			let params = {}
            context.$http({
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
                        name: res[i].dianpumingcheng                    })
                }
                var option = {};
                option = {
    title: {
        show: false,
        text: '反馈处理量统计',
        left: 'center'
    },
    grid:{
    left: "20",
    top: "10",
    right: "20",
    bottom: "10",
    containLabel: true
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
        "rotate": 25,
        "width": 120,
        "height": "",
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
    //获取数据并渲染图表
    const getChart7 = () =>{
        nextTick(async ()=>{
            var scoreEchart2 = echarts.init(document.getElementById("chart7"),'theme1');
			let params = {}
            context.$http({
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
                        name: res[i].dianpumingcheng                    })
                }
                var option = {};
                option = {
    title: {
        show: false,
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
        "rotate": 25,
        "width": 120,
        "height": "",
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    grid:{
    left: "20",
    top: "10",
    right: "20",
    bottom: "10",
    containLabel: true
    },
    series:{
        bottom: '5',
        data: yAxis.slice(0,12), 
        type: 'bar',
        colorBy:'data',
        barWidth: 20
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
    //获取数据并渲染图表
    const getChart8 = () =>{
        nextTick(async ()=>{
            var shuliangEchart3 = echarts.init(document.getElementById("chart8"),'theme1');
			let params = {}
            context.$http({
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
                        name: res[i].wanchengshijian                    })
                }
                var option = {};
                option = {
    title: {
        show: false,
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
        "rotate": 25,
        "width": 120,
        "height": "",
        "overflow": "truncate",
        "ellipsis": "..."
        }
    },
    yAxis: {
        type: 'value',
        "minInterval": 1
    },
    grid:{
    left: "20",
    top: "10",
    right: "20",
    bottom: "10",
    containLabel: true
    },
    series:{
        bottom: '5',
        data: yAxis.slice(0,12), 
        type: 'bar',
        colorBy:'data',
        barWidth: 20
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
    //获取数据并渲染图表
    const getChart5 = () =>{
        nextTick(async ()=>{
            var shuliangEchart1 = echarts.init(document.getElementById("chart5"),'theme1');
			let params = {}
			if(params.conditionColumn) {
				params.conditionColumn += ';' + 'sfsh'
				params.conditionValue += ';' + '是'
			}else {
				params.conditionColumn = 'sfsh'
				params.conditionValue = '是'
			}
            context.$http({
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
                        name: res[i].yonghuxingming                    })
                }
                var option = {};
                option = {
    title: {
        show: false,
        text: '用户举报量统计',
        left: 'center'
    },
    grid:{
    left: "20",
    top: "10",
    right: "20",
    bottom: "10",
    containLabel: true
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
        "rotate": 25,
        "width": 120,
        "height": "",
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


    //初始化
    const init=()=>{
        getyonghuCount()
        getyijianfankuiCount()
        getwanchengchuliCount()
        getfankuijubaoCount()
        getChart1()
        getChart2()
        getChart3()
        getChart4()
        getChart6()
        getChart7()
        getChart8()
        getChart5()
    }
    init()
</script>
<style lang="scss">
.chart{
    width: 100%;
    height: 100%;
}
.condition-box {
    display: flex;
    gap: 10px;
    justify-content: center;
}

.condition-box>* {
    max-width: 300px;
}
.board_view {
    display: flex;
    flex-wrap: wrap;
    align-content: flex-start;
    width: 100%;
    height: 100vh;
    background-color: #FFFFFF;
    background-repeat: no-repeat;
    overflow: hidden;
    padding: 0;
    background-size: calc(100% - 20px) calc(100% - 20px);
    background-image: url(http://localhost:8080/campusMerchantsFeedback/file/6ea0a274fefe45469a1561a0477e63a2.webp); 
    background-position: 10px 10px;
}

.board_view .board-header {
    width: 100%;
    position: relative;
    margin: 0px;
    height: 60px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0;
    border-radius: 0;
    background-size: 100% 100%;
    background-image: url(http://localhost:8080/campusMerchantsFeedback/file/22223d71fd504a09bceec700b4ce75dd.webp);
}

.board_view .board-projectName {
    margin: 0px;
    width: 1100px;
    line-height: 70px;
    height: 70px;
    color: #fff;
    font-size: 26px;
    font-weight: 700;
    background-size: 100% 100%;
    text-align: center;
}

.board_view .date {
    display: inline-block;
    font-size: 14px;
    background-size: 100% 100%;
    padding-left: 20px;
    letter-spacing: 2px;
    display: flex;
    align-items: center;
    gap: 4px;
    margin-right: 20px;
}
.board_view .back {
    display: inline-block;
    font-size: 16px;
    cursor: pointer;
    order: -1;
    margin-right: 20px;
    padding: 4px 10px;
    /* border: 2px solid #0D331B; */
    border-radius: 20px;
}

.board_view .board-content {
    height: calc(100vh - 100px);
    padding: 20px 30px 0;
    width: 100%;
    justify-content: space-between;
    gap: 20px;
    align-items: center;
    display: flex;
}
.board_view .count-list {
    display: flex;
    /* flex-wrap: wrap; */
    justify-content: center;
    gap:10px;
    background-size: 100% 100%;
    gap: 12px;
    background: #F2F5FA;
    box-shadow: inset 5px 5px 30px 0px #FFFFFF, inset -5px -5px 10px 0px rgba(255,255,255,0.6), 0px 0px 5px 0px #05589D;
    padding: 10px 20px;
}

.board_view .count-item {
    display: flex;
    justify-content: flex-start;
    /* padding: 0 12px; */
    flex-direction: column;
    color: #fff;
    height: 70px;
    width: 170px;
    background-size: 100% 100%;
    background-repeat: no-repeat;
    position: relative;
    font-size: 16px;
    text-align: center;
    border: 1px solid;
    border-image: linear-gradient(180deg, rgba(228.0000016093254, 233.00000131130219, 255, 1), rgba(43.00000123679638, 117.00000062584877, 253.0000001192093, 1)) 1 1;
}
.board_view .systemInfo {
    display: flex;
    height: auto;
    background-size: 100% 100%;
    flex: 1;
    flex-direction: column;
    max-height: 50%;
    padding: 10px!important;
}

.board_view .el-carousel {
    margin: 0px auto;
    width: 100%;
    height: 60%;
    border: none;
    border-radius: 20px;
}

.board_view .systemInfo_content {
    line-height: 28px;
    font-size: 14px;
    height: 100%;
    flex: 1;
    overflow: auto;
    padding: 10px;
}

.board_view .systemInfo_img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}
.board_view .block-title,.board_view .map-title {
    width: 100%;
    height: 40px;
    line-height: 40px;
    margin: 0px;
    font-size: 16px;
    color: #2B75FD;
    flex-shrink: 0;
    background-image: url(http://localhost:8080/campusMerchantsFeedback/file/316cd06a69ec4ac0b874aa684154fd24.webp);
    text-align: left;
    padding-left: 5%;
    position: relative;
    background-size: 100% 100%;
    background-repeat: no-repeat;
    background-position: 6px 4px;
    background-color: rgba(255,255,255,0.05);
    box-shadow: 0px 0px 2px 0px rgba(255,255,255,0.3);
    border-radius: 10px 10px 10px 10px;
}
.board_view .el-table img {
    width: 100px;
    height: 50px;
    object-fit: fill;
}

.board_view .el-table {
    --el-table-bg-color: rgba(0,0,0,0);
    --el-table-tr-bg-color: rgba(0,0,0,0);
    --el-table-header-bg-color: rgba(0,0,0,0);
    --el-table-header-text-color: #000;
    --el-table-text-color: #000;
    --el-table-row-hover-bg-color: rgba(255,255,255,0.2);
}
.board_view .chart,.board_view #map {
    flex: 1;
    height: calc(100% - 40px);
}

.board_view .el-table {
    height: calc(100% - 40px);
}

.board_view .block {
    display: flex;
    flex-direction: column;
    overflow: hidden;
    flex: 1;
}

.board_view iframe {
    width: 230px;
    height: 20px;
}

.board_view .count-number {
    font-size: 26px;
    font-weight: 700;
    color: #2B75FD;
    line-height: 46px;
}

.board_view .count-title {color: #615E83;font-size: 14px;background: rgba(43,117,253,0.2);}

.board_view .el-carousel__container {
    height: 100%!important;
}

.board_view .systemInfo_content::-webkit-scrollbar {
    background:none;
    color:#fff;
    width:10px;
    background:rgba(255,255,255,0.1);
}
.board_view .systemInfo_content::-webkit-scrollbar-thumb{
    background-color:rgba(255,255,255,0.2);
    border-radius:10px;
    width:10px;
}

.board_view .forecast-box {
    display: flex;
    flex-direction: column;
    gap: 10px;
    justify-content: flex-start;
    align-content: flex-start;
    align-items: center;
    flex: 1;
    overflow: auto;
    padding: 10px!important;
}

.board_view .forecast-btn {
    text-align: center;
    line-height: 38px;
    border-radius: 20px 20px 20px 20px;
    width: 80%;
    height: 40px;
    background: transparent;
    border: 2px solid #2B75FD;
    max-width: 400px;
}

.board_view .board-header-left {
    width: 20vw;
    /* padding-left: 20px; */
    display: flex;
    align-items: center;
}

.board_view .board-header-right, .board_view .board-header-left {
    display: flex;
    justify-content: flex-end;
    align-items: center;
    white-space: nowrap;
    height: 100%;
    background-size: 100% 100%;
    color: #2B75FD;
    padding: 0 20px;
    min-width: 20%;
}

.board_view .block,.board_view  .systemInfo,.board_view .forecast-box {
    color: #2B75FD;
    background: #F2F5FA;
    position: relative;
    border-radius: 10px;
    padding: 0;
}
.board_view #map {
    flex: 1;
    background-size: contain;
    background-position: center;
    background-repeat: no-repeat;
    border: none!important;
}

.board_view .el-input__wrapper {
    height: 30px;
    border-color: rgba(0,0,0,0);
    border-radius: 10px 10px 10px 10px;
    box-shadow: none;
    background: transparent;
    border: 2px solid #2B75FD;
    margin-top: 4px;
}
.board_view .el-table {
    flex: 1!important;
}
.board_view .list {
    display: flex;
    flex-wrap: wrap;
    gap: 20px;
    color: #000;
    overflow: auto;
    padding: 10px;
}

.board_view .list-item {
    width: calc(32% - 10px);
}

.board_view .list-item img {
    width: 100%;
    height: 90px;
    object-fit: cover;
    border-radius: 6px;
}

.board_view ::-webkit-scrollbar {
    background:none;
    color:#fff;
    width:10px;
    background:rgba(255,255,255,0.1);
}
.board_view ::-webkit-scrollbar-thumb{
    background-color:rgba(255,255,255,0.2);
    border-radius:10px;
    width:10px;
}

.board_view .forecast-result {
    text-align: center;
    /* flex: 1; */
    display: flex;
    align-items: center;
    justify-content: center;
    width: 100%;
}

.board_view .forecast-item {
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: center;
}

.board_view .date>span {
    margin-left: 12px;
}

.board_view .map-title {
    background: none!important;
    border: none!important;
    box-shadow: none!important;
}


.board_view .forecast-item .label {
    white-space: nowrap;
    min-width: 100px;
    flex-shrink: 0;
    text-align: center;
}

.board_view .map {
    display: flex;
    flex-direction: column;
    overflow: hidden;
    flex: 1;
}

.board_view img.el-image__inner {
}

.condition-box {
    position: absolute;
    right: 6%;
    width: 250px;
    top: 4px;
    /* margin-top: 10px; */
}

.condition-box * {
    /* background: none; */
}
.board-left, .board-right {
    display: flex;
    flex-direction: column;
    flex: 2;
    width: 0;
    height: 100%;
    gap: 10px;
}
.board-center{
    display: flex;
    flex-direction: column;
    flex: 3;
    width: 0;
    height: 100%;
    gap: 10px;
}

.board_view .forecast-item .el-input {
    max-width: 300px;
}
.board-center-bottom {
    flex: 1;
    display: flex;
    gap: 10px;
    height: 0;
}
.board-center-bottom .condition-box {
    max-width: 190px;
}
.board-center:not(:has(.map)) .board-center-bottom{
    flex-direction:column;
}

</style>
