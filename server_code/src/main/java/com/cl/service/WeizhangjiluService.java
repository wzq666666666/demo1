package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.WeizhangjiluEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WeizhangjiluView;


/**
 * 违章记录
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface WeizhangjiluService extends IService<WeizhangjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WeizhangjiluView> selectListView(QueryWrapper<WeizhangjiluEntity> wrapper);
   	
   	WeizhangjiluView selectView(@Param("ew") QueryWrapper<WeizhangjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<WeizhangjiluEntity> wrapper);
   	

}

