package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChongzhixinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongzhixinxiView;


/**
 * 充值信息
 *
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
public interface ChongzhixinxiService extends IService<ChongzhixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChongzhixinxiView> selectListView(QueryWrapper<ChongzhixinxiEntity> wrapper);
   	
   	ChongzhixinxiView selectView(@Param("ew") QueryWrapper<ChongzhixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChongzhixinxiEntity> wrapper);
   	

}

