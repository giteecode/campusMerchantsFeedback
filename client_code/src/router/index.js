import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'syslogList',
			component: ()=>import('@/views/pages/syslog/list')
		}, {
			path: 'syslogDetail',
			component: ()=>import('@/views/pages/syslog/formModel')
		}, {
			path: 'syslogAdd',
			component: ()=>import('@/views/pages/syslog/formAdd')
		}
		, {
			path: 'yonghuList',
			component: ()=>import('@/views/pages/yonghu/list')
		}, {
			path: 'yonghuDetail',
			component: ()=>import('@/views/pages/yonghu/formModel')
		}, {
			path: 'yonghuAdd',
			component: ()=>import('@/views/pages/yonghu/formAdd')
		}
		, {
			path: 'yonghuCenter',
			component: ()=>import('@/views/pages/yonghu/center')
		}
		, {
			path: 'shangjiaList',
			component: ()=>import('@/views/pages/shangjia/list')
		}, {
			path: 'shangjiaDetail',
			component: ()=>import('@/views/pages/shangjia/formModel')
		}, {
			path: 'shangjiaAdd',
			component: ()=>import('@/views/pages/shangjia/formAdd')
		}
		, {
			path: 'dianpuxinxiList',
			component: ()=>import('@/views/pages/dianpuxinxi/list')
		}, {
			path: 'dianpuxinxiDetail',
			component: ()=>import('@/views/pages/dianpuxinxi/formModel')
		}, {
			path: 'dianpuxinxiAdd',
			component: ()=>import('@/views/pages/dianpuxinxi/formAdd')
		}
		, {
			path: 'chatMessageList',
			component: ()=>import('@/views/pages/chatMessage/list')
		}, {
			path: 'chatMessageDetail',
			component: ()=>import('@/views/pages/chatMessage/formModel')
		}, {
			path: 'chatMessageAdd',
			component: ()=>import('@/views/pages/chatMessage/formAdd')
		}
		, {
			path: 'chatFriendList',
			component: ()=>import('@/views/pages/chatFriend/list')
		}, {
			path: 'chatFriendDetail',
			component: ()=>import('@/views/pages/chatFriend/formModel')
		}, {
			path: 'chatFriendAdd',
			component: ()=>import('@/views/pages/chatFriend/formAdd')
		}
		, {
			path: 'dianpuleixingList',
			component: ()=>import('@/views/pages/dianpuleixing/list')
		}, {
			path: 'dianpuleixingDetail',
			component: ()=>import('@/views/pages/dianpuleixing/formModel')
		}, {
			path: 'dianpuleixingAdd',
			component: ()=>import('@/views/pages/dianpuleixing/formAdd')
		}
		, {
			path: 'yijianfankuiList',
			component: ()=>import('@/views/pages/yijianfankui/list')
		}, {
			path: 'yijianfankuiDetail',
			component: ()=>import('@/views/pages/yijianfankui/formModel')
		}, {
			path: 'yijianfankuiAdd',
			component: ()=>import('@/views/pages/yijianfankui/formAdd')
		}
		, {
			path: 'fankuichuliList',
			component: ()=>import('@/views/pages/fankuichuli/list')
		}, {
			path: 'fankuichuliDetail',
			component: ()=>import('@/views/pages/fankuichuli/formModel')
		}, {
			path: 'fankuichuliAdd',
			component: ()=>import('@/views/pages/fankuichuli/formAdd')
		}
		, {
			path: 'fankuibohuiList',
			component: ()=>import('@/views/pages/fankuibohui/list')
		}, {
			path: 'fankuibohuiDetail',
			component: ()=>import('@/views/pages/fankuibohui/formModel')
		}, {
			path: 'fankuibohuiAdd',
			component: ()=>import('@/views/pages/fankuibohui/formAdd')
		}
		, {
			path: 'xinxitongzhiList',
			component: ()=>import('@/views/pages/xinxitongzhi/list')
		}, {
			path: 'xinxitongzhiDetail',
			component: ()=>import('@/views/pages/xinxitongzhi/formModel')
		}, {
			path: 'xinxitongzhiAdd',
			component: ()=>import('@/views/pages/xinxitongzhi/formAdd')
		}
		, {
			path: 'wanchengchuliList',
			component: ()=>import('@/views/pages/wanchengchuli/list')
		}, {
			path: 'wanchengchuliDetail',
			component: ()=>import('@/views/pages/wanchengchuli/formModel')
		}, {
			path: 'wanchengchuliAdd',
			component: ()=>import('@/views/pages/wanchengchuli/formAdd')
		}
		, {
			path: 'systemNoticeList',
			component: ()=>import('@/views/pages/systemNotice/list')
		}, {
			path: 'systemNoticeDetail',
			component: ()=>import('@/views/pages/systemNotice/formModel')
		}, {
			path: 'systemNoticeAdd',
			component: ()=>import('@/views/pages/systemNotice/formAdd')
		}
		, {
			path: 'fankuijubaoList',
			component: ()=>import('@/views/pages/fankuijubao/list')
		}, {
			path: 'fankuijubaoDetail',
			component: ()=>import('@/views/pages/fankuijubao/formModel')
		}, {
			path: 'fankuijubaoAdd',
			component: ()=>import('@/views/pages/fankuijubao/formAdd')
		}
        , {
            path: 'forumList',
            component: ()=>import('@/views/pages/forum/list')
        }
        , {
            path: 'forumDetail',
            component: () => import('../views/pages/forum/detail')
        }
		, {
			path: 'forumTypeList',
			component: ()=>import('@/views/pages/forumType/list')
		}, {
			path: 'forumTypeDetail',
			component: ()=>import('@/views/pages/forumType/formModel')
		}, {
			path: 'forumTypeAdd',
			component: ()=>import('@/views/pages/forumType/formAdd')
		}
		, {
			path: 'forumReportList',
			component: ()=>import('@/views/pages/forumReport/list')
		}, {
			path: 'forumReportDetail',
			component: ()=>import('@/views/pages/forumReport/formModel')
		}, {
			path: 'forumReportAdd',
			component: ()=>import('@/views/pages/forumReport/formAdd')
		}
		]
	},
	{
		path: '/login',
		component: ()=>import('../views/pages/login.vue')
	}
	,{
		path: '/yonghuRegister',
		component: ()=>import('@/views/pages/yonghu/register')
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})
// 全局后置钩子，路由跳转后执行
router.afterEach(() => {
    // 滚动到顶部
    window.scrollTo(0, 0)
})

export default router
