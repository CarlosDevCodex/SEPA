package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.inei.gob.model.ProvinceBean;
import com.inei.gob.model.util.DbConecction;


public class ProvinceDao  extends  DbConecction {
	
	  public  List<ProvinceBean>   doProvinceList( String   dpto_codigo){
		  
		  
		  ResultSet rs =null;
		  CallableStatement   cs =null;
		  ProvinceBean provinceBean=null;
		  List<ProvinceBean> listProvince =  null;
		  
		  
		  try {
			
			  cs = getConexion().prepareCall("{call SIP_IPP_PROVINCIA(?)}"); 
			  cs .setString(1, dpto_codigo);
			  rs = cs.executeQuery();
			  
			  listProvince = new  ArrayList<ProvinceBean>();  
			  
			  
			  provinceBean = new ProvinceBean();
			  provinceBean.getDepartmentBean().setDpto_codigo("00");
			  provinceBean.setProv_codigo("00");
			  provinceBean.setProv_nombre("-SELECCIONE-");
			  listProvince.add(provinceBean);
			  
			  
			  while(rs.next()) {
				
				  provinceBean = new ProvinceBean();
				  provinceBean.getDepartmentBean().setDpto_codigo(rs.getString(1));
				  provinceBean.setProv_codigo(rs.getString(2));
				  provinceBean.setProv_nombre(rs.getString(3));
				  listProvince.add(provinceBean);
				  
				
			}
			  
			  
		} catch (SQLException e) {
			
			e.printStackTrace();
			
		}finally{
			try {
			
				rs.close();
				cerrarConexion();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}
		  
		  
		  return  listProvince;
		  
	  }   

}
