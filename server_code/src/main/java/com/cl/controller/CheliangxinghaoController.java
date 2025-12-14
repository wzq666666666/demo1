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

import com.cl.entity.CheliangxinghaoEntity;
import com.cl.entity.view.CheliangxinghaoView;

import com.cl.service.CheliangxinghaoService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 车辆型号
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@RestController
@RequestMapping("/cheliangxinghao")
public class CheliangxinghaoController {
    @Autowired
    private CheliangxinghaoService cheliangxinghaoService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CheliangxinghaoEntity cheliangxinghao,
                                            HttpServletRequest request){
                                    QueryWrapper<CheliangxinghaoEntity> ew = new QueryWrapper<CheliangxinghaoEntity>();
                                                        
        
        
        PageUtils page = cheliangxinghaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangxinghao), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CheliangxinghaoEntity cheliangxinghao,
		HttpServletRequest request){
        QueryWrapper<CheliangxinghaoEntity> ew = new QueryWrapper<CheliangxinghaoEntity>();

		PageUtils page = cheliangxinghaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangxinghao), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CheliangxinghaoEntity cheliangxinghao){
       	QueryWrapper<CheliangxinghaoEntity> ew = new QueryWrapper<CheliangxinghaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cheliangxinghao, "cheliangxinghao"));
        return R.ok().put("data", cheliangxinghaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CheliangxinghaoEntity cheliangxinghao){
        QueryWrapper< CheliangxinghaoEntity> ew = new QueryWrapper< CheliangxinghaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cheliangxinghao, "cheliangxinghao"));
		CheliangxinghaoView cheliangxinghaoView =  cheliangxinghaoService.selectView(ew);
		return R.ok("查询车辆型号成功").put("data", cheliangxinghaoView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CheliangxinghaoEntity cheliangxinghao = cheliangxinghaoService.getById(id);
		cheliangxinghao = cheliangxinghaoService.selectView(new QueryWrapper<CheliangxinghaoEntity>().eq("id", id));
        return R.ok().put("data", cheliangxinghao);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CheliangxinghaoEntity cheliangxinghao = cheliangxinghaoService.getById(id);
		cheliangxinghao = cheliangxinghaoService.selectView(new QueryWrapper<CheliangxinghaoEntity>().eq("id", id));
        return R.ok().put("data", cheliangxinghao);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CheliangxinghaoEntity cheliangxinghao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangxinghao);
        cheliangxinghaoService.save(cheliangxinghao);
        return R.ok().put("data",cheliangxinghao.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CheliangxinghaoEntity cheliangxinghao, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cheliangxinghao);
        cheliangxinghaoService.save(cheliangxinghao);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CheliangxinghaoEntity cheliangxinghao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangxinghao);
        cheliangxinghaoService.updateById(cheliangxinghao);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cheliangxinghaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
