package com.entity.model;

import com.entity.TushurukuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 图书入库
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-04-08 16:49:05
 */
public class TushurukuModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 图书分类
	 */
	
	private String tushufenlei;
		
	/**
	 * 入库数量
	 */
	
	private String alllimittimes;
		
	/**
	 * 入库时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date rukushijian;
		
	/**
	 * 入库说明
	 */
	
	private String rukushuoming;
				
	
	/**
	 * 设置：图书分类
	 */
	 
	public void setTushufenlei(String tushufenlei) {
		this.tushufenlei = tushufenlei;
	}
	
	/**
	 * 获取：图书分类
	 */
	public String getTushufenlei() {
		return tushufenlei;
	}
				
	
	/**
	 * 设置：入库数量
	 */
	 
	public void setAlllimittimes(String alllimittimes) {
		this.alllimittimes = alllimittimes;
	}
	
	/**
	 * 获取：入库数量
	 */
	public String getAlllimittimes() {
		return alllimittimes;
	}
				
	
	/**
	 * 设置：入库时间
	 */
	 
	public void setRukushijian(Date rukushijian) {
		this.rukushijian = rukushijian;
	}
	
	/**
	 * 获取：入库时间
	 */
	public Date getRukushijian() {
		return rukushijian;
	}
				
	
	/**
	 * 设置：入库说明
	 */
	 
	public void setRukushuoming(String rukushuoming) {
		this.rukushuoming = rukushuoming;
	}
	
	/**
	 * 获取：入库说明
	 */
	public String getRukushuoming() {
		return rukushuoming;
	}
			
}
