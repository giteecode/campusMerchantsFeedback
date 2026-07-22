package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.*;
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
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.DianpuleixingEntity;
import com.cl.entity.view.DianpuleixingView;

import com.cl.service.DianpuleixingService;
import com.cl.service.TokenService;

/**
 * 店铺类型
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
@RestController
@RequestMapping("/dianpuleixing")
public class DianpuleixingController {
    @Autowired
    private DianpuleixingService dianpuleixingService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DianpuleixingEntity dianpuleixing,
                                            HttpServletRequest request){
                                    EntityWrapper<DianpuleixingEntity> ew = new EntityWrapper<DianpuleixingEntity>();
                                                        
        
        
        PageUtils page = dianpuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dianpuleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
                                    //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DianpuleixingEntity dianpuleixing,
		HttpServletRequest request){
        EntityWrapper<DianpuleixingEntity> ew = new EntityWrapper<DianpuleixingEntity>();

		PageUtils page = dianpuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dianpuleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DianpuleixingEntity dianpuleixing){
       	EntityWrapper<DianpuleixingEntity> ew = new EntityWrapper<DianpuleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dianpuleixing, MPUtil.camelToSnake("dianpuleixing")));
        return R.ok().put("data", dianpuleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DianpuleixingEntity dianpuleixing){
        EntityWrapper< DianpuleixingEntity> ew = new EntityWrapper< DianpuleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dianpuleixing, MPUtil.camelToSnake("dianpuleixing")));
		DianpuleixingView dianpuleixingView =  dianpuleixingService.selectView(ew);
		return R.ok("查询店铺类型成功").put("data", dianpuleixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DianpuleixingEntity dianpuleixing = dianpuleixingService.selectById(id);
		dianpuleixing = dianpuleixingService.selectView(new EntityWrapper<DianpuleixingEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dianpuleixing,deSens);
        return R.ok().put("data", dianpuleixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DianpuleixingEntity dianpuleixing = dianpuleixingService.selectById(id);
		dianpuleixing = dianpuleixingService.selectView(new EntityWrapper<DianpuleixingEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dianpuleixing,deSens);
        return R.ok().put("data", dianpuleixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增店铺类型")
    public R save(@RequestBody DianpuleixingEntity dianpuleixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(dianpuleixing);
        dianpuleixingService.insert(dianpuleixing);
        return R.ok().put("data",dianpuleixing.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增店铺类型")
    @RequestMapping("/add")
    public R add(@RequestBody DianpuleixingEntity dianpuleixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(dianpuleixing);
        dianpuleixingService.insert(dianpuleixing);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改店铺类型")
    public R update(@RequestBody DianpuleixingEntity dianpuleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dianpuleixing);
        dianpuleixingService.updateById(dianpuleixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除店铺类型")
    public R delete(@RequestBody Long[] ids){
        dianpuleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
