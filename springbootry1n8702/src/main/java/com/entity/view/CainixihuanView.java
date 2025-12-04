package com.entity.view;

import com.entity.CainixihuanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 猜你喜欢
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-08 16:49:05
 */
@TableName("cainixihuan")
public class CainixihuanView  extends CainixihuanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CainixihuanView(){
	}
 
 	public CainixihuanView(CainixihuanEntity cainixihuanEntity){
 	try {
			BeanUtils.copyProperties(this, cainixihuanEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
