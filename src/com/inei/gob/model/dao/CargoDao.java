package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.inei.gob.model.CargoBean;
import com.inei.gob.model.util.DbConecction;

public class CargoDao extends DbConecction {


	public List<CargoBean> doResponsibleAssignmenSelect() {

		CallableStatement cs = null;
		ResultSet rs = null;
		CargoBean positionBean = null;
		List<CargoBean> listPosition = null;

		try {
			cs = getConexion().prepareCall("{call  PA_CARGO_LISTA()}");
			rs = cs.executeQuery();

			
			listPosition = new ArrayList<CargoBean>();
			
			positionBean = new CargoBean();
			positionBean.setCar_codigo("000");
			positionBean.setCar_nombre("-selecionar-");
		    listPosition.add(positionBean);
			

			while (rs.next()) {

				positionBean = new CargoBean();
				positionBean.setCar_codigo(rs.getString(1));
 				positionBean.setCar_nombre(rs.getString(2));
 		        listPosition.add(positionBean);

			}

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {
			try {
				rs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return listPosition;

	}
	
	
	
	
	
	
	public List<CargoBean> doResponsibleAssignmentList( String  state ) {

		CallableStatement cs = null;
		ResultSet rs = null;
		CargoBean positionBean = null;
		List<CargoBean> listPosition = null;

		try {
			cs = getConexion().prepareCall("{call  PA_CARGO_LISTA()}");
			rs = cs.executeQuery();

		    listPosition = new ArrayList<CargoBean>();
		    
		    
		    if(state.equals("1")){
		    	
		    	positionBean = new CargoBean();
				positionBean.setCar_codigo("000");
				positionBean.setCar_nombre("-SELECCIONE-");
			    listPosition.add(positionBean);	
		    	
		    }
			

			while (rs.next()) {

				positionBean = new CargoBean();
				positionBean.setCar_codigo(rs.getString(1));
 				positionBean.setCar_nombre(rs.getString(2));
 		        listPosition.add(positionBean);

			}

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {
			try {
				rs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return listPosition;

	}
	
	
	
	
	
	
	
	
	public  int  doResponsibleAssignmenInsert( String  car_nombre) {

		CallableStatement cs = null;

		
		 int   state = 0;
		try{
			
			cs = getConexion().prepareCall("{call  PA_CARGO_INSERTAR(?)}");
			cs.setString(1,car_nombre);
			state=cs.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {
			try {
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return state;

	}

	
	
	
	
	
public  int  doResponsibleAssignmenUpdate( 
	 String 	car_codigo, 
	 String     car_nombre
		
		) {

		
		
		CallableStatement cs = null;
		
		
		 int   state = 0;
		try{
			
			cs = getConexion().prepareCall("{call  PA_CARGO_UPDATE(?,?)}");
			cs.setString(1,car_codigo);
			cs.setString(2,car_nombre);
			state=cs.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {
			try {
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return state;

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	public  int  doResponsibleAssignmenDelete( String  car_codigo) {

		
		
		CallableStatement cs = null;
		
		
		 int   state = 0;
		try{
			
			cs = getConexion().prepareCall("{call  PA_CARGO_DELETE(?)}");
			cs.setString(1,car_codigo);
			state=cs.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {
			try {
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return state;

	}

	
	
	
	
	
	
	
	
	
	
	
	
	

}
