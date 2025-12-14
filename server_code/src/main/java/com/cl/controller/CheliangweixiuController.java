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

import com.cl.entity.CheliangweixiuEntity;
import com.cl.entity.view.CheliangweixiuView;

import com.cl.service.CheliangweixiuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 车辆维修
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@RestController
@RequestMapping("/cheliangweixiu")
public class CheliangweixiuController {
    @Autowired
    private CheliangweixiuService cheliangweixiuService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CheliangweixiuEntity cheliangweixiu,
                                                                    HttpServletRequest request){
                                    QueryWrapper<CheliangweixiuEntity> ew = new QueryWrapper<CheliangweixiuEntity>();
                                                                                                
        
        
        PageUtils page = cheliangweixiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangweixiu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CheliangweixiuEntity cheliangweixiu,
		HttpServletRequest request){
        QueryWrapper<CheliangweixiuEntity> ew = new QueryWrapper<CheliangweixiuEntity>();

		PageUtils page = cheliangweixiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangweixiu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CheliangweixiuEntity cheliangweixiu){
       	QueryWrapper<CheliangweixiuEntity> ew = new QueryWrapper<CheliangweixiuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cheliangweixiu, "cheliangweixiu"));
        return R.ok().put("data", cheliangweixiuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CheliangweixiuEntity cheliangweixiu){
        QueryWrapper< CheliangweixiuEntity> ew = new QueryWrapper< CheliangweixiuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cheliangweixiu, "cheliangweixiu"));
		CheliangweixiuView cheliangweixiuView =  cheliangweixiuService.selectView(ew);
		return R.ok("查询车辆维修成功").put("data", cheliangweixiuView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CheliangweixiuEntity cheliangweixiu = cheliangweixiuService.getById(id);
		cheliangweixiu = cheliangweixiuService.selectView(new QueryWrapper<CheliangweixiuEntity>().eq("id", id));
        return R.ok().put("data", cheliangweixiu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CheliangweixiuEntity cheliangweixiu = cheliangweixiuService.getById(id);
		cheliangweixiu = cheliangweixiuService.selectView(new QueryWrapper<CheliangweixiuEntity>().eq("id", id));
        return R.ok().put("data", cheliangweixiu);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CheliangweixiuEntity cheliangweixiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangweixiu);
        cheliangweixiuService.save(cheliangweixiu);
        return R.ok().put("data",cheliangweixiu.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CheliangweixiuEntity cheliangweixiu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cheliangweixiu);
        cheliangweixiuService.save(cheliangweixiu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CheliangweixiuEntity cheliangweixiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangweixiu);
        cheliangweixiuService.updateById(cheliangweixiu);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cheliangweixiuService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
