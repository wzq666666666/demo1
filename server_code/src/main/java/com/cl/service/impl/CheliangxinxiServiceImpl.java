package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CheliangxinxiDao;
import com.cl.entity.CheliangxinxiEntity;
import com.cl.service.CheliangxinxiService;
import com.cl.entity.view.CheliangxinxiView;

@Service("cheliangxinxiService")
public class CheliangxinxiServiceImpl extends ServiceImpl<CheliangxinxiDao, CheliangxinxiEntity> implements CheliangxinxiService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CheliangxinxiEntity> page = baseMapper.selectPage(new Query<CheliangxinxiEntity>(params).getPage(),new QueryWrapper<CheliangxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CheliangxinxiEntity> wrapper) {
        Page<CheliangxinxiEntity> page = baseMapper.selectPage(new Query<CheliangxinxiEntity>(params).getPage(),wrapper);
        Page<CheliangxinxiView> pageVo = (Page<CheliangxinxiView>)page.convert(CheliangxinxiView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CheliangxinxiView> selectListView(QueryWrapper<CheliangxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CheliangxinxiView selectView(QueryWrapper<CheliangxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<CheliangxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<CheliangxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<CheliangxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
