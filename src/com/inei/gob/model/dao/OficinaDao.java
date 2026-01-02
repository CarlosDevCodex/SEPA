package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



import com.inei.gob.model.OficinaBean;
import com.inei.gob.model.util.DbConecction;

public class OficinaDao extends DbConecction{
	
	public List<OficinaBean> doOfficeList( String  state){
		
	CallableStatement cs = null;
	ResultSet rs = null;
	OficinaBean  officeBean = null;
	List<OficinaBean> listOfficeBean = null;

	try {
		
		cs = getConexion().prepareCall("{call  PA_OFICINA_LISTA()}");
		rs = cs.executeQuery();

		
		listOfficeBean = new ArrayList<OficinaBean>();
		
		if(state.equals("1")){
			
			officeBean  =   new OficinaBean();
			officeBean.setOfi_codigo("000");
			officeBean.setOfi_nombre("-seleccione-");
			listOfficeBean.add(officeBean);
			
		}
		
		
		
		
		while (rs.next()) {
			
         	officeBean  =   new OficinaBean();
			officeBean.setOfi_codigo(rs.getString(1));
			officeBean.setOfi_nombre(rs.getString(2));
			listOfficeBean.add(officeBean);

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

	return listOfficeBean;

}



	
	public  int  doOfficeUpdate( String  ofi_codigo , String  ofi_nombre ) {
		
		CallableStatement cs = null;

		 int   state = 0;
		try{
			
			cs = getConexion().prepareCall("{call PA_OFICINA_ACTUALIZAR(?,?)}");
			cs.setString(1,ofi_codigo.trim());
			cs.setString(2,ofi_nombre.trim());
			state=cs.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {
			try {
			    cs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return state;
		
	}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	





public  int  doOfficeInsert( String  ofi_nombre) {

	CallableStatement cs = null;

	 int   state = 0;
	try{
		
		cs = getConexion().prepareCall("{call PA_OFICINA_INSERTAR(?)}");
		cs.setString(1,ofi_nombre.trim());
		state=cs.executeUpdate();

	} catch (SQLException e) {

		e.printStackTrace();

	} finally {
		try {
		    cs.close();
			cerrarConexion();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	return state;
	
}	


public  int  doOfficeDelete( String  ofi_codigo) {

	CallableStatement cs = null;
	int   state = 0;
	 
	try{
		
		cs = getConexion().prepareCall("{call  PA_OFICINA_DELETE(?)}");
		cs.setString(1,ofi_codigo);
		state=cs.executeUpdate();

	} catch (SQLException e) {

		e.printStackTrace();

	} finally {
		try {
			
			cs.close();
			cerrarConexion();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	return state;

}





	
	
}
