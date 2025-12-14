package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CheliangbaoyangDao;
import com.cl.entity.CheliangbaoyangEntity;
import com.cl.service.CheliangbaoyangService;
import com.cl.entity.view.CheliangbaoyangView;

@Service("cheliangbaoyangService")
public class CheliangbaoyangServiceImpl extends ServiceImpl<CheliangbaoyangDao, CheliangbaoyangEntity> implements CheliangbaoyangService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CheliangbaoyangEntity> page = baseMapper.selectPage(new Query<CheliangbaoyangEntity>(params).getPage(),new QueryWrapper<CheliangbaoyangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CheliangbaoyangEntity> wrapper) {
        Page<CheliangbaoyangEntity> page = baseMapper.selectPage(new Query<CheliangbaoyangEntity>(params).getPage(),wrapper);
        Page<CheliangbaoyangView> pageVo = (Page<CheliangbaoyangView>)page.convert(CheliangbaoyangView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CheliangbaoyangView> selectListView(QueryWrapper<CheliangbaoyangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CheliangbaoyangView selectView(QueryWrapper<CheliangbaoyangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
