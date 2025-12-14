package com.cl.dao;

import com.cl.entity.CheliangzhifuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangzhifuView;


/**
 * 车辆支付
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:34
 */
public interface CheliangzhifuDao extends BaseMapper<CheliangzhifuEntity> {
	
	List<CheliangzhifuView> selectListView(@Param("ew") QueryWrapper<CheliangzhifuEntity> wrapper);

	List<CheliangzhifuView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<CheliangzhifuEntity> wrapper);
	
	CheliangzhifuView selectView(@Param("ew") QueryWrapper<CheliangzhifuEntity> wrapper);


}
