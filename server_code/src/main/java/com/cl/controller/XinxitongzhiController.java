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

import com.cl.entity.XinxitongzhiEntity;
import com.cl.entity.view.XinxitongzhiView;

import com.cl.service.XinxitongzhiService;
import com.cl.service.TokenService;

/**
 * 信息通知
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
@RestController
@RequestMapping("/xinxitongzhi")
public class XinxitongzhiController {
    @Autowired
    private XinxitongzhiService xinxitongzhiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XinxitongzhiEntity xinxitongzhi,
                                                                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tongzhishijianStart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tongzhishijianEnd,
                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                            if(tableName.equals("yonghu")) {
                    xinxitongzhi.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                    if(tableName.equals("shangjia")) {
                    xinxitongzhi.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<XinxitongzhiEntity> ew = new EntityWrapper<XinxitongzhiEntity>();
                                                                                                if(tongzhishijianStart!=null) ew.ge("tongzhishijian", tongzhishijianStart);
                    if(tongzhishijianEnd!=null) ew.le("tongzhishijian", tongzhishijianEnd);
                                                                                                
        
        
        PageUtils page = xinxitongzhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xinxitongzhi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,XinxitongzhiEntity xinxitongzhi,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tongzhishijianStart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tongzhishijianEnd,
		HttpServletRequest request){
        EntityWrapper<XinxitongzhiEntity> ew = new EntityWrapper<XinxitongzhiEntity>();
                if(tongzhishijianStart!=null) ew.ge("tongzhishijian", tongzhishijianStart);
                if(tongzhishijianEnd!=null) ew.le("tongzhishijian", tongzhishijianEnd);

		PageUtils page = xinxitongzhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xinxitongzhi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XinxitongzhiEntity xinxitongzhi){
       	EntityWrapper<XinxitongzhiEntity> ew = new EntityWrapper<XinxitongzhiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xinxitongzhi, MPUtil.camelToSnake("xinxitongzhi")));
        return R.ok().put("data", xinxitongzhiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XinxitongzhiEntity xinxitongzhi){
        EntityWrapper< XinxitongzhiEntity> ew = new EntityWrapper< XinxitongzhiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xinxitongzhi, MPUtil.camelToSnake("xinxitongzhi")));
		XinxitongzhiView xinxitongzhiView =  xinxitongzhiService.selectView(ew);
		return R.ok("查询信息通知成功").put("data", xinxitongzhiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XinxitongzhiEntity xinxitongzhi = xinxitongzhiService.selectById(id);
		xinxitongzhi = xinxitongzhiService.selectView(new EntityWrapper<XinxitongzhiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xinxitongzhi,deSens);
        return R.ok().put("data", xinxitongzhi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XinxitongzhiEntity xinxitongzhi = xinxitongzhiService.selectById(id);
		xinxitongzhi = xinxitongzhiService.selectView(new EntityWrapper<XinxitongzhiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xinxitongzhi,deSens);
        return R.ok().put("data", xinxitongzhi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增信息通知")
    public R save(@RequestBody XinxitongzhiEntity xinxitongzhi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xinxitongzhi);
        xinxitongzhiService.insert(xinxitongzhi);
        return R.ok().put("data",xinxitongzhi.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增信息通知")
    @RequestMapping("/add")
    public R add(@RequestBody XinxitongzhiEntity xinxitongzhi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xinxitongzhi);
        xinxitongzhiService.insert(xinxitongzhi);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改信息通知")
    public R update(@RequestBody XinxitongzhiEntity xinxitongzhi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xinxitongzhi);
        xinxitongzhiService.updateById(xinxitongzhi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除信息通知")
    public R delete(@RequestBody Long[] ids){
        xinxitongzhiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
