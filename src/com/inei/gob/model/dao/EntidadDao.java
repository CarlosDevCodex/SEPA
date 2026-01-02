package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



import com.inei.gob.model.EntidadBean;
import com.inei.gob.model.util.DbConecction;


public class EntidadDao extends DbConecction {

	
	
	
	
public   List<EntidadBean>  doEntdadList( 
		String  org_codigo ,      
		String  sec_codigo 
		
		){
		
	
		CallableStatement cs =null;
		ResultSet  rs =null;
		EntidadBean entidadBean =null;
		List<EntidadBean> listEntidad = null;    
		
		
		
		try {
		
			listEntidad = new ArrayList<EntidadBean>();
			
			cs = getConexion().prepareCall("{call PA_REMUN_ENTIDAD(?,?)}") ;
			cs.setString(1, org_codigo);
			cs.setString(2, sec_codigo);
		    rs=  cs.executeQuery();
		    
		    entidadBean  = new  EntidadBean();
		    entidadBean.setEnt_codigo("000000");
		    entidadBean.setEnt_nombre("-seleccione-");
		    listEntidad.add(entidadBean);
		     
		     while(rs.next()){
		    	 
		    	 entidadBean  = new  EntidadBean();
		    	 entidadBean.setEnt_codigo(rs.getString(1));
		    	 entidadBean.setEnt_nombre(rs.getString(2));
                 listEntidad.add(entidadBean);
		     }
			
		} catch (Exception e) {
		
		}finally{
			try {
				
				rs.close();
				cs.close();
				cerrarConexion();
			} catch (Exception e2) {
				// TODO: handle exception
			}
			
			
		}
		
		
		 return   listEntidad;
	} 
	
}
