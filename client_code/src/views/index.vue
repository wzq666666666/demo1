<template>
	<div class="home">
		<div class="index_top">
			<div class="index_top_title"><span>租车车辆管理系统</span></div>
			<div class="index_top_right">
				<el-button v-if="!Token" class="login" type="success" icon="User" circle @click="loginClick">
					登录
				</el-button>
				<div class="user" v-if="Token">
					<el-dropdown class="avatar-container" trigger="hover">
						<div class="avatar-wrapper">
							<img class="user-avatar" :src="store.getters['user/avatar']" style="width: 50px">
							<div class="nickname">{{$toolUtil.storageGet("frontName")}}</div>
							<el-icon class="el-icon-arrow-down">
								<arrow-down />
							</el-icon>
						</div>
						<template #dropdown>
							<el-dropdown-menu class="user-dropDown" slot="dropdown">
								<el-dropdown-item @click="menuHandler('center')" class="center">
									<span>个人中心</span>
								</el-dropdown-item>
								<el-dropdown-item @click="loginOut" class="loginOut">
									<span>退出登录</span>
								</el-dropdown-item>
							</el-dropdown-menu>
						</template>
					</el-dropdown>
				</div>
			</div>
		</div>
		<el-scrollbar class="contain_view">
            <div class="menu-wrapper">
			<el-scrollbar wrap-class="scrollbar-wrapper" class="menu_scrollbar">
				<el-menu :default-openeds="[]" :unique-opened="true" :default-active="menuIndex"
					 class="menu_view" mode="horizontal" :ellipsis="false" @select="menuChange" :key="menuIndex">
					<el-menu-item class="first-item" index="0" @click="menuHandler('/')">
						<i class="iconfont icon-zhuye2"></i>
						<template #title>
							<span>首页</span>
						</template>
					</el-menu-item>
					<template v-for="(menu,index) in menuList" :key="menu.menu">
						<el-sub-menu v-if="menu.child.length>1" :index="index+2+''" class="first-item" :teleported="true">
							<template #title>
								<i class="iconfont" :class="menu.icon"></i>
								<span>{{ menu.name }}</span>
							</template>
							<el-menu-item class="second-item" v-for=" (child,sort) in menu.child" :key="sort"
								:index="(index+2)+'-'+sort" @click="menuHandler(child.url)">{{ child.name }}
							</el-menu-item>
						</el-sub-menu>
						<el-menu-item v-else :index="index+2+''" class="first-item" @click="menuHandler(menu.child[0].url)">
							<i class="iconfont" :class="menu.icon"></i>
							<template #title>
								<span>{{menu.child[0].name}}</span>
							</template>
						</el-menu-item>
					</template>
				</el-menu>
			</el-scrollbar>
            </div>
			<div class="rotation_view" >
				<mySwiper :type="3" :data="rotationList" :autoHeight="false" :autoplay="true"
					:loop="false" :navigation="false" :pagination="false"
					:paginationType="1" :scrollbar="false" :slidesPerView="1"
					:spaceBetween="20" :centeredSlides="false"
					:freeMode="false" :effectType="0"
					:direction="horizontal">
					<template #default="scope">
						<img :style='{}' :src="scope.row.value?$config.url + scope.row.value:''" @click="carouselClick(scope.row.url)">
					</template>
				</mySwiper>
			</div>
			<router-view />
			<el-backtop :right="100" :bottom="100" />
		</el-scrollbar>
	</div>
</template>
<script setup>
	import menu from '@/utils/menu'
	import axios from 'axios'
	import {
		ref,
		onBeforeUnmount,
		getCurrentInstance,
		nextTick,
		computed,
		watch,
	} from 'vue';
	import {
		useRouter,
		useRoute
	} from 'vue-router';
	import {
		useStore
	} from 'vuex';
	const store = useStore()
	const router = useRouter()
	const route = useRoute();
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const Token = ref('')
	const date = ref('')
	const timer = ref('')
	const interval = ref(null)
	if(localStorage.getItem('frontToken') && !store.getters['user/session'].id){
		store.dispatch('user/getSession')
	}
	onBeforeUnmount(() => {
		clearInterval(interval.value)
	})
	// 获取默认菜单index
	const setMenuIndex = ()=>{
		menuIndex.value = ''
		nextTick(()=>{
			menuIndex.value = context?.$toolUtil.storageGet('menuIndex')?context?.$toolUtil.storageGet('menuIndex'): '0'
		})
	}
	// 默认菜单index
	const menuIndex = ref('0')
	watch(() => router.currentRoute.value,() => {
		Token.value = context?.$toolUtil.storageGet('frontToken')
		setMenuIndex()
	},{
		immediate:true
	})
	const init = () => {
		// 获取菜单
		getMenu()
		// 赋值token
		Token.value = context?.$toolUtil.storageGet('frontToken')
		// 时间
		interval.value = setInterval(() => {
			date.value = context?.$toolUtil.getCurDate()
			timer.value = context?.$toolUtil.getCurDateTime().split(' ')[1]
		}, 1000)
		// 轮播图
		getRotationList()
		if(Token.value){
			getSession()
		}
	}
	// 切换菜单保存index
	const menuChange = (e)=>{
		if(e=='chat')return
		context?.$toolUtil.storageSet('menuIndex',e)
	}
	// 轮播图
	const rotationList = ref([])
	const baseUrl = context?.$config.url
	const getRotationList = () => {
		context?.$http({
			url: 'config/list',
			method: 'get',
			params: {
				page: 1,
				limit: 3
			}
		}).then(res => {
			rotationList.value = res.data.data.list
		})
	}

    // 轮播图跳转
    const carouselClick = (url)=>{
        if (url) {
            if (url.startsWith('http')) {
                window.open(url)
            } else {
                context.$router.push(url)
            }
        }
    }
	const menuList = ref([])
	const role = ref('')
	const getMenu = () => {
		let params = {
			page: 1,
			limit: 1,
			sort: 'id',
		}
		context?.$http({
			url: "menu/list",
			method: "get",
			params: params
		}).then(res => {
			context?.$toolUtil.storageSet("menus", res.data.data.list[0].menujson);
		})
		menuList.value = context?.$config.menuList
	}
	const loginClick = () => {
		context?.$toolUtil.storageSet('toPath',window.history.state.current)
		router.push('/login')
	}
	const loginOut = () => {
		context?.$toolUtil.message('退出成功', 'success')
		context?.$toolUtil.storageClear()
		router.replace('/index/home')
		context?.$toolUtil.storageSet('menuIndex','0')
		Token.value = ''
	}
	//菜单跳转
	const menuHandler = (name) => {
		if (name == 'center') {
			name = `${context?.$toolUtil.storageGet('frontSessionTable')}Center`
			menuChange('center')
		}
		router.push(name)
	}
	// 获取用户信息
	const getSession = () =>{
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method:'get'
		}).then(res=>{
			context?.$toolUtil.storageSet('userid',res.data.data.id)
			if(context?.$toolUtil.storageGet('frontSessionTable') == 'users'){
				context?.$toolUtil.storageSet("frontName", res.data.data.username)
			}
			if(context?.$toolUtil.storageGet('frontSessionTable') == 'yonghu'){
				context?.$toolUtil.storageSet("frontName", res.data.data.zhanghao)
			}
			if(context?.$toolUtil.storageGet('frontSessionTable') == 'yonghu'){
				context?.$toolUtil.storageSet('headportrait',res.data.data.touxiang)
			}
		})
	}
	init()
</script>
<style lang="scss" scoped>
	/* 头部 */
	.index_top {
		.index_top_title {
		}
		.index_top_right {
			.weather_time_view {
				.weather {
					.city {
					}
					.wea {
					}
				}
				.time {
					.date {
					}
					.timer {
					}
				}
			}
		}
		// 登录按钮
		:deep(.el-button--success) {
		}
		:deep(.el-button--success:hover) {
		}
		// 登出按钮
		:deep(.el-button--danger) {
		}
		:deep(.el-button--danger:hover) {
		}
	}
	// 轮播盒子
	.rotation_view {
	}
	
	
	

	.contain_view {
	}
	.el-aside {
		transition: width 0.15s;
		-webkit-transition: width 0.15s;
		-moz-transition: width 0.15s;
		-webkit-transition: width 0.15s;
		-o-transition: width 0.15s;
	}
	.el-sub-menu__hide-arrow{
		display: block !important;
	}
	.menu_scrollbar {
	}
	// 总盒子
	.menu_view {
		// 一级菜单
		:deep(.first-item) {

			// 图标
			.iconfont {
			}
		
			// 标题
			.el-sub-menu__title,
			span {
			}
		
			//箭头
			.el-sub-menu__icon-arrow {
			}
		}
		// 选中
		:deep(.is-active) {
		}
		
		// 悬浮
		:deep(.first-item:hover) {
		}
	}
</style>
<style lang="scss">
	// 二级
	.menu_popper {
		border:none !important;
		background: none !important;

		// 二级总盒子
		.el-menu--popup {
		}

		// 二级菜单
		.second-item {
		}
		
		// 选中
		.is-active {
		}
		
		// 悬浮
		.second-item:hover {
		}
	}
</style>
<style>

.index_top {
    width: 100%;
    display: flex;
    align-items: center;
    height: 50px;
    background: #fff;
    justify-content: space-between;
    padding: 0 50px;
    box-sizing: border-box;
    z-index: 1002;
    position: relative;
    border-bottom: 1px solid #edeef0;
}

.index_top .index_top_title{
    font-size: 24px;
    color: rgb(0, 0, 0);
    font-weight: bold;
}

.index_top .index_top_right{
    display: flex;
    align-items: center;
    column-gap: 20px;
}

.index_top .notice-btn{
    background: #1858E8;
    border: 0px solid #dcdfe6;
    color: #333;
    padding: 10px;
    font-size: 16px;
    border-radius: 0px;
    border-radius: 6px;
    color: #fff;
    order: 1;
}
.index_top .notice-btn:hover{
    color: #1858E8;
}

.index_top .notice-btn .iconfont{
    font-size: 16px;
}


.index_top .index_top_right .chat{
    color: #1858E8;
    order: 4;
}
.index_top .index_top_right .chat:hover{
    color: #1858E8;
}
.index_top .index_top_right .chat .iconfont{
    font-size: 16px;
}
.index_top .index_top_right .chat span{
    font-size: 16px;
}

.index_top .index_top_right .cart{
    font-size: 16px;
    color: #1858E8;
    order: 3;
}
.index_top .index_top_right .cart:hover{
    color: #1858E8;
}
.index_top .index_top_right .cart .iconfont{
    font-size: 16px;
    margin-right:5px;
}


.index_top .user .avatar-wrapper{
    display: flex;
    align-items: center;
    cursor:pointer;
}

.index_top .user .avatar-wrapper .user-avatar{
    width: 36px !important;
    height: 36px;
    border-radius: 100%;
    margin-right:5px;
}

.index_top .user .avatar-wrapper .nickname{
    font-size: 16px;
    margin-right:5px;
}

.index_top .user .avatar-wrapper .el-icon-arrow-down{
}


.index_top .user-dropDown{
    padding: 10px 0;
    margin: 5px 0;
    background: #fff;
    border: 1px solid #e6ebf5;
    border-radius: 4px;
    -webkit-box-shadow: 0 2px 12px 0 rgba(0,0,0,.1);
    box-shadow: 0 2px 12px 0 rgba(0,0,0,.1);
}
.index_top .user-dropDown li{
    padding: 0 20px !important;
    line-height: 36px !important;
    font-size: 14px !important;
    color: #606266 !important;
}
.index_top .user-dropDown li:hover{
    color: #fff !important;
    background: #1858E8 !important;
}

.index_top .weather_time_view {
    order: 2;
    display: flex;
    align-items: center;
    line-height: 20px;
    font-size: 14px;
    column-gap: 10px;
}

.index_top .login {
    order: 5;
}

.index_top .user {
    order: 5;
}

.index_top .weather {
    display: flex;
    align-items: center;
}

.index_top .time {
    display: flex;
    align-items: center;
    column-gap: 10px;
}

.index_top .login {
    background: #1858E8;
    border: none;
    border-radius: 8px!important;
    width: 80px;
}
.bottom_view {
    width: 100%;
    margin:20px auto 0;
    background: var(--theme);
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    padding: 40px 0px 20px ;
    min-height: 128px;
    border-width: 0px 0px 0px;
    border-style: solid;
    border-color: rgb(254, 176, 67);
    font-size: 16px;
    color: rgb(51, 51, 51);
    line-height: 1.8;
}

.menu_scrollbar.el-scrollbar {
    position: absolute;
    z-index: 9;
    top: 0;
    left: calc(50% - 600px);
    height: 550px;
    overflow-y: auto;
    overflow-x: hidden;
}

.menu_scrollbar ul.menu_view.el-menu--horizontal.el-menu {
    display: flex;
    flex-direction: column;
    width: 170px;
    background: rgba(255,255,255,0.7);
}

.menu_scrollbar .scrollbar-wrapper.el-scrollbar__wrap {
    height: 100%;
    overflow-y: auto;
    width: 170px;
    overflow-x: hidden;
    margin: 0!important;
    scrollbar-width: none;
}

.menu_scrollbar li.el-menu-item.first-item.is-active {
    border-bottom: none!important;
    color: var(--theme);
}

.menu_scrollbar .first-item .el-menu--horizontal {
    position: absolute!important;
    top: 0px!important;
    margin: 0!important;
    left: 170px!important;
}

.menu_scrollbar .el-sub-menu__title {
    display: flex;
    align-items: center;
}

.menu_scrollbar i.el-sub-menu__icon-arrow.el-icon-arrow-down {
    margin-left: auto!important;
    color: inherit;
}

.menu_scrollbar .menu_view .iconfont {
    margin-right: 10px;
    color: inherit;
}

.menu_scrollbar li.first-item.el-sub-menu.is-active {
    color: var(--theme);
}

.menu_scrollbar li.el-menu-item.first-item.is-active:focus {
    color: var(--theme);
}

.menu_scrollbar .first-item.el-sub-menu.is-active .el-sub-menu__title {
    color: var(--theme);
}

.menu_scrollbar .el-sub-menu__title {
    border: none!important;
}

.menu_scrollbar li.el-menu-item.first-item {
    border: none!important;
}

.el-menu--horizontal>.el-sub-menu .el-sub-menu__title span {
    flex: 1;
}

.rotation_view{
    width: 100%;
    margin: 0px auto;
}

.rotation_view .swiper-container{
    width: 100%;
    height: 100%;
    border:0px solid #fff;
}
.rotation_view  .swiper .swiper-wrapper{
    transition-duration: 0ms;
    transform: translate3d(0px, 0px, 0px);
    height: 550px;
}
.rotation_view .swiper .swiper-wrapper .swiper-slide{
}
.rotation_view .swiper .swiper-wrapper .swiper-slide img{
    width: 100%;
    height: 100%;
    object-fit:cover;
}

.rotation_view .swiper .swiper-button-prev{
    margin-left:calc((100% - 1180px)/2);
    color:var(--theme);
}

.rotation_view .swiper .swiper-button-next{
    margin-right:calc((100% - 1180px)/2);
    color:var(--theme);
}

.bread_view {
    width:100%;
    background: none;
    color: rgb(51, 51, 51);
    text-align:center;
    font-size:20px;
    font-weight:600;
    border:0px solid #eee;
    padding:10px 0px 10px 0px;
    background: #fff;
}

.bread_view .el-breadcrumb{
    font-size: 16px;
    line-height: 1;
}

.bread_view .el-breadcrumb .el-breadcrumb__separator{
    margin: 0px 9px;
    font-weight: 500;
    color: rgb(204, 204, 204);
}

.bread_view .el-breadcrumb .first_breadcrumb span a{
    color: #333;
    display: inline-block;
}

.bread_view .el-breadcrumb .second_breadcrumb .el-breadcrumb__inner{
    color: #666;
    display: inline-block;
}


.bread_view {
    width: 100vw;
    padding-left: calc(50vw - 600px);
    position: relative;
    left: calc(-50vw + 600px);
    border-bottom: 1px solid;
    height: 40px;
}

.back_view {
    padding: 10px 0;
}
</style>