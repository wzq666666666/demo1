package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.WeixiuxiangmuEntity;
import com.cl.entity.view.WeixiuxiangmuView;

import com.cl.service.WeixiuxiangmuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 维修项目
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@RestController
@RequestMapping("/weixiuxiangmu")
public class WeixiuxiangmuController {
    @Autowired
    private WeixiuxiangmuService weixiuxiangmuService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WeixiuxiangmuEntity weixiuxiangmu,
                                            HttpServletRequest request){
                                    QueryWrapper<WeixiuxiangmuEntity> ew = new QueryWrapper<WeixiuxiangmuEntity>();
                                                        
        
        
        PageUtils page = weixiuxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, weixiuxiangmu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WeixiuxiangmuEntity weixiuxiangmu,
		HttpServletRequest request){
        QueryWrapper<WeixiuxiangmuEntity> ew = new QueryWrapper<WeixiuxiangmuEntity>();

		PageUtils page = weixiuxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, weixiuxiangmu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WeixiuxiangmuEntity weixiuxiangmu){
       	QueryWrapper<WeixiuxiangmuEntity> ew = new QueryWrapper<WeixiuxiangmuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( weixiuxiangmu, "weixiuxiangmu"));
        return R.ok().put("data", weixiuxiangmuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WeixiuxiangmuEntity weixiuxiangmu){
        QueryWrapper< WeixiuxiangmuEntity> ew = new QueryWrapper< WeixiuxiangmuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( weixiuxiangmu, "weixiuxiangmu"));
		WeixiuxiangmuView weixiuxiangmuView =  weixiuxiangmuService.selectView(ew);
		return R.ok("查询维修项目成功").put("data", weixiuxiangmuView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WeixiuxiangmuEntity weixiuxiangmu = weixiuxiangmuService.getById(id);
		weixiuxiangmu = weixiuxiangmuService.selectView(new QueryWrapper<WeixiuxiangmuEntity>().eq("id", id));
        return R.ok().put("data", weixiuxiangmu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WeixiuxiangmuEntity weixiuxiangmu = weixiuxiangmuService.getById(id);
		weixiuxiangmu = weixiuxiangmuService.selectView(new QueryWrapper<WeixiuxiangmuEntity>().eq("id", id));
        return R.ok().put("data", weixiuxiangmu);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WeixiuxiangmuEntity weixiuxiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(weixiuxiangmu);
        weixiuxiangmuService.save(weixiuxiangmu);
        return R.ok().put("data",weixiuxiangmu.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody WeixiuxiangmuEntity weixiuxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(weixiuxiangmu);
        weixiuxiangmuService.save(weixiuxiangmu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WeixiuxiangmuEntity weixiuxiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(weixiuxiangmu);
        weixiuxiangmuService.updateById(weixiuxiangmu);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        weixiuxiangmuService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
