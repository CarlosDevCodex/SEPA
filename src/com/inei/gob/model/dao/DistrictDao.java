package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.DistrictBean;
import com.inei.gob.model.util.DbConecction;

public class DistrictDao extends   DbConecction   {

	
	public   List<DistrictBean>  doDistrictList( String   dpto_codigo ,  String   prov_codigo){
		
		CallableStatement cs =null;
		ResultSet  rs =null;
		DistrictBean districtBean =null;
		List<DistrictBean> listDistrict = null;    
		
		
		
		try {
		
			listDistrict = new ArrayList<DistrictBean>();
			
		    cs = getConexion().prepareCall("{call SIP_IPP_DISTRITO(?,?)}") ;     
		    cs.setString(1, dpto_codigo);
		    cs.setString(2, prov_codigo);
		    
		    
		      districtBean = new  DistrictBean();
	    	 
	    	 districtBean.getProvinceBean().getDepartmentBean().setDpto_codigo("00");
	    	 districtBean.getProvinceBean().setProv_codigo("00");
	    	 districtBean.setDist_codigo("00");
	    	 districtBean.setDist_nombre("-SELECCIONE-");
	    	 listDistrict.add(districtBean);
		    
		    
		     rs=  cs.executeQuery();
		     while(rs.next()){
		    	 
		    	 districtBean = new  DistrictBean();
		    	 
		    	 districtBean.getProvinceBean().getDepartmentBean().setDpto_codigo(rs.getString(1));
		    	 districtBean.getProvinceBean().setProv_codigo(rs.getString(2));
		    	 districtBean.setDist_codigo(rs.getString(3));
		    	 districtBean.setDist_nombre(rs.getString(4));
		    	 listDistrict.add(districtBean);
		    	 
		     }
		    
			
		} catch (Exception e) {
		
		}finally{
			try {
				
				rs.close();
				cerrarConexion();
			} catch (Exception e2) {
				// TODO: handle exception
			}
			
			
		}
		
		
		 return   listDistrict;
	} 
	
}
