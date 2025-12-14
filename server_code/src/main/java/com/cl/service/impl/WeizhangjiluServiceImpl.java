package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.WeizhangjiluDao;
import com.cl.entity.WeizhangjiluEntity;
import com.cl.service.WeizhangjiluService;
import com.cl.entity.view.WeizhangjiluView;

@Service("weizhangjiluService")
public class WeizhangjiluServiceImpl extends ServiceImpl<WeizhangjiluDao, WeizhangjiluEntity> implements WeizhangjiluService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WeizhangjiluEntity> page = baseMapper.selectPage(new Query<WeizhangjiluEntity>(params).getPage(),new QueryWrapper<WeizhangjiluEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<WeizhangjiluEntity> wrapper) {
        Page<WeizhangjiluEntity> page = baseMapper.selectPage(new Query<WeizhangjiluEntity>(params).getPage(),wrapper);
        Page<WeizhangjiluView> pageVo = (Page<WeizhangjiluView>)page.convert(WeizhangjiluView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<WeizhangjiluView> selectListView(QueryWrapper<WeizhangjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WeizhangjiluView selectView(QueryWrapper<WeizhangjiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
