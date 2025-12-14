package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CheliangbaoyangEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangbaoyangView;


/**
 * 车辆保养
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:34
 */
public interface CheliangbaoyangService extends IService<CheliangbaoyangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CheliangbaoyangView> selectListView(QueryWrapper<CheliangbaoyangEntity> wrapper);
   	
   	CheliangbaoyangView selectView(@Param("ew") QueryWrapper<CheliangbaoyangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CheliangbaoyangEntity> wrapper);
   	

}

