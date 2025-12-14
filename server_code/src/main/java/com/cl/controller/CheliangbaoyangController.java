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

import com.cl.entity.CheliangbaoyangEntity;
import com.cl.entity.view.CheliangbaoyangView;

import com.cl.service.CheliangbaoyangService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 车辆保养
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:34
 */
@RestController
@RequestMapping("/cheliangbaoyang")
public class CheliangbaoyangController {
    @Autowired
    private CheliangbaoyangService cheliangbaoyangService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CheliangbaoyangEntity cheliangbaoyang,
                                                                                        @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baoyangshijianstart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baoyangshijianend,
                                            HttpServletRequest request){
                                    QueryWrapper<CheliangbaoyangEntity> ew = new QueryWrapper<CheliangbaoyangEntity>();
                                                                                                                            if(baoyangshijianstart!=null) ew.ge("baoyangshijian", baoyangshijianstart);
                    if(baoyangshijianend!=null) ew.le("baoyangshijian", baoyangshijianend);
                                                        
        
        
        PageUtils page = cheliangbaoyangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangbaoyang), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CheliangbaoyangEntity cheliangbaoyang,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baoyangshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baoyangshijianend,
		HttpServletRequest request){
        QueryWrapper<CheliangbaoyangEntity> ew = new QueryWrapper<CheliangbaoyangEntity>();
                if(baoyangshijianstart!=null) ew.ge("baoyangshijian", baoyangshijianstart);
                if(baoyangshijianend!=null) ew.le("baoyangshijian", baoyangshijianend);

		PageUtils page = cheliangbaoyangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangbaoyang), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CheliangbaoyangEntity cheliangbaoyang){
       	QueryWrapper<CheliangbaoyangEntity> ew = new QueryWrapper<CheliangbaoyangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cheliangbaoyang, "cheliangbaoyang"));
        return R.ok().put("data", cheliangbaoyangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CheliangbaoyangEntity cheliangbaoyang){
        QueryWrapper< CheliangbaoyangEntity> ew = new QueryWrapper< CheliangbaoyangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cheliangbaoyang, "cheliangbaoyang"));
		CheliangbaoyangView cheliangbaoyangView =  cheliangbaoyangService.selectView(ew);
		return R.ok("查询车辆保养成功").put("data", cheliangbaoyangView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CheliangbaoyangEntity cheliangbaoyang = cheliangbaoyangService.getById(id);
		cheliangbaoyang = cheliangbaoyangService.selectView(new QueryWrapper<CheliangbaoyangEntity>().eq("id", id));
        return R.ok().put("data", cheliangbaoyang);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CheliangbaoyangEntity cheliangbaoyang = cheliangbaoyangService.getById(id);
		cheliangbaoyang = cheliangbaoyangService.selectView(new QueryWrapper<CheliangbaoyangEntity>().eq("id", id));
        return R.ok().put("data", cheliangbaoyang);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CheliangbaoyangEntity cheliangbaoyang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangbaoyang);
        cheliangbaoyangService.save(cheliangbaoyang);
        return R.ok().put("data",cheliangbaoyang.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CheliangbaoyangEntity cheliangbaoyang, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cheliangbaoyang);
        cheliangbaoyangService.save(cheliangbaoyang);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CheliangbaoyangEntity cheliangbaoyang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangbaoyang);
        cheliangbaoyangService.updateById(cheliangbaoyang);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cheliangbaoyangService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
