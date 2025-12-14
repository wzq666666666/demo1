package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.WeixiuxiangmuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WeixiuxiangmuView;


/**
 * 维修项目
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface WeixiuxiangmuService extends IService<WeixiuxiangmuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WeixiuxiangmuView> selectListView(QueryWrapper<WeixiuxiangmuEntity> wrapper);
   	
   	WeixiuxiangmuView selectView(@Param("ew") QueryWrapper<WeixiuxiangmuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<WeixiuxiangmuEntity> wrapper);
   	

}

