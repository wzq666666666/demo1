package com.cl.dao;

import com.cl.entity.CheliangxinghaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangxinghaoView;


/**
 * 车辆型号
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface CheliangxinghaoDao extends BaseMapper<CheliangxinghaoEntity> {
	
	List<CheliangxinghaoView> selectListView(@Param("ew") QueryWrapper<CheliangxinghaoEntity> wrapper);

	List<CheliangxinghaoView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<CheliangxinghaoEntity> wrapper);
	
	CheliangxinghaoView selectView(@Param("ew") QueryWrapper<CheliangxinghaoEntity> wrapper);


}
