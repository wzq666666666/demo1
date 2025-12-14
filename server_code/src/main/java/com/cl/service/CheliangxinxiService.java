package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CheliangxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangxinxiView;


/**
 * 车辆信息
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface CheliangxinxiService extends IService<CheliangxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CheliangxinxiView> selectListView(QueryWrapper<CheliangxinxiEntity> wrapper);
   	
   	CheliangxinxiView selectView(@Param("ew") QueryWrapper<CheliangxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CheliangxinxiEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<CheliangxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<CheliangxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<CheliangxinxiEntity> wrapper);



}

