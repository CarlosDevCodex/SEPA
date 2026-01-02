package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.inei.gob.model.FormatoBean;
import com.inei.gob.model.util.DbConecction;

public class FormatoDao  extends DbConecction{
	
	public List<FormatoBean> doFormatoList() {

		CallableStatement cs = null;
		ResultSet rs = null;
		FormatoBean formatBean = null;
		List<FormatoBean> listFormat = null;

		try {

			cs = getConexion().prepareCall("{call  PA_FORMATO_LISTAR()}");
			rs = cs.executeQuery();
			
			
			listFormat = new ArrayList<FormatoBean>();
            formatBean = new FormatoBean();
			formatBean.setFor_codigo("000");
			formatBean.setFor_nombre("-seleccione-");
			listFormat.add(formatBean);
			
			
			
			while(rs.next()) {

				 formatBean =  new FormatoBean();   
				 formatBean .setFor_codigo(rs.getString(1));
				 formatBean .setFor_nombre(rs.getString(2));
				 listFormat.add(formatBean);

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

		return listFormat;

	}
	
	
	
	
	
	
//	
//	
//	public  FormatoBean  doFormato(
//			 String org_codigo,
//			 String sec_codigo,
//			 String ent_codigo   
//			) {
//		
//		
//
//		CallableStatement cs = null;
//		ResultSet rs = null;
//		FormatoBean formatBean = null;
//		
//
//		try {
//
//			cs = getConexion().prepareCall("{call PA_FORMATO(?,?,?)}");
//			cs.setString(1, org_codigo);
//			cs.setString(2, sec_codigo);
//			cs.setString(3, ent_codigo);
//			rs = cs.executeQuery();
//			
//			while(rs.next()) {
//
//				 formatBean =  new FormatoBean();   
//				 formatBean .setFor_codigo(rs.getString(1));
//				 formatBean .setFor_nombre(rs.getString(2));
//				 
//			}
//
//		} catch (SQLException e) {
//
//			e.printStackTrace();
//
//		} finally {
//			try {
//				
//				rs.close();
//				cs.close();
//				cerrarConexion();
//
//			} catch (SQLException e) {
//				e.printStackTrace();
//			}
//
//		}
//
//		return formatBean;
//
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
