package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CheliangzhifuDao;
import com.cl.entity.CheliangzhifuEntity;
import com.cl.service.CheliangzhifuService;
import com.cl.entity.view.CheliangzhifuView;

@Service("cheliangzhifuService")
public class CheliangzhifuServiceImpl extends ServiceImpl<CheliangzhifuDao, CheliangzhifuEntity> implements CheliangzhifuService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CheliangzhifuEntity> page = baseMapper.selectPage(new Query<CheliangzhifuEntity>(params).getPage(),new QueryWrapper<CheliangzhifuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CheliangzhifuEntity> wrapper) {
        Page<CheliangzhifuEntity> page = baseMapper.selectPage(new Query<CheliangzhifuEntity>(params).getPage(),wrapper);
        Page<CheliangzhifuView> pageVo = (Page<CheliangzhifuView>)page.convert(CheliangzhifuView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CheliangzhifuView> selectListView(QueryWrapper<CheliangzhifuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CheliangzhifuView selectView(QueryWrapper<CheliangzhifuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
