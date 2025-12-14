<template>
	<div>
		<div class="home_box">
			<!-- 车辆信息推荐 -->
			<div class="recomList_view">
				<div class="recomList_title">
                    <span>车辆信息推荐</span>
                </div>
				<div class="recommend_list_one">
					<div class="recommend_item animation_box" v-for="(item,index) in cheliangxinxiRecomList" :key="index" @click="detailClick('cheliangxinxi',item.id)">
						<div class="recommend_img_box">
							<img class="recommend_img" v-if="isHttp(item.cheliangtupian)" :src="item.cheliangtupian.split(',')[0]" alt="">
							<img class="recommend_img" v-else :src="item.cheliangtupian?$config.url + item.cheliangtupian.split(',')[0]:''" alt="">
						</div>
						<div class="recommend_content">
							<div class="recommend_title">
								车辆型号：{{item.cheliangxinghao}}
							</div>
							<div class="recommend_title">
								汽车编号：{{item.qichebianhao}}
							</div>
							<div class="recommend_bottom">
								<div class="recommend_like" v-if="item.thumbsupNumber">
									<span class="iconfont icon-thumb-up-line1 like_icon"></span>
									<div class="num">{{item.thumbsupNumber}}</div>
								</div>
								<div class="recommend_collect" v-if="item.storeupNumber">
									<el-icon><StarFilled /></el-icon>
									<div class="num">{{item.storeupNumber}}</div>
								</div>
								<div class="recommend_clickNum" v-if="item.clickNumber">
									<el-icon><View /></el-icon>
									<div class="num">{{item.clickNumber}}</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="recommend_more_view" @click="moreClick('cheliangxinxi')">
					<span class="recommend_more_text">查看更多</span>
					<el-icon><DArrowRight /></el-icon>
				</div>
			</div>
			<!-- 汽车资讯 -->
			<div class="newsList_view">
				<div class="ntitle"> <div class="n2">NEWS INFORMATION</div> <div class="n1">汽车资讯</div> </div>
				
				    <div class="nlist">
				      <ul> 
				        <li v-for="(item,index) in newsList" :key="index" @click="newsDetailClick(item)">
				          
				         <div class="tim"><div class="t1">{{moment(item.addtime).format('DD')}}</div><div class="t2">{{moment(item.addtime).format('YYYY-MM-DD')}}</div></div>
				          
				          <div class="infobox">
				            <div class="nam">{{item.title}}</div>
				            <div class="info">{{item.introduction}}</div>
				          </div>
				          
				          <div v-if="index==0" class="imgbox">
				            <img :src="item.imgUrl" >
				          </div>
				          
				        </li>
				      </ul> 
				    </div>
				
				<div class="nmore" @click="moreClick('news')" style="cursor: pointer">查看更多 +</div>
			</div>

		</div>
		<formModel ref="newsFormModelRef"></formModel>
	</div>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import moment from 'moment'
	import {
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	//车辆信息推荐
	const cheliangxinxiRecomList = ref([])
	const getcheliangxinxiRecomList = () => {
		let autoSortUrl = 'cheliangxinxi/autoSort'
		let params = {
			page: 1,
			limit: 10
		}
		context?.$http({
			url: autoSortUrl,
			method: 'get',
			params: params
		}).then(res => {
			cheliangxinxiRecomList.value = res.data.data.list
			cheliangxinxiRecomList.value.forEach(item=>{
				if(!isHttp(item.cheliangtupian)){
					item.imgUrls = item.cheliangtupian.split(',').map(item=>context.$config.url+item)
				}
			})
		})
	}
	//汽车资讯弹窗
	import formModel from './news/formModel'
	const newsFormModelRef = ref(null)
	//汽车资讯
	const newsList = ref([])
	const getNewsList = () => {
		context?.$http({
			url: 'news/list',
			method: 'get',
			params:{
				page:1,
				limit: 4
			}
		}).then(res=>{
			newsList.value = res.data.data.list
			newsList.value.forEach(item=>{
				if(!isHttp(item.picture)){
					item.imgUrl=context.$config.url+item.picture.split(',')[0]
				}
			})
		})
	}
	const newsDetailClick = (item) => {
		if (item && item.id){
			newsFormModelRef.value.init(item.id)
		}
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		//车辆信息推荐
		getcheliangxinxiRecomList()
		//汽车资讯
		getNewsList()
	}
	init()
</script>

<style lang="scss">
	.home_box {
	}

	// 推荐
	.recomList_view {
		.recomList_title {
		}
		// list
		.recommend_list_one {
			.recommend_item {
			}
			.recommend_img_box {
				.recommend_img {
				}
			}
			.recommend_content {
				.recommend_title {
				}
				.recommend_price {
				}
				.recommend_bottom {
					.recommend_like {
						.like_icon {
						}
						.num {
						}
					}
					.recommend_collect {
						.el-icon {
						}
						.num {
						}
					}
					.recommend_clickNum {
						color: #999;
						display: flex;
						font-size: 16px;
						align-items: center;
						.el-icon {
							margin: 0 4px 0 0;
							color: inherit;
						}
						.num {
							color: inherit;
						}
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
		}
		// animation
		// 更多
		.recommend_more_view {
			.recommend_more_text {
			}
			.el-icon {
			}
		}
	}
	// 推荐
	// 新闻资讯
	.newsList_view {

		.newsList_title {
		}
		// list
		.news_list_one {
			display: flex;
			flex-wrap: wrap;
			.news_item {
				box-shadow: 0 4px 6px rgba(0,0,0,.3);
				margin: 0 10px 10px;
				background: #fff;
				display: flex;
				width: calc(33% - 20px);
				align-items: center;
				.news_img_box {
					width: 40%;
					font-size: 0;
					.news_img {
						object-fit: cover;
						width: 100%;
						height: 200px;
					}
				}
				.news_content {
					margin: 0 0 0 20px;
					width: calc(60% - 20px);
					.news_title {
						font-weight: bold;
						font-size: 20px;
					}
					.news_text {
						font-size: 14px;
						line-height: 1.5;
					}
					.news_time {
						color: #999;
						width: 100%;
						text-align: right;
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.news_more_view {
			.news_more_text {
			}
			.el-icon {
			}
		}
	}
	// 新闻资讯
	// 首页展示
	.homeList_view {

		.homeList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
		}
		// animation
		// 更多
		.homeList_more_view {
			.homeList_more_text {
			}
			.el-icon {
			}
		}
	}
	// 首页展示
</style>
<style>
.home_box {
    display: flex;
    flex-direction: column;
}
/* 总盒子 */
.recomList_view {
    width: 100%;
    order: 2;
    padding: 60px 0px;
    background: linear-gradient(180deg, RGBA(211, 233, 250, 1), RGBA(167, 207, 241, 1));
    text-align: center;
    padding: 50px calc(50% - 600px);
    position: relative;
}
/* 标题 */
.recomList_view .recomList_title{
    width: 100%;
    text-align: center;
    margin: 0px 0px 20px;
    display: flex;
    position: relative;
    padding-left: 40px;
    font-size: 20px;
    font-weight: 700;
    padding-top: 60px;
    color: var(--theme);
}
/* 样式一 总盒子 */
.recomList_view .recommend_list_one{
    width: 1220px;
    display: grid;
    grid-template-columns: repeat(5,1fr);
    margin: 0px auto;
    row-gap: 40px;
    column-gap: 10px;
}
/* item */
.recomList_view .recommend_list_one .recommend_item{
    margin: 0;
    background: rgb(255, 255, 255);
    cursor: pointer;
    border-radius: 8px;
    overflow: hidden;
    padding: 15px;
    top: 0;
    transition: top 0.3s;
}
/* 图片 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_img_box{
    width: 100%;
    height: 280px;
    overflow: hidden;
    margin: 0px 0px 5px;
}
/* 图片 */
.recomList_view .recommend_list_one .recommend_item .recommend_img_box .recommend_img{
    width: 100%;
    height: 100%;
    object-fit: cover;
    border-radius: 4px;
}

/* 内容区 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content{
    width: 100%;
    display: flex;
    flex-direction: column;
}
/* 标题 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_title{
    font-size: 16px;
    text-align: left;
    font-weight: 500;
    color: rgb(0, 0, 0);
    width: 100%;
    line-height: 1.5;
    overflow: hidden;
    white-space: nowrap;
    text-overflow: ellipsis;
    order: 2;
}
/* 价格 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_price{
    width: 100%;
    padding: 0;
    color: rgb(255, 0, 0);
    font-size: 16px;
    order: 1;
    text-align: left;
}

/* 底部 小元素 总盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom{
    width: 100%;
    display: flex;
    align-items: center;
    padding: 0 10px;
    order: 3;
    justify-content: space-between;
}
/* 点赞 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_like{
    display: flex;
    align-items: center;
    color: rgb(153, 153, 153);
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
/* 图标 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .like_icon{
    color: inherit;
    margin: 0px 4px 0px 0px;
}
/* 关注 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_collect{
    display: flex;
    align-items: center;
    color: rgb(153, 153, 153);
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
/* 图标 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_collect .el-icon-star-on{
    color: inherit;
    margin: 0px 4px 0px 0px;
}
/* 数量 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_collect .num{
    color: inherit;
}


.recomList_title:before {
    content: '';
    position: absolute;
    background: url(http://clfile.zggen.cn/20241205/28785da1592b4ff2b775a168e4b4bb3c.png);
    width: 36px;
    height: 30px;
    left: 0;
    top: 34px;
    background-size: 100% 100%;
}

.recommend_more_view {
    position: absolute;
    top: 80px;
    right: calc(50% - 600px);
    background: #fff;
    width: 118px;
    line-height: 50px;
    border-radius: 8px;
    color: var(--theme);
}

.recommend_item.animation_box:hover {
    background: linear-gradient( 180deg, #A8E3FF 0%, #FFFFFF 100%);
    position: relative;
    top: -10px;
}

.recommend_item.animation_box:hover .recommend_title {
    color: var(--theme)!important;
}
/* 总盒子 */
.newsList_view {
    width: 100%;
    margin:0;
    padding: 30px 0;
    background: none;
    overflow: hidden;
    position:relative;
    order: 4;
    display:block;
    background: url(http://clfile.zggen.cn/20241207/159103dbfccb413e952de0dd60be9da3.webp);
}
/* 自定义 start*/
.newsList_view .ntitle{
    width: 1200px;
    margin:0 auto;
    text-align: center;
    padding: 0 0 20px;
    display:flex;
    flex-wrap:wrap;
    flex-direction: column;
}
.newsList_view .ntitle .n1{
    display:block;
    font-size: 22px;
    color:#333;
    font-weight:500;
}
.newsList_view .ntitle .n2{
    display:block;
    font-size: 18px;
    line-height:30px;
    color:#888;
    margin-left:5px;
    order:2;
}
.newsList_view .nlist{
    width: 1200px;
    margin:30px auto 0;
    padding: 0 500px 0 0;
    position:relative;
}
.newsList_view .nlist ul{
    margin:0;
    padding:0;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    justify-content: space-between;
}
.newsList_view .nlist ul li{
    width: 100%;
    text-align: left;
    background: #fff;
    border: 0px dashed #aaa;
    cursor:pointer;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    justify-content: space-between;
    margin:0 0 20px;
    border-bottom: 1px dashed #dbd4cd;
    border-radius: 10px;
    padding: 10px;
    height: 115px;
}
.newsList_view .nlist ul li:last-child{
    border-bottom: none;
}
.newsList_view .nlist ul li .tim {
    display: flex;
    flex-wrap: wrap;
    width: 80px;
}
.newsList_view .nlist ul li .tim .t1 {
    width: 100%;
    text-align: center;
    font-size: 32px;
    line-height: 1;
}
.newsList_view .nlist ul li:hover .tim .t1 {
}
.newsList_view .nlist ul li .tim .t2 {
    width: 100%;
    text-align: center;
    line-height: 30px;
}
.newsList_view .nlist ul li:hover .tim .t2 {
}
.newsList_view .nlist ul li .infobox {
    width: calc(100% - 110px);
    flex: 1;
    padding:0 20px 20px;
}
.newsList_view .nlist ul li:hover .infobox {
}
.newsList_view .nlist ul li .infobox .nam {
    font-size: 16px;
    font-weight: 600;
}
.newsList_view .nlist ul li:hover .infobox .nam {
    color:#333;
}
.newsList_view .nlist ul li:hover .infobox .nam{
    color:var(--theme);
}
.newsList_view .nlist ul li .infobox .info {
    font-size: 15px;
    color: #888;
    line-height: 24px;
    height:48px;
    overflow:hidden;
    margin-top: 5px;
}

.newsList_view .nlist ul li .imgbox{
    position:absolute;
    right:0;
    top:0;
    width:480px;
    height: 518px;
}
.newsList_view .nlist ul li .imgbox img{
    width:100%;
    height:100%;
    object-fit: cover;
}

.newsList_view .nmore{
    position:absolute;
    top:60px;
    right:calc((100% - 1180px)/2);
}
/* 自定义 end*/

</style>