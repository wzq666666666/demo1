package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CheliangxinghaoDao;
import com.cl.entity.CheliangxinghaoEntity;
import com.cl.service.CheliangxinghaoService;
import com.cl.entity.view.CheliangxinghaoView;

@Service("cheliangxinghaoService")
public class CheliangxinghaoServiceImpl extends ServiceImpl<CheliangxinghaoDao, CheliangxinghaoEntity> implements CheliangxinghaoService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CheliangxinghaoEntity> page = baseMapper.selectPage(new Query<CheliangxinghaoEntity>(params).getPage(),new QueryWrapper<CheliangxinghaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CheliangxinghaoEntity> wrapper) {
        Page<CheliangxinghaoEntity> page = baseMapper.selectPage(new Query<CheliangxinghaoEntity>(params).getPage(),wrapper);
        Page<CheliangxinghaoView> pageVo = (Page<CheliangxinghaoView>)page.convert(CheliangxinghaoView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CheliangxinghaoView> selectListView(QueryWrapper<CheliangxinghaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CheliangxinghaoView selectView(QueryWrapper<CheliangxinghaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
