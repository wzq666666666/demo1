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

import com.cl.entity.CheliangyudingEntity;
import com.cl.entity.view.CheliangyudingView;

import com.cl.service.CheliangyudingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 车辆预定
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@RestController
@RequestMapping("/cheliangyuding")
public class CheliangyudingController {
    @Autowired
    private CheliangyudingService cheliangyudingService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CheliangyudingEntity cheliangyuding,
                                                                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    cheliangyuding.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                        QueryWrapper<CheliangyudingEntity> ew = new QueryWrapper<CheliangyudingEntity>();
                                                                                                                                                                                                                                                                                                                                                
        
        
        PageUtils page = cheliangyudingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangyuding), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CheliangyudingEntity cheliangyuding,
		HttpServletRequest request){
        QueryWrapper<CheliangyudingEntity> ew = new QueryWrapper<CheliangyudingEntity>();

		PageUtils page = cheliangyudingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheliangyuding), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CheliangyudingEntity cheliangyuding){
       	QueryWrapper<CheliangyudingEntity> ew = new QueryWrapper<CheliangyudingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cheliangyuding, "cheliangyuding"));
        return R.ok().put("data", cheliangyudingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CheliangyudingEntity cheliangyuding){
        QueryWrapper< CheliangyudingEntity> ew = new QueryWrapper< CheliangyudingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cheliangyuding, "cheliangyuding"));
		CheliangyudingView cheliangyudingView =  cheliangyudingService.selectView(ew);
		return R.ok("查询车辆预定成功").put("data", cheliangyudingView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CheliangyudingEntity cheliangyuding = cheliangyudingService.getById(id);
		cheliangyuding = cheliangyudingService.selectView(new QueryWrapper<CheliangyudingEntity>().eq("id", id));
        return R.ok().put("data", cheliangyuding);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CheliangyudingEntity cheliangyuding = cheliangyudingService.getById(id);
		cheliangyuding = cheliangyudingService.selectView(new QueryWrapper<CheliangyudingEntity>().eq("id", id));
        return R.ok().put("data", cheliangyuding);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CheliangyudingEntity cheliangyuding, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangyuding);
        cheliangyudingService.save(cheliangyuding);
        return R.ok().put("data",cheliangyuding.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CheliangyudingEntity cheliangyuding, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cheliangyuding);
        cheliangyudingService.save(cheliangyuding);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CheliangyudingEntity cheliangyuding, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cheliangyuding);
        cheliangyudingService.updateById(cheliangyuding);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<CheliangyudingEntity> list = new ArrayList<CheliangyudingEntity>();
        for(Long id : ids) {
            CheliangyudingEntity cheliangyuding = cheliangyudingService.getById(id);
            cheliangyuding.setSfsh(sfsh);
            cheliangyuding.setShhf(shhf);
            list.add(cheliangyuding);
        }
        cheliangyudingService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cheliangyudingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
