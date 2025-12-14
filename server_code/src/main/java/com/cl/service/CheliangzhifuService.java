package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CheliangzhifuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CheliangzhifuView;


/**
 * 车辆支付
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:34
 */
public interface CheliangzhifuService extends IService<CheliangzhifuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CheliangzhifuView> selectListView(QueryWrapper<CheliangzhifuEntity> wrapper);
   	
   	CheliangzhifuView selectView(@Param("ew") QueryWrapper<CheliangzhifuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CheliangzhifuEntity> wrapper);
   	

}

