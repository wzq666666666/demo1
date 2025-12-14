	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import cheliangbaoyang from '@/views/cheliangbaoyang/list'
	import cheliangzhifu from '@/views/cheliangzhifu/list'
	import weizhangjilu from '@/views/weizhangjilu/list'
	import cheliangyuding from '@/views/cheliangyuding/list'
	import users from '@/views/users/list'
	import cheliangweixiu from '@/views/cheliangweixiu/list'
	import yonghu from '@/views/yonghu/list'
	import messages from '@/views/messages/list'
	import cheliangxinxi from '@/views/cheliangxinxi/list'
	import config from '@/views/config/list'
	import weixiuxiangmu from '@/views/weixiuxiangmu/list'
	import chongzhixinxi from '@/views/chongzhixinxi/list'
	import cheliangxinghao from '@/views/cheliangxinghao/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/news',
			name: '汽车资讯',
			component: news
		}
		,{
			path: '/cheliangbaoyang',
			name: '车辆保养',
			component: cheliangbaoyang
		}
		,{
			path: '/cheliangzhifu',
			name: '车辆支付',
			component: cheliangzhifu
		}
		,{
			path: '/weizhangjilu',
			name: '违章记录',
			component: weizhangjilu
		}
		,{
			path: '/cheliangyuding',
			name: '车辆预定',
			component: cheliangyuding
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/cheliangweixiu',
			name: '车辆维修',
			component: cheliangweixiu
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/messages',
			name: '意见评论',
			component: messages
		}
		,{
			path: '/cheliangxinxi',
			name: '车辆信息',
			component: cheliangxinxi
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/weixiuxiangmu',
			name: '维修项目',
			component: weixiuxiangmu
		}
		,{
			path: '/chongzhixinxi',
			name: '充值信息',
			component: chongzhixinxi
		}
		,{
			path: '/cheliangxinghao',
			name: '车辆型号',
			component: cheliangxinghao
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
