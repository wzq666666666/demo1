package com.cl.dao;

import com.cl.entity.CheliangweixiuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangweixiuView;


/**
 * 车辆维修
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface CheliangweixiuDao extends BaseMapper<CheliangweixiuEntity> {
	
	List<CheliangweixiuView> selectListView(@Param("ew") QueryWrapper<CheliangweixiuEntity> wrapper);

	List<CheliangweixiuView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<CheliangweixiuEntity> wrapper);
	
	CheliangweixiuView selectView(@Param("ew") QueryWrapper<CheliangweixiuEntity> wrapper);


}
