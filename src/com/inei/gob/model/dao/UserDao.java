package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.util.DbConecction;


public class UserDao extends DbConecction {
	
	 public   List<UserBean>   doListar( ){
		 
		 
		 CallableStatement cs =null;
		 ResultSet rs =null;
		 UserBean userBean =   null;
		 List<UserBean> ListuserBean = new ArrayList<UserBean>();
		 
		 
				 
		 try {
			 
			 
			 cs = getConexion().prepareCall("{call LISTAR_USUARIO}");
			 
			 rs = cs .executeQuery();
					 
		
			 
				while (rs.next()) {
					
					userBean = new  UserBean();
					

					userBean.setUsu_id(rs.getInt(1));
					userBean.setUsu_login(rs.getString(2));
					userBean.setUsu_clave(rs.getString(3));
					userBean.setUsu_nombre(rs.getString(4));
					userBean.setUsu_apellido(rs.getString(5));
					userBean.setUsu_estado(rs.getInt(6));
					userBean.setUsu_fec_cre(rs.getString(7));
					userBean.setUsu_fec_act(rs.getString(8));
					
					ListuserBean.add(userBean);
					
					
					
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
		 
		 
		  return  ListuserBean;
		 
	 }  
	 
	
	
	 public   UserBean   doAuteticationUser( String  user  , String password){
		 
		 
		 CallableStatement cs =null;
		 ResultSet rs =null; 
		 UserBean userBean =null;
		 DirectorioBean  directorioBean  =  null;
				 
		 try {
			 
			 
			 cs = getConexion().prepareCall("{call PA_IPP_VALIDAR_USUARIO(?,?)}");
			 cs .setString(1, user);
			 cs .setString(2, password);
			 rs = cs .executeQuery();
					 
				while (rs.next()) {
					
					userBean = new  UserBean();
					directorioBean = new DirectorioBean();
					
					userBean.setUsu_id(rs.getInt(1));
					userBean.setUsu_login(rs.getString(2));
					userBean.setUsu_clave(rs.getString(3));
					userBean.setUsu_nombre(rs.getString(4));
					userBean.setUsu_apellido(rs.getString(5));
					userBean.setUsu_estado(rs.getInt(6));
					userBean.setUsu_fec_cre(rs.getString(7));
					userBean.setUsu_fec_act(rs.getString(8));
					directorioBean.setDir_pliego(rs.getString(9));
					userBean.setDirectorioBean(directorioBean);
					
					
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
		 
		 
		  return  userBean;
		 
	 }  
	

}
