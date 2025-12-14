package com.cl.entity.view;

import com.cl.entity.CheliangzhifuEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 车辆支付
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-12 12:37:34
 */
@TableName("cheliangzhifu")
public class CheliangzhifuView  extends CheliangzhifuEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CheliangzhifuView(){
	}
 
 	public CheliangzhifuView(CheliangzhifuEntity cheliangzhifuEntity){
 	try {
			BeanUtils.copyProperties(this, cheliangzhifuEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}



}
