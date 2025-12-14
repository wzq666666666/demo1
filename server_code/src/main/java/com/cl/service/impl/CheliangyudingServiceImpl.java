package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CheliangyudingDao;
import com.cl.entity.CheliangyudingEntity;
import com.cl.service.CheliangyudingService;
import com.cl.entity.view.CheliangyudingView;

@Service("cheliangyudingService")
public class CheliangyudingServiceImpl extends ServiceImpl<CheliangyudingDao, CheliangyudingEntity> implements CheliangyudingService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CheliangyudingEntity> page = baseMapper.selectPage(new Query<CheliangyudingEntity>(params).getPage(),new QueryWrapper<CheliangyudingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CheliangyudingEntity> wrapper) {
        Page<CheliangyudingEntity> page = baseMapper.selectPage(new Query<CheliangyudingEntity>(params).getPage(),wrapper);
        Page<CheliangyudingView> pageVo = (Page<CheliangyudingView>)page.convert(CheliangyudingView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CheliangyudingView> selectListView(QueryWrapper<CheliangyudingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CheliangyudingView selectView(QueryWrapper<CheliangyudingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
