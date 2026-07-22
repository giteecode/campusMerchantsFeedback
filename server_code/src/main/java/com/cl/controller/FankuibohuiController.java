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

import com.cl.entity.FankuibohuiEntity;
import com.cl.entity.view.FankuibohuiView;

import com.cl.service.FankuibohuiService;
import com.cl.service.TokenService;

/**
 * 反馈驳回
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
@RestController
@RequestMapping("/fankuibohui")
public class FankuibohuiController {
    @Autowired
    private FankuibohuiService fankuibohuiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FankuibohuiEntity fankuibohui,
                                                                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                    if(tableName.equals("yonghu")) {
                    fankuibohui.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                        if(tableName.equals("shangjia")) {
                    fankuibohui.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                EntityWrapper<FankuibohuiEntity> ew = new EntityWrapper<FankuibohuiEntity>();
                                                                                                                                                                                                                                                                                                                            
        
        
        PageUtils page = fankuibohuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fankuibohui), params), params));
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
    public R list(@RequestParam Map<String, Object> params,FankuibohuiEntity fankuibohui,
		HttpServletRequest request){
        EntityWrapper<FankuibohuiEntity> ew = new EntityWrapper<FankuibohuiEntity>();

		PageUtils page = fankuibohuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fankuibohui), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FankuibohuiEntity fankuibohui){
       	EntityWrapper<FankuibohuiEntity> ew = new EntityWrapper<FankuibohuiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fankuibohui, MPUtil.camelToSnake("fankuibohui")));
        return R.ok().put("data", fankuibohuiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FankuibohuiEntity fankuibohui){
        EntityWrapper< FankuibohuiEntity> ew = new EntityWrapper< FankuibohuiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fankuibohui, MPUtil.camelToSnake("fankuibohui")));
		FankuibohuiView fankuibohuiView =  fankuibohuiService.selectView(ew);
		return R.ok("查询反馈驳回成功").put("data", fankuibohuiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FankuibohuiEntity fankuibohui = fankuibohuiService.selectById(id);
		fankuibohui = fankuibohuiService.selectView(new EntityWrapper<FankuibohuiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fankuibohui,deSens);
        return R.ok().put("data", fankuibohui);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FankuibohuiEntity fankuibohui = fankuibohuiService.selectById(id);
		fankuibohui = fankuibohuiService.selectView(new EntityWrapper<FankuibohuiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fankuibohui,deSens);
        return R.ok().put("data", fankuibohui);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增反馈驳回")
    public R save(@RequestBody FankuibohuiEntity fankuibohui, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fankuibohui);
        fankuibohuiService.insert(fankuibohui);
        return R.ok().put("data",fankuibohui.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增反馈驳回")
    @RequestMapping("/add")
    public R add(@RequestBody FankuibohuiEntity fankuibohui, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fankuibohui);
        fankuibohuiService.insert(fankuibohui);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改反馈驳回")
    public R update(@RequestBody FankuibohuiEntity fankuibohui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fankuibohui);
        fankuibohuiService.updateById(fankuibohui);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除反馈驳回")
    public R delete(@RequestBody Long[] ids){
        fankuibohuiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
