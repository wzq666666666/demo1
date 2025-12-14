const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '车辆信息管理',
					icon: '',
					child:[

						{
							name:'车辆信息',
							url:'/index/cheliangxinxiList'
						},
					]
				},
				{
					name: '汽车资讯管理',
					icon: '',
					child:[

						{
							name:'汽车资讯',
							url:'/index/newsList'
						},
					]
				},
				{
					name: '意见评论管理',
					icon: '',
					child:[

						{
							name:'意见评论',
							url:'/index/messagesList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: "租车车辆管理系统"
        } 
    }
}
export default config
