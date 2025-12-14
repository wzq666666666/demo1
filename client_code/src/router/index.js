import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import cheliangxinxiList from '@/views/pages/cheliangxinxi/list'
import cheliangxinxiDetail from '@/views/pages/cheliangxinxi/formModel'
import cheliangxinxiAdd from '@/views/pages/cheliangxinxi/formAdd'
import cheliangxinghaoList from '@/views/pages/cheliangxinghao/list'
import cheliangxinghaoDetail from '@/views/pages/cheliangxinghao/formModel'
import cheliangxinghaoAdd from '@/views/pages/cheliangxinghao/formAdd'
import cheliangweixiuList from '@/views/pages/cheliangweixiu/list'
import cheliangweixiuDetail from '@/views/pages/cheliangweixiu/formModel'
import cheliangweixiuAdd from '@/views/pages/cheliangweixiu/formAdd'
import weixiuxiangmuList from '@/views/pages/weixiuxiangmu/list'
import weixiuxiangmuDetail from '@/views/pages/weixiuxiangmu/formModel'
import weixiuxiangmuAdd from '@/views/pages/weixiuxiangmu/formAdd'
import weizhangjiluList from '@/views/pages/weizhangjilu/list'
import weizhangjiluDetail from '@/views/pages/weizhangjilu/formModel'
import weizhangjiluAdd from '@/views/pages/weizhangjilu/formAdd'
import cheliangyudingList from '@/views/pages/cheliangyuding/list'
import cheliangyudingDetail from '@/views/pages/cheliangyuding/formModel'
import cheliangyudingAdd from '@/views/pages/cheliangyuding/formAdd'
import chongzhixinxiList from '@/views/pages/chongzhixinxi/list'
import chongzhixinxiDetail from '@/views/pages/chongzhixinxi/formModel'
import chongzhixinxiAdd from '@/views/pages/chongzhixinxi/formAdd'
import cheliangzhifuList from '@/views/pages/cheliangzhifu/list'
import cheliangzhifuDetail from '@/views/pages/cheliangzhifu/formModel'
import cheliangzhifuAdd from '@/views/pages/cheliangzhifu/formAdd'
import newsList from '@/views/pages/news/list'
import messagesList from '@/views/pages/messages/list'
import cheliangbaoyangList from '@/views/pages/cheliangbaoyang/list'
import cheliangbaoyangDetail from '@/views/pages/cheliangbaoyang/formModel'
import cheliangbaoyangAdd from '@/views/pages/cheliangbaoyang/formAdd'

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
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'cheliangxinxiList',
			component: cheliangxinxiList
		}, {
			path: 'cheliangxinxiDetail',
			component: cheliangxinxiDetail
		}, {
			path: 'cheliangxinxiAdd',
			component: cheliangxinxiAdd
		}
		, {
			path: 'cheliangxinghaoList',
			component: cheliangxinghaoList
		}, {
			path: 'cheliangxinghaoDetail',
			component: cheliangxinghaoDetail
		}, {
			path: 'cheliangxinghaoAdd',
			component: cheliangxinghaoAdd
		}
		, {
			path: 'cheliangweixiuList',
			component: cheliangweixiuList
		}, {
			path: 'cheliangweixiuDetail',
			component: cheliangweixiuDetail
		}, {
			path: 'cheliangweixiuAdd',
			component: cheliangweixiuAdd
		}
		, {
			path: 'weixiuxiangmuList',
			component: weixiuxiangmuList
		}, {
			path: 'weixiuxiangmuDetail',
			component: weixiuxiangmuDetail
		}, {
			path: 'weixiuxiangmuAdd',
			component: weixiuxiangmuAdd
		}
		, {
			path: 'weizhangjiluList',
			component: weizhangjiluList
		}, {
			path: 'weizhangjiluDetail',
			component: weizhangjiluDetail
		}, {
			path: 'weizhangjiluAdd',
			component: weizhangjiluAdd
		}
		, {
			path: 'cheliangyudingList',
			component: cheliangyudingList
		}, {
			path: 'cheliangyudingDetail',
			component: cheliangyudingDetail
		}, {
			path: 'cheliangyudingAdd',
			component: cheliangyudingAdd
		}
		, {
			path: 'chongzhixinxiList',
			component: chongzhixinxiList
		}, {
			path: 'chongzhixinxiDetail',
			component: chongzhixinxiDetail
		}, {
			path: 'chongzhixinxiAdd',
			component: chongzhixinxiAdd
		}
		, {
			path: 'cheliangzhifuList',
			component: cheliangzhifuList
		}, {
			path: 'cheliangzhifuDetail',
			component: cheliangzhifuDetail
		}, {
			path: 'cheliangzhifuAdd',
			component: cheliangzhifuAdd
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'messagesList',
			component: messagesList
		}
		, {
			path: 'cheliangbaoyangList',
			component: cheliangbaoyangList
		}, {
			path: 'cheliangbaoyangDetail',
			component: cheliangbaoyangDetail
		}, {
			path: 'cheliangbaoyangAdd',
			component: cheliangbaoyangAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
