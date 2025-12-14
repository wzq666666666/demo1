package com.cl.entity.view;

import com.cl.entity.CheliangyudingEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 车辆预定
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@TableName("cheliangyuding")
public class CheliangyudingView  extends CheliangyudingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CheliangyudingView(){
	}
 
 	public CheliangyudingView(CheliangyudingEntity cheliangyudingEntity){
 	try {
			BeanUtils.copyProperties(this, cheliangyudingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}



}
