package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



import com.inei.gob.model.util.DbConecction;

public class PanelDao  extends DbConecction{
	
public  boolean doPanelPermission(
			 int   usu_id,
			 String   pan_mes, 
			 String   pan_dia
			 
			){
		
	CallableStatement cs = null;
	ResultSet rs = null;
	

	  boolean   state = false;  
	
	try {
		
		cs = getConexion().prepareCall("{call  PA_PANEL_PERMISO(?,?,?)}");
		cs.setInt(1, usu_id);
		cs.setString(2, pan_mes);
		cs.setString(3, pan_dia);
		rs = cs.executeQuery();
        
		while (rs.next()) {
			
			state =   Boolean.valueOf(rs.getString(1));
			
		}

	} catch (SQLException e) {

		e.printStackTrace();

	} finally {
		try {
			rs.close();
			cs.close();
			cerrarConexion();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	return state;

}

	
	
	
	
	

}
