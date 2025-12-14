package com.cl.dao;

import com.cl.entity.WeixiuxiangmuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WeixiuxiangmuView;


/**
 * 维修项目
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface WeixiuxiangmuDao extends BaseMapper<WeixiuxiangmuEntity> {
	
	List<WeixiuxiangmuView> selectListView(@Param("ew") QueryWrapper<WeixiuxiangmuEntity> wrapper);

	List<WeixiuxiangmuView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<WeixiuxiangmuEntity> wrapper);
	
	WeixiuxiangmuView selectView(@Param("ew") QueryWrapper<WeixiuxiangmuEntity> wrapper);


}
