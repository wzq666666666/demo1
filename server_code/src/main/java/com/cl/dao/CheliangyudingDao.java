package com.cl.dao;

import com.cl.entity.CheliangyudingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangyudingView;


/**
 * 车辆预定
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface CheliangyudingDao extends BaseMapper<CheliangyudingEntity> {
	
	List<CheliangyudingView> selectListView(@Param("ew") QueryWrapper<CheliangyudingEntity> wrapper);

	List<CheliangyudingView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<CheliangyudingEntity> wrapper);
	
	CheliangyudingView selectView(@Param("ew") QueryWrapper<CheliangyudingEntity> wrapper);


}
