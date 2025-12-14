package com.cl.dao;

import com.cl.entity.CheliangbaoyangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangbaoyangView;


/**
 * 车辆保养
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:34
 */
public interface CheliangbaoyangDao extends BaseMapper<CheliangbaoyangEntity> {
	
	List<CheliangbaoyangView> selectListView(@Param("ew") QueryWrapper<CheliangbaoyangEntity> wrapper);

	List<CheliangbaoyangView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<CheliangbaoyangEntity> wrapper);
	
	CheliangbaoyangView selectView(@Param("ew") QueryWrapper<CheliangbaoyangEntity> wrapper);


}
