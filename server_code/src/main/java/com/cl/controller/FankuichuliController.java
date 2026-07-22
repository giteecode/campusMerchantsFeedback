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

import com.cl.entity.FankuichuliEntity;
import com.cl.entity.view.FankuichuliView;

import com.cl.service.FankuichuliService;
import com.cl.service.TokenService;

/**
 * 反馈处理
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
@RestController
@RequestMapping("/fankuichuli")
public class FankuichuliController {
    @Autowired
    private FankuichuliService fankuichuliService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FankuichuliEntity fankuichuli,
                                                                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                    if(tableName.equals("yonghu")) {
                    fankuichuli.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                        if(tableName.equals("shangjia")) {
                    fankuichuli.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                    EntityWrapper<FankuichuliEntity> ew = new EntityWrapper<FankuichuliEntity>();
                                                                                                                                                                                                                                                                                                        
        
        
        PageUtils page = fankuichuliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fankuichuli), params), params));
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
    public R list(@RequestParam Map<String, Object> params,FankuichuliEntity fankuichuli,
		HttpServletRequest request){
        EntityWrapper<FankuichuliEntity> ew = new EntityWrapper<FankuichuliEntity>();

		PageUtils page = fankuichuliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fankuichuli), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FankuichuliEntity fankuichuli){
       	EntityWrapper<FankuichuliEntity> ew = new EntityWrapper<FankuichuliEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fankuichuli, MPUtil.camelToSnake("fankuichuli")));
        return R.ok().put("data", fankuichuliService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FankuichuliEntity fankuichuli){
        EntityWrapper< FankuichuliEntity> ew = new EntityWrapper< FankuichuliEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fankuichuli, MPUtil.camelToSnake("fankuichuli")));
		FankuichuliView fankuichuliView =  fankuichuliService.selectView(ew);
		return R.ok("查询反馈处理成功").put("data", fankuichuliView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FankuichuliEntity fankuichuli = fankuichuliService.selectById(id);
		fankuichuli = fankuichuliService.selectView(new EntityWrapper<FankuichuliEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fankuichuli,deSens);
        return R.ok().put("data", fankuichuli);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FankuichuliEntity fankuichuli = fankuichuliService.selectById(id);
		fankuichuli = fankuichuliService.selectView(new EntityWrapper<FankuichuliEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fankuichuli,deSens);
        return R.ok().put("data", fankuichuli);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增反馈处理")
    public R save(@RequestBody FankuichuliEntity fankuichuli, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fankuichuli);
        fankuichuliService.insert(fankuichuli);
        return R.ok().put("data",fankuichuli.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增反馈处理")
    @RequestMapping("/add")
    public R add(@RequestBody FankuichuliEntity fankuichuli, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fankuichuli);
        fankuichuliService.insert(fankuichuli);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改反馈处理")
    public R update(@RequestBody FankuichuliEntity fankuichuli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fankuichuli);
        fankuichuliService.updateById(fankuichuli);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除反馈处理")
    public R delete(@RequestBody Long[] ids){
        fankuichuliService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
