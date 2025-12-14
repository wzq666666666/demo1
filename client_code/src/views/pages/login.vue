<template>
	<div>
		<div class="login_view">
			<el-form :model="loginForm" class="login_form">
				<div class="title_view">租车车辆管理系统登录</div>
				<div class="tabView" v-if="userList.length>1">
					<div class="tab" :style="{'width':`calc(100% / ${userList.length})`}"
						:class="loginForm.role==item.roleName?'tabActive':''" v-for="(item,index) in userList"
						:key="index" @click="tabClick(item.roleName)">{{item.roleName}}</div>
				</div>
				<div class="list_item" v-if="loginType==1">
					<div class="list_label">
						账号：
					</div>
					<input class="list_inp" v-model="loginForm.username" name="username" placeholder="请输入账号" />
				</div>
				<div class="list_item" v-if="loginType==1">
					<div class="list_label">
						密码：
					</div>
					<input class="list_inp" v-model="loginForm.password" type="password" placeholder="请输入密码" @keydown.enter.native="handleLogin" />
				</div>
				<div class="btn_view">
					<el-button class="login" v-if="loginType==1" type="success" @click="handleLogin">登录</el-button>
					<el-button class="register" type="primary" @click="handleRegister('yonghu')">注册用户</el-button>
				</div>
			</el-form>
		</div>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		nextTick,
		onMounted,
	} from "vue";
	import {
		useStore
	} from 'vuex';
	const store = useStore()
	import menu from '@/utils/menu'
	const userList = ref([])
	const menus = ref([])
	const loginForm = ref({
		role: '',
		username: '',
		password: ''
	})
	const tableName = ref('')
	const loginType = ref(1)
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	//注册
    const handleRegister = (tableName) => {
    	context?.$router.push(`/${tableName}Register`)
    	
    }
	//登录用户tab切换
	const tabClick = (role) => {
		loginForm.value.role = role
	}
	const handleLogin = () => {
		if (!loginForm.value.username) {
			context?.$toolUtil.message('请输入用户名', 'error')
			return;
		}
		if (!loginForm.value.password) {
			context?.$toolUtil.message('请输入密码', 'error')
			return;
		}
		if (userList.value.length > 1) {
			if (!loginForm.value.role) {
				context?.$toolUtil.message('请选择角色', 'error')
				verifySlider.reset()
				return;
			}
			for (let i = 0; i < menus.value.length; i++) {
				if (menus.value[i].roleName == loginForm.value.role) {
					tableName.value = menus.value[i].pathName||menus.value[i].tableName;
				}
			}
		} else {
			tableName.value = userList.value[0].pathName||userList.value[0].tableName;
			loginForm.value.role = userList.value[0].roleName;
		}
		login()
	}
	const login = () => {
		context?.$http({
			url: `${tableName.value}/login?username=${loginForm.value.username}&password=${loginForm.value.password}`,
			method: 'post'
		}).then(res => {
			context?.$toolUtil.storageSet("frontToken", res.data.token);
			context?.$toolUtil.storageSet("frontRole", loginForm.value.role);
			context?.$toolUtil.storageSet("frontSessionTable", tableName.value);
			store.dispatch('user/getSession')
			let path = context?.$toolUtil.storageGet('toPath')
			if (path && path!='/login') {
				context?.$router.push(path)
				context?.$toolUtil.storageRemove('toPath')
				return
			}
			context?.$router.push(`/index/${tableName.value}Center`)
		},err=>{
		})
	}
	//获取菜单
	const getMenu= async ()=> {
		let arr = menu.list()
		if(!arr){
			let res = await context?.$http.get("menu/list")
			context?.$toolUtil.storageSet("menus", res.data.data.list[0].menujson);
			arr = JSON.parse(res.data.data.list[0].menujson)
		}
		menus.value = arr
		for (let i = 0; i < menus.value.length; i++) {
			if (menus.value[i].hasFrontLogin=='是') {
				userList.value.push(menus.value[i])
			}
		}
    }
	//初始化
	const init = async () => {
		await getMenu();
		loginForm.value.role = userList.value[0].roleName
	}
	onMounted(()=>{
		init()

	})
</script>

<style lang="scss" scoped>
	.login_view {
        background-image: url("http://clfile.zggen.cn/20241123/24ac756b764648029c1d4c0b88351c8e.webp");
		// 表单盒子
		.login_form {
		}
		.title_view {
		}
		// item盒子
		.list_item {
			// label
			.list_label {
			}
			// 输入框
			.list_inp {
			}
		}
		// 用户类型样式
		.tabView{
			// 默认样式
			.tab{
			}
			// 选中样式
			.tabActive{
			}
		}
		// 按钮盒子
		.btn_view {
			// 登录
			.login {
			}
			// 注册
			.register {
			}
		}
	}

</style>
<style>
.login_view {
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    background-size: 100% 100%;
}

.login_view form.el-form.login_form {
    background: rgba(0,0,0,0.5);
    width: 1000px;
    padding-right: 460px;
    padding-left: 60px;
    height: 700px;
    display: flex;
    flex-wrap: wrap;
    background-image: url(http://clfile.zggen.cn/20241123/be1524f5a18347c08f777efa9475ba0f.webp);
    background-size: 400px 700px;
    background-repeat: no-repeat;
    background-position: right;
    color: #fff;
    justify-content: center;
    padding-top: 20px;
}

.login_view .title_view {width: 100%;order: 1;font-size: 26px;text-align: center;}

.login_view .tabView {
    order: 2;
    display: flex;
    width: 100%;
    height: 50px;
    border-radius: 6px;
    overflow: hidden;
}

.login_view .tab {line-height: 50px;height: 50px;background: #E2E2E2;color: #959595;text-align: center;font-weight: 600;}

.login_view .tab.tabActive {
    background: var(--theme);
    color: #fff;
}

.login_view .list_item {
    order: 3;
    width: 100%;
    display: flex;
    background: #fff;
    align-items: center;
    border-radius: 8px;
    height: 50px;
}

.login_view .listCode_view {
    order: 4;
    width: 100%;
    display: flex;
    align-items: center;
    background: #fff;
    height: 50px;
    border-radius: 8px;
}

.login_view .face {
    order: 5;
    cursor: pointer;
}

.login_view .btn_view {
    order: 4;
    position: relative;
    margin-top: 40px;
    width: 100%;
    display: flex;
    flex-wrap: wrap;
    column-gap: 30px;
}

.login_view .list_label {
    color: #000;
    width: 100px;
    text-align: center;
}

.login_view input.list_inp {
    flex: 1;
    border: none;
}

.login_view .listCode_label {
    width: 100px;
    text-align: center;
    color: #000;
}

.login_view input.listCode_inp {
    flex: 1;
    border: none;
}

.login_view .listCode_btn {
    height: 100%;
    padding: 0 10px;
    display: flex;
    align-items: center;
}

.login_view .el-button.login {
    border: none;
    width: 100%;
    border-radius: 26px;
    height: 50px;
    background: linear-gradient(90deg, #157ED2 0%, #1858E8 100%);
}

.login_view .el-button.forget {
    position: absolute;
    top: -50px;
    width: 100px;
    left: calc(50% - 50px);
    background: none;
    border: none;
    color: #fff;
}

.login_view button.el-button.register:nth-child(2) {
    position: absolute;
    left: 660px;
    top: 40px;
    width: 150px;
    background: var(--theme);
    border: none;
    border-radius: 8px;
}

.login_view button.el-button.register {
    height: 50px;
    flex: 1;
    background: var(--theme);
    border: none;
    border-radius: 25px;
    margin: 0;
}
</style>