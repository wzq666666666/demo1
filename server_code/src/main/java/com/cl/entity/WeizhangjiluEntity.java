package com.cl.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;


/**
 * 违章记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@TableName("weizhangjilu")
public class WeizhangjiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public WeizhangjiluEntity() {
		
	}
	
	public WeizhangjiluEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 违章时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date weizhangshijian;
	
	/**
	 * 违章地点
	 */
					
	private String weizhangdidian;
	
	/**
	 * 违章行为
	 */
					
	private String weizhangxingwei;
	
	/**
	 * 罚款金额
	 */
					
	private Double fakuanjine;
	
	/**
	 * 汽车编号
	 */
					
	private String qichebianhao;
	
	/**
	 * 账号
	 */
					
	private String zhanghao;
	
	/**
	 * 是否支付
	 */
					
	private String ispay;
	
	/**
	 * 违章扣分
	 */
					
	private Integer weizhangkoufen;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：违章时间
	 */
	public void setWeizhangshijian(Date weizhangshijian) {
		this.weizhangshijian = weizhangshijian;
	}
	/**
	 * 获取：违章时间
	 */
	public Date getWeizhangshijian() {
		return weizhangshijian;
	}
	/**
	 * 设置：违章地点
	 */
	public void setWeizhangdidian(String weizhangdidian) {
		this.weizhangdidian = weizhangdidian;
	}
	/**
	 * 获取：违章地点
	 */
	public String getWeizhangdidian() {
		return weizhangdidian;
	}
	/**
	 * 设置：违章行为
	 */
	public void setWeizhangxingwei(String weizhangxingwei) {
		this.weizhangxingwei = weizhangxingwei;
	}
	/**
	 * 获取：违章行为
	 */
	public String getWeizhangxingwei() {
		return weizhangxingwei;
	}
	/**
	 * 设置：罚款金额
	 */
	public void setFakuanjine(Double fakuanjine) {
		this.fakuanjine = fakuanjine;
	}
	/**
	 * 获取：罚款金额
	 */
	public Double getFakuanjine() {
		return fakuanjine;
	}
	/**
	 * 设置：汽车编号
	 */
	public void setQichebianhao(String qichebianhao) {
		this.qichebianhao = qichebianhao;
	}
	/**
	 * 获取：汽车编号
	 */
	public String getQichebianhao() {
		return qichebianhao;
	}
	/**
	 * 设置：账号
	 */
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
	/**
	 * 设置：是否支付
	 */
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}
	/**
	 * 获取：是否支付
	 */
	public String getIspay() {
		return ispay;
	}
	/**
	 * 设置：违章扣分
	 */
	public void setWeizhangkoufen(Integer weizhangkoufen) {
		this.weizhangkoufen = weizhangkoufen;
	}
	/**
	 * 获取：违章扣分
	 */
	public Integer getWeizhangkoufen() {
		return weizhangkoufen;
	}

}
