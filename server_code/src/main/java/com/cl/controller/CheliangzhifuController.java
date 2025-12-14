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

import com.cl.entity.CheliangzhifuEntity;
import com.cl.entity.view.CheliangzhifuView;

import com.cl.service.CheliangzhifuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 车辆支付
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:34
 */
@RestController
@RequestMapping("/cheliangzhifu")
public class CheliangzhifuController {
    @Autowired
    private CheliangzhifuService cheliangzhifuService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CheliangzhifuEntity cheliangzhifu,
                                                                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    cheliangzhifu.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                    QueryWrapper<CheliangzhifuEntity> ew = new QueryWrapper<CheliangzhifuEntity>();
                                                                                                                                                                                                                                                                                    
        
        
        PageUtils page = cheliangzhifuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangzhifu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CheliangzhifuEntity cheliangzhifu,
		HttpServletRequest request){
        QueryWrapper<CheliangzhifuEntity> ew = new QueryWrapper<CheliangzhifuEntity>();

		PageUtils page = cheliangzhifuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangzhifu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CheliangzhifuEntity cheliangzhifu){
       	QueryWrapper<CheliangzhifuEntity> ew = new QueryWrapper<CheliangzhifuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cheliangzhifu, "cheliangzhifu"));
        return R.ok().put("data", cheliangzhifuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CheliangzhifuEntity cheliangzhifu){
        QueryWrapper< CheliangzhifuEntity> ew = new QueryWrapper< CheliangzhifuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cheliangzhifu, "cheliangzhifu"));
		CheliangzhifuView cheliangzhifuView =  cheliangzhifuService.selectView(ew);
		return R.ok("查询车辆支付成功").put("data", cheliangzhifuView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CheliangzhifuEntity cheliangzhifu = cheliangzhifuService.getById(id);
		cheliangzhifu = cheliangzhifuService.selectView(new QueryWrapper<CheliangzhifuEntity>().eq("id", id));
        return R.ok().put("data", cheliangzhifu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CheliangzhifuEntity cheliangzhifu = cheliangzhifuService.getById(id);
		cheliangzhifu = cheliangzhifuService.selectView(new QueryWrapper<CheliangzhifuEntity>().eq("id", id));
        return R.ok().put("data", cheliangzhifu);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CheliangzhifuEntity cheliangzhifu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangzhifu);
        cheliangzhifuService.save(cheliangzhifu);
        return R.ok().put("data",cheliangzhifu.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CheliangzhifuEntity cheliangzhifu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cheliangzhifu);
        cheliangzhifuService.save(cheliangzhifu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CheliangzhifuEntity cheliangzhifu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangzhifu);
        cheliangzhifuService.updateById(cheliangzhifu);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cheliangzhifuService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
