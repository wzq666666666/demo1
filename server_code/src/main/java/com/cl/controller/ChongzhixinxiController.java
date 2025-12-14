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

import com.cl.entity.ChongzhixinxiEntity;
import com.cl.entity.view.ChongzhixinxiView;

import com.cl.service.ChongzhixinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 充值信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-12 12:37:33
 */
@RestController
@RequestMapping("/chongzhixinxi")
public class ChongzhixinxiController {
    @Autowired
    private ChongzhixinxiService chongzhixinxiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChongzhixinxiEntity chongzhixinxi,
                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                        if(tableName.equals("yonghu")) {
                    chongzhixinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                QueryWrapper<ChongzhixinxiEntity> ew = new QueryWrapper<ChongzhixinxiEntity>();
                                                                                                                                                            
        
        
        PageUtils page = chongzhixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongzhixinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChongzhixinxiEntity chongzhixinxi,
		HttpServletRequest request){
        QueryWrapper<ChongzhixinxiEntity> ew = new QueryWrapper<ChongzhixinxiEntity>();

		PageUtils page = chongzhixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongzhixinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChongzhixinxiEntity chongzhixinxi){
       	QueryWrapper<ChongzhixinxiEntity> ew = new QueryWrapper<ChongzhixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chongzhixinxi, "chongzhixinxi"));
        return R.ok().put("data", chongzhixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChongzhixinxiEntity chongzhixinxi){
        QueryWrapper< ChongzhixinxiEntity> ew = new QueryWrapper< ChongzhixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chongzhixinxi, "chongzhixinxi"));
		ChongzhixinxiView chongzhixinxiView =  chongzhixinxiService.selectView(ew);
		return R.ok("查询充值信息成功").put("data", chongzhixinxiView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChongzhixinxiEntity chongzhixinxi = chongzhixinxiService.getById(id);
		chongzhixinxi = chongzhixinxiService.selectView(new QueryWrapper<ChongzhixinxiEntity>().eq("id", id));
        return R.ok().put("data", chongzhixinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChongzhixinxiEntity chongzhixinxi = chongzhixinxiService.getById(id);
		chongzhixinxi = chongzhixinxiService.selectView(new QueryWrapper<ChongzhixinxiEntity>().eq("id", id));
        return R.ok().put("data", chongzhixinxi);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChongzhixinxiEntity chongzhixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chongzhixinxi);
        chongzhixinxiService.save(chongzhixinxi);
        return R.ok().put("data",chongzhixinxi.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChongzhixinxiEntity chongzhixinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chongzhixinxi);
        chongzhixinxiService.save(chongzhixinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChongzhixinxiEntity chongzhixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chongzhixinxi);
        chongzhixinxiService.updateById(chongzhixinxi);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chongzhixinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
