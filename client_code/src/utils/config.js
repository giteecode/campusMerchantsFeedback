const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '店铺信息管理',
					icon: '',
					child:[
						{
							name:'店铺信息',
                            url:'/index/dianpuxinxiList'

						},
					]
				},

				{
					name: '完成处理管理',
					icon: '',
					child:[
						{
							name:'完成处理',
                            url:'/index/wanchengchuliList'

						},
					]
				},

				{
					name: '论坛交流',
					icon: '',
					child:[
						{
							name:'论坛交流',
                            url:'/index/forumList'

						},
					]
				},

			]
        }
    },
    getProjectName(){
        return {
            projectName: `基于Spring Boot的校园商户意见反馈系统的设计与实现`
        } 
    }
}
export default config
