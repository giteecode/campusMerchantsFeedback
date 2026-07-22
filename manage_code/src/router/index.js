import {
	createRouter,
	createWebHashHistory
} from 'vue-router'
import login from '@/views/login.vue'
import index from '@/views/index.vue'
import HomeView from '@/views/HomeView.vue'
export const routes = [{
		path: '/login',
		name: 'login',
        meta: { title: '登录' },
		component: login
	},{
		path: '/',
		name: '首页',
        meta: { title: '首页' },
		component: index,
		children: [{
			path: '/',
			name: 'home',
			component: HomeView,
			meta: {
				affix: true,
                title: '首页'
			}
		}, {
			path: '/updatepassword',
			name: 'updatepassword',
            meta: { title: '修改密码' },
			component: () => import('../views/updatepassword.vue')
		}

		,{
			path: '/usersCenter',
			name: 'usersCenter',
            meta: { title: '管理员个人中心' },
			component: ()=>import('@/views/users/center')
		}
		,{
			path: '/shangjiaCenter',
			name: 'shangjiaCenter',
            meta: { title: '商家个人中心' },
			component: ()=>import('@/views/shangjia/center')
		}
		,{
			path: '/fankuichuli',
			name: 'fankuichuli',
            meta: { title: '反馈处理' },
			component: ()=>import('@/views/fankuichuli/list')
		}
		,{
			path: '/wanchengchuli',
			name: 'wanchengchuli',
            meta: { title: '完成处理' },
			component: ()=>import('@/views/wanchengchuli/list')
		}
		,{
			path: '/dianpuxinxi',
			name: 'dianpuxinxi',
            meta: { title: '店铺信息' },
			component: ()=>import('@/views/dianpuxinxi/list')
		}
		,{
			path: '/forumReport',
			name: 'forumReport',
            meta: { title: '论坛举报' },
			component: ()=>import('@/views/forumReport/list')
		}
		,{
			path: '/forumType',
			name: 'forumType',
            meta: { title: '论坛类型' },
			component: ()=>import('@/views/forumType/list')
		}
		,{
			path: '/syslog',
			name: 'syslog',
            meta: { title: '操作日志' },
			component: ()=>import('@/views/syslog/list')
		}
        ,{
            path: '/menu',
            name: 'menu',
            meta: { title: '菜单权限管理' },
            component: ()=>import('@/views/menu_manage/list')
        }
		,{
			path: '/users',
			name: 'users',
            meta: { title: '管理员' },
			component: ()=>import('@/views/users/list')
		}
		,{
			path: '/shangjia',
			name: 'shangjia',
            meta: { title: '商家' },
			component: ()=>import('@/views/shangjia/list')
		}
		,{
			path: '/forum',
			name: 'forum',
            meta: { title: '论坛交流' },
			component: ()=>import('@/views/forum/list')
		}
		,{
			path: '/discusswanchengchuli',
			name: 'discusswanchengchuli',
            meta: { title: '完成处理评论-评论' },
			component: ()=>import('@/views/discusswanchengchuli/list')
		}
		,{
			path: '/fankuijubao',
			name: 'fankuijubao',
            meta: { title: '反馈举报' },
			component: ()=>import('@/views/fankuijubao/list')
		}
		,{
			path: '/fankuibohui',
			name: 'fankuibohui',
            meta: { title: '反馈驳回' },
			component: ()=>import('@/views/fankuibohui/list')
		}
		,{
			path: '/xinxitongzhi',
			name: 'xinxitongzhi',
            meta: { title: '信息通知' },
			component: ()=>import('@/views/xinxitongzhi/list')
		}
		,{
			path: '/dianpuleixing',
			name: 'dianpuleixing',
            meta: { title: '店铺类型' },
			component: ()=>import('@/views/dianpuleixing/list')
		}
		,{
			path: '/yonghu',
			name: 'yonghu',
            meta: { title: '用户' },
			component: ()=>import('@/views/yonghu/list')
		}
		,{
			path: '/systemNotice',
			name: 'systemNotice',
            meta: { title: '系统公告' },
			component: ()=>import('@/views/systemNotice/list')
		}
		,{
			path: '/config',
			name: 'config',
            meta: { title: '轮播图' },
			component: ()=>import('@/views/config/list')
		}
		,{
			path: '/yijianfankui',
			name: 'yijianfankui',
            meta: { title: '意见反馈' },
			component: ()=>import('@/views/yijianfankui/list')
		}
		]
	},
	{
		path: '/shangjiaRegister',
		name: 'shangjiaRegister',
        meta: { title: '商家注册' },
		component: ()=>import('@/views/shangjia/register')
	},
	{
	path: '/dashBoard',
	name: 'dashBoard',
	meta: { title: '看板' },
	component: () => import('../views/dashBoard.vue')
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
