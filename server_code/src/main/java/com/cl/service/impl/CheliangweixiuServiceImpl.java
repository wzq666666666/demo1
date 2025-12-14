package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CheliangweixiuDao;
import com.cl.entity.CheliangweixiuEntity;
import com.cl.service.CheliangweixiuService;
import com.cl.entity.view.CheliangweixiuView;

@Service("cheliangweixiuService")
public class CheliangweixiuServiceImpl extends ServiceImpl<CheliangweixiuDao, CheliangweixiuEntity> implements CheliangweixiuService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CheliangweixiuEntity> page = baseMapper.selectPage(new Query<CheliangweixiuEntity>(params).getPage(),new QueryWrapper<CheliangweixiuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CheliangweixiuEntity> wrapper) {
        Page<CheliangweixiuEntity> page = baseMapper.selectPage(new Query<CheliangweixiuEntity>(params).getPage(),wrapper);
        Page<CheliangweixiuView> pageVo = (Page<CheliangweixiuView>)page.convert(CheliangweixiuView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CheliangweixiuView> selectListView(QueryWrapper<CheliangweixiuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CheliangweixiuView selectView(QueryWrapper<CheliangweixiuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
