package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CheliangweixiuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangweixiuView;


/**
 * 车辆维修
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface CheliangweixiuService extends IService<CheliangweixiuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CheliangweixiuView> selectListView(QueryWrapper<CheliangweixiuEntity> wrapper);
   	
   	CheliangweixiuView selectView(@Param("ew") QueryWrapper<CheliangweixiuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CheliangweixiuEntity> wrapper);
   	

}

