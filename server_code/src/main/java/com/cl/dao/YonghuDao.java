package com.cl.dao;

import com.cl.entity.YonghuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YonghuView;


/**
 * 用户
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface YonghuDao extends BaseMapper<YonghuEntity> {
	
	List<YonghuView> selectListView(@Param("ew") QueryWrapper<YonghuEntity> wrapper);

	List<YonghuView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<YonghuEntity> wrapper);
	
	YonghuView selectView(@Param("ew") QueryWrapper<YonghuEntity> wrapper);


}
