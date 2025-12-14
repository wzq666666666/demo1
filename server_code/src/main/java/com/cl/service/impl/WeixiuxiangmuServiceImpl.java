package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.WeixiuxiangmuDao;
import com.cl.entity.WeixiuxiangmuEntity;
import com.cl.service.WeixiuxiangmuService;
import com.cl.entity.view.WeixiuxiangmuView;

@Service("weixiuxiangmuService")
public class WeixiuxiangmuServiceImpl extends ServiceImpl<WeixiuxiangmuDao, WeixiuxiangmuEntity> implements WeixiuxiangmuService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WeixiuxiangmuEntity> page = baseMapper.selectPage(new Query<WeixiuxiangmuEntity>(params).getPage(),new QueryWrapper<WeixiuxiangmuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<WeixiuxiangmuEntity> wrapper) {
        Page<WeixiuxiangmuEntity> page = baseMapper.selectPage(new Query<WeixiuxiangmuEntity>(params).getPage(),wrapper);
        Page<WeixiuxiangmuView> pageVo = (Page<WeixiuxiangmuView>)page.convert(WeixiuxiangmuView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<WeixiuxiangmuView> selectListView(QueryWrapper<WeixiuxiangmuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WeixiuxiangmuView selectView(QueryWrapper<WeixiuxiangmuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
