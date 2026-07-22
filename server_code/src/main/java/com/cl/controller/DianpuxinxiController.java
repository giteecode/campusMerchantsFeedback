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

import com.cl.entity.DianpuxinxiEntity;
import com.cl.entity.view.DianpuxinxiView;

import com.cl.service.DianpuxinxiService;
import com.cl.service.TokenService;

/**
 * 店铺信息
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
@RestController
@RequestMapping("/dianpuxinxi")
public class DianpuxinxiController {
    @Autowired
    private DianpuxinxiService dianpuxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DianpuxinxiEntity dianpuxinxi,
                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                if(tableName.equals("shangjia")) {
                    dianpuxinxi.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                EntityWrapper<DianpuxinxiEntity> ew = new EntityWrapper<DianpuxinxiEntity>();
                                                                                                                                                                                                    
        
        
        PageUtils page = dianpuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dianpuxinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DianpuxinxiEntity dianpuxinxi,
		HttpServletRequest request){
        EntityWrapper<DianpuxinxiEntity> ew = new EntityWrapper<DianpuxinxiEntity>();

		PageUtils page = dianpuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dianpuxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DianpuxinxiEntity dianpuxinxi){
       	EntityWrapper<DianpuxinxiEntity> ew = new EntityWrapper<DianpuxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dianpuxinxi, MPUtil.camelToSnake("dianpuxinxi")));
        return R.ok().put("data", dianpuxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DianpuxinxiEntity dianpuxinxi){
        EntityWrapper< DianpuxinxiEntity> ew = new EntityWrapper< DianpuxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dianpuxinxi, MPUtil.camelToSnake("dianpuxinxi")));
		DianpuxinxiView dianpuxinxiView =  dianpuxinxiService.selectView(ew);
		return R.ok("查询店铺信息成功").put("data", dianpuxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DianpuxinxiEntity dianpuxinxi = dianpuxinxiService.selectById(id);
		dianpuxinxi = dianpuxinxiService.selectView(new EntityWrapper<DianpuxinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dianpuxinxi,deSens);
        return R.ok().put("data", dianpuxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DianpuxinxiEntity dianpuxinxi = dianpuxinxiService.selectById(id);
		dianpuxinxi = dianpuxinxiService.selectView(new EntityWrapper<DianpuxinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dianpuxinxi,deSens);
        return R.ok().put("data", dianpuxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增店铺信息")
    public R save(@RequestBody DianpuxinxiEntity dianpuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(dianpuxinxi);
        dianpuxinxiService.insert(dianpuxinxi);
        return R.ok().put("data",dianpuxinxi.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增店铺信息")
    @RequestMapping("/add")
    public R add(@RequestBody DianpuxinxiEntity dianpuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(dianpuxinxi);
        dianpuxinxiService.insert(dianpuxinxi);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改店铺信息")
    public R update(@RequestBody DianpuxinxiEntity dianpuxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dianpuxinxi);
        dianpuxinxiService.updateById(dianpuxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除店铺信息")
    public R delete(@RequestBody Long[] ids){
        dianpuxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
