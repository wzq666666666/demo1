package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CheliangyudingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangyudingView;


/**
 * 车辆预定
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface CheliangyudingService extends IService<CheliangyudingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CheliangyudingView> selectListView(QueryWrapper<CheliangyudingEntity> wrapper);
   	
   	CheliangyudingView selectView(@Param("ew") QueryWrapper<CheliangyudingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CheliangyudingEntity> wrapper);
   	

}

