package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.YonghuDao;
import com.cl.entity.YonghuEntity;
import com.cl.service.YonghuService;
import com.cl.entity.view.YonghuView;

@Service("yonghuService")
public class YonghuServiceImpl extends ServiceImpl<YonghuDao, YonghuEntity> implements YonghuService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YonghuEntity> page = baseMapper.selectPage(new Query<YonghuEntity>(params).getPage(),new QueryWrapper<YonghuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<YonghuEntity> wrapper) {
        Page<YonghuEntity> page = baseMapper.selectPage(new Query<YonghuEntity>(params).getPage(),wrapper);
        Page<YonghuView> pageVo = (Page<YonghuView>)page.convert(YonghuView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<YonghuView> selectListView(QueryWrapper<YonghuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YonghuView selectView(QueryWrapper<YonghuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
