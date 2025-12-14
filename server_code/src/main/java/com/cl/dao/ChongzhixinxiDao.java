package com.cl.dao;

import com.cl.entity.ChongzhixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongzhixinxiView;


/**
 * 充值信息
 * 
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface ChongzhixinxiDao extends BaseMapper<ChongzhixinxiEntity> {
	
	List<ChongzhixinxiView> selectListView(@Param("ew") QueryWrapper<ChongzhixinxiEntity> wrapper);

	List<ChongzhixinxiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<ChongzhixinxiEntity> wrapper);
	
	ChongzhixinxiView selectView(@Param("ew") QueryWrapper<ChongzhixinxiEntity> wrapper);


}
