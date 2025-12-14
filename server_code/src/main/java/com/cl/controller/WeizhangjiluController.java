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

import com.cl.entity.WeizhangjiluEntity;
import com.cl.entity.view.WeizhangjiluView;

import com.cl.service.WeizhangjiluService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 违章记录
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@RestController
@RequestMapping("/weizhangjilu")
public class WeizhangjiluController {
    @Autowired
    private WeizhangjiluService weizhangjiluService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WeizhangjiluEntity weizhangjilu,
                                            @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date weizhangshijianstart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date weizhangshijianend,
                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                        if(tableName.equals("yonghu")) {
                    weizhangjilu.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        QueryWrapper<WeizhangjiluEntity> ew = new QueryWrapper<WeizhangjiluEntity>();
                                                        if(weizhangshijianstart!=null) ew.ge("weizhangshijian", weizhangshijianstart);
                    if(weizhangshijianend!=null) ew.le("weizhangshijian", weizhangshijianend);
                                                                                                                                                                                                            
        
        
        PageUtils page = weizhangjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, weizhangjilu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WeizhangjiluEntity weizhangjilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date weizhangshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date weizhangshijianend,
		HttpServletRequest request){
        QueryWrapper<WeizhangjiluEntity> ew = new QueryWrapper<WeizhangjiluEntity>();
                if(weizhangshijianstart!=null) ew.ge("weizhangshijian", weizhangshijianstart);
                if(weizhangshijianend!=null) ew.le("weizhangshijian", weizhangshijianend);

		PageUtils page = weizhangjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, weizhangjilu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WeizhangjiluEntity weizhangjilu){
       	QueryWrapper<WeizhangjiluEntity> ew = new QueryWrapper<WeizhangjiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( weizhangjilu, "weizhangjilu"));
        return R.ok().put("data", weizhangjiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WeizhangjiluEntity weizhangjilu){
        QueryWrapper< WeizhangjiluEntity> ew = new QueryWrapper< WeizhangjiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( weizhangjilu, "weizhangjilu"));
		WeizhangjiluView weizhangjiluView =  weizhangjiluService.selectView(ew);
		return R.ok("查询违章记录成功").put("data", weizhangjiluView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WeizhangjiluEntity weizhangjilu = weizhangjiluService.getById(id);
		weizhangjilu = weizhangjiluService.selectView(new QueryWrapper<WeizhangjiluEntity>().eq("id", id));
        return R.ok().put("data", weizhangjilu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WeizhangjiluEntity weizhangjilu = weizhangjiluService.getById(id);
		weizhangjilu = weizhangjiluService.selectView(new QueryWrapper<WeizhangjiluEntity>().eq("id", id));
        return R.ok().put("data", weizhangjilu);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WeizhangjiluEntity weizhangjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(weizhangjilu);
        weizhangjiluService.save(weizhangjilu);
        return R.ok().put("data",weizhangjilu.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody WeizhangjiluEntity weizhangjilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(weizhangjilu);
        weizhangjiluService.save(weizhangjilu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WeizhangjiluEntity weizhangjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(weizhangjilu);
        weizhangjiluService.updateById(weizhangjilu);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        weizhangjiluService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
