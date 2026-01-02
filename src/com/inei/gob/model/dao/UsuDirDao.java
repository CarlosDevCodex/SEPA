package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.UsuDirBean;
import com.inei.gob.model.util.DbConecction;

public class UsuDirDao  extends DbConecction {

 public   UsuDirBean   doUseDirEstado_O( 
		 
		  int     usu_id   
	 
		 ){
		 
		 CallableStatement cs =null;
		 ResultSet rs =null;
		 UsuDirBean usuDirBean =  null;    
		 DirectorioBean  directorioBean=null;
		 
				 
		 try {
			 
			 
			 cs = getConexion().prepareCall("{call PA_USU_DIR_ESTADO(?)}");
			 cs .setInt(1, usu_id);

			 rs = cs .executeQuery();
					 
				while (rs.next()) {
					
					usuDirBean = new  UsuDirBean();
					
					directorioBean =  new DirectorioBean();
					directorioBean.setDir_pliego(rs.getString(1));
					
					usuDirBean.setDirectorioBean(directorioBean);
					usuDirBean.setUsu_dir_estado(rs.getString(2));
					
				}	 

			 
		} catch (SQLException e) {
 
			e.printStackTrace();
			
			
		}finally{
			
			try {
				
				rs.close();
				cs.close();
				cerrarConexion();
				 
				
			} catch (SQLException e) {
 
				e.printStackTrace();	
				
			}
			
		}
		 
		  return  usuDirBean;
		 
	 }  
	
}
