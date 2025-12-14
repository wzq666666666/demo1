package com.cl.dao;

import com.cl.entity.WeizhangjiluEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WeizhangjiluView;


/**
 * 违章记录
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface WeizhangjiluDao extends BaseMapper<WeizhangjiluEntity> {
	
	List<WeizhangjiluView> selectListView(@Param("ew") QueryWrapper<WeizhangjiluEntity> wrapper);

	List<WeizhangjiluView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<WeizhangjiluEntity> wrapper);
	
	WeizhangjiluView selectView(@Param("ew") QueryWrapper<WeizhangjiluEntity> wrapper);


}
