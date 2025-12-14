<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="80%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row>
					<el-col :span="12">
						<el-form-item label="车辆型号" prop="cheliangxinghao">
							<el-input class="list_inp" v-model.number="form.cheliangxinghao" placeholder="车辆型号"
                                type="text"
								:readonly="!isAdd||disabledForm.cheliangxinghao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="汽车编号" prop="qichebianhao">
							<el-input class="list_inp" v-model="form.qichebianhao" placeholder="汽车编号"
                                type="text"
								:readonly="!isAdd||disabledForm.qichebianhao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="发布日期" prop="faburiqi">
							<el-date-picker
								class="list_date"
								v-model="form.faburiqi"
								format="YYYY 年 MM 月 DD 日"
								value-format="YYYY-MM-DD"
								type="datetime"
								:readonly="!isAdd||disabledForm.faburiqi?true:false"
								placeholder="请选择发布日期" />
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="租赁价格" prop="yue">
							<el-input class="list_inp" v-model.number="form.yue" placeholder="租赁价格"
                                type="number"
								:readonly="!isAdd||disabledForm.yue?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="车牌号" prop="chepaihao">
							<el-input class="list_inp" v-model.number="form.chepaihao" placeholder="车牌号"
                                type="text"
								:readonly="!isAdd||disabledForm.chepaihao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="车辆颜色" prop="cheliangyanse">
							<el-input class="list_inp" v-model="form.cheliangyanse" placeholder="车辆颜色"
                                type="text"
								:readonly="!isAdd||disabledForm.cheliangyanse?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="座位数" prop="zuoweishu">
							<el-input class="list_inp" v-model.number="form.zuoweishu" placeholder="座位数"
                                type="text"
								:readonly="!isAdd||disabledForm.zuoweishu?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="预订时间" prop="yudingshijian">
							<el-date-picker
								class="list_date"
								v-model="form.yudingshijian"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.yudingshijian?true:false"
								placeholder="请选择预订时间" />
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="账号" prop="zhanghao">
							<el-input class="list_inp" v-model="form.zhanghao" placeholder="账号"
                                type="text"
								:readonly="!isAdd||disabledForm.zhanghao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="用户姓名" prop="yonghuxingming">
							<el-input class="list_inp" v-model="form.yonghuxingming" placeholder="用户姓名"
                                type="text"
								:readonly="!isAdd||disabledForm.yonghuxingming?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="备注" prop="beizhu">
							<el-input class="list_inp" v-model="form.beizhu" placeholder="备注"
                                type="text"
								:readonly="!isAdd||disabledForm.beizhu?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="用户余额" prop="yonghuyue">
							<el-input class="list_inp" v-model="form.yonghuyue" placeholder="用户余额"
                                type="text"
								:readonly="!isAdd||disabledForm.yonghuyue?true:false" />
						</el-form-item>
					</el-col>

				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
						提交
					</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		computed,
		defineEmits
	} from 'vue'
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'cheliangzhifu'
	const formName = '车辆支付'
	//基础信息
	//form表单
	const form = ref({})
	const disabledForm = ref({
        cheliangxinghao : false,
        qichebianhao : false,
        faburiqi : false,
        yue : false,
        chepaihao : false,
        cheliangyanse : false,
        zuoweishu : false,
        yudingshijian : false,
        zhanghao : false,
        yonghuxingming : false,
        beizhu : false,
        yonghuyue : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
	//表单验证
	//匹配整数
	const validateIntNumber = (rule, value, callback) => {
		if (!value) {
			callback();
		} else if (!context?.$toolUtil.isIntNumer(value)) {
			callback(new Error("请输入整数"));
		} else {
			callback();
		}
	}
	//匹配数字
	const validateNumber = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isNumber(value)) {
			callback(new Error("请输入数字"));
		} else {
			callback();
		}
	}
	//匹配手机号码
	const validateMobile = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isMobile(value)) {
			callback(new Error("请输入正确的手机号码"));
		} else {
			callback();
		}
	}
	//匹配电话号码
	const validatePhone = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isPhone(value)) {
			callback(new Error("请输入正确的电话号码"));
		} else {
			callback();
		}
	}
	//匹配邮箱
	const validateEmail = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isEmail(value)) {
			callback(new Error("请输入正确的邮箱地址"));
		} else {
			callback();
		}
	}
	//匹配身份证
	const validateIdCard = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.checkIdCard(value)) {
			callback(new Error("请输入正确的身份证号码"));
		} else {
			callback();
		}
	}
	//匹配网站地址
	const validateUrl = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isURL(value)) {
			callback(new Error("请输入正确的URL地址"));
		} else {
			callback();
		}
	}
	const rules = ref({
		cheliangxinghao: [
			{ validator: validateIntNumber, trigger: 'blur' },
		],
		qichebianhao: [
		],
		faburiqi: [
		],
		yue: [
			{ validator: validateNumber, trigger: 'blur' },
		],
		chepaihao: [
			{ validator: validateIntNumber, trigger: 'blur' },
		],
		cheliangyanse: [
		],
		zuoweishu: [
			{ validator: validateIntNumber, trigger: 'blur' },
		],
		yudingshijian: [
		],
		zhanghao: [
		],
		yonghuxingming: [
		],
		beizhu: [
		],
		yonghuyue: [
		],
	})
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
			cheliangxinghao: '',
			qichebianhao: '',
			faburiqi: '',
			yue: '',
			chepaihao: '',
			cheliangyanse: '',
			zuoweishu: '',
			yudingshijian: '',
			zhanghao: '',
			yonghuxingming: '',
			beizhu: '',
			yonghuyue: '',
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
			o_addend.value = form.value.yue
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//需要加减用户的数据
	const crossSession = ref({})
	//修改时需要计算差额
	const o_addend = ref(0)
	//初始化
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
			form.value.yudingshijian = context?.$toolUtil.getCurDateTime()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
			// getInfo()
			for(let x in row){
				if(x=='cheliangxinghao'){
					form.value.cheliangxinghao = row[x];
					disabledForm.value.cheliangxinghao = true;
					continue;
				}
				if(x=='qichebianhao'){
					form.value.qichebianhao = row[x];
					disabledForm.value.qichebianhao = true;
					continue;
				}
				if(x=='faburiqi'){
					form.value.faburiqi = row[x];
					disabledForm.value.faburiqi = true;
					continue;
				}
				if(x=='yue'){
					form.value.yue = row[x];
					disabledForm.value.yue = true;
					continue;
				}
				if(x=='chepaihao'){
					form.value.chepaihao = row[x];
					disabledForm.value.chepaihao = true;
					continue;
				}
				if(x=='cheliangyanse'){
					form.value.cheliangyanse = row[x];
					disabledForm.value.cheliangyanse = true;
					continue;
				}
				if(x=='zuoweishu'){
					form.value.zuoweishu = row[x];
					disabledForm.value.zuoweishu = true;
					continue;
				}
				if(x=='yudingshijian'){
					form.value.yudingshijian = row[x];
					disabledForm.value.yudingshijian = true;
					continue;
				}
				if(x=='zhanghao'){
					form.value.zhanghao = row[x];
					disabledForm.value.zhanghao = true;
					continue;
				}
				if(x=='yonghuxingming'){
					form.value.yonghuxingming = row[x];
					disabledForm.value.yonghuxingming = true;
					continue;
				}
				if(x=='beizhu'){
					form.value.beizhu = row[x];
					disabledForm.value.beizhu = true;
					continue;
				}
				if(x=='yonghuyue'){
					form.value.yonghuyue = row[x];
					disabledForm.value.yonghuyue = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
            crossSession.value = res.data.data
			var json = res.data.data
			if(json.hasOwnProperty('zhanghao')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.zhanghao = json.zhanghao
				disabledForm.value.zhanghao = true;
			}
			if(json.hasOwnProperty('yonghuxingming')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.yonghuxingming = json.yonghuxingming
				disabledForm.value.yonghuxingming = true;
			}
			if(json.hasOwnProperty('yue')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.yonghuyue = json.yue
				disabledForm.value.yonghuyue = true;
			}
		})
	}
	//初始化
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save= async ()=>{
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = user.value.id
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(async res=>{
								//减去用户的数据
								if(crossSession.value.yue>=0){
									crossSession.value.yue = parseFloat(crossSession.value.yue) - parseFloat(form.value.yue) + parseFloat(o_addend.value)
									context?.$http({url:`${context?.$toolUtil.storageGet('sessionTable')}/update`,method:'post',data:crossSession.value}).then(res=>{})
								}
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						//减去用户的数据
						if(crossSession.value.yue>=0){
							crossSession.value.yue = parseFloat(crossSession.value.yue) - parseFloat(form.value.yue) + parseFloat(o_addend.value)
							context?.$http({url:`${context?.$toolUtil.storageGet('sessionTable')}/update`,method:'post',data:crossSession.value}).then(res=>{})
						}
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	//修改跨表数据
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
		// form item
		:deep(.el-form-item) {
			//label
			.el-form-item__label {
			}
			// 内容盒子
			.el-form-item__content {
				// 输入框
				.list_inp {
				}
				//日期选择器
				.list_date {
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
		
		.confirm_btn {
		}
		.confirm_btn:hover {
		}
	}
</style>
