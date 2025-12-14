package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CheliangxinghaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangxinghaoView;


/**
 * 车辆型号
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface CheliangxinghaoService extends IService<CheliangxinghaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CheliangxinghaoView> selectListView(QueryWrapper<CheliangxinghaoEntity> wrapper);
   	
   	CheliangxinghaoView selectView(@Param("ew") QueryWrapper<CheliangxinghaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CheliangxinghaoEntity> wrapper);
   	

}

