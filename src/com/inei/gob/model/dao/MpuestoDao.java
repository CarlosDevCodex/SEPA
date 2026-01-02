package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import com.inei.gob.model.MpuestoBean;
import com.inei.gob.model.util.DbConecction;

public class MpuestoDao extends DbConecction {

	public List<MpuestoBean> doListEmployment(String reg_code, String gra_code, String dir_sequence, String mov_year,
			String mov_month , String   cod_sede) {

		CallableStatement cs = null;
		ResultSet rs = null;
		MpuestoBean mEmploymentBean = null;
		List<MpuestoBean> listEmployment = null;

		try {

			cs = getConexion().prepareCall("{call  PA_MPUESTO_LISTAR(?,?,?,?,?,?)}");
			cs.setString(1, reg_code);
			cs.setString(2, gra_code);
			cs.setString(3, dir_sequence);
			cs.setString(4, mov_year);
			cs.setString(5, mov_month);
			cs.setString(6, cod_sede);

			rs = cs.executeQuery();

			listEmployment = new ArrayList<MpuestoBean>();

			while (rs.next()) {

				mEmploymentBean = new MpuestoBean();
				mEmploymentBean.setPue_codigo(rs.getString(1));
				mEmploymentBean.setPue_nombre(rs.getString(2));
				listEmployment.add(mEmploymentBean);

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

		return listEmployment;

	}
	
	
	//PA_EXISTE_PUESTO
	
	
	public int   existsEmployment(
			String cod_sede,
			String for_codigo,
			String dir_pliego, 
  			String reg_code, 
			String gra_code, 
			String pue_nombre
			) {
		

		 CallableStatement cs = null;
		 ResultSet rs = null; 
		 int  flag =  0;

		
		try {
			cs = getConexion().prepareCall("{call  PA_EXISTE_PUESTO(?,?,?,?,?,?)}");
			cs.setString(1, cod_sede);
			cs.setString(2, for_codigo);
			cs.setString(3, dir_pliego);
			cs.setString(4, reg_code);
			cs.setString(5, gra_code);
			cs.setString(6, pue_nombre);
		
			rs = cs.executeQuery();
			
			if(rs.next()){
				
				flag =rs.getInt(1);
						
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				cs.close();
				rs.close();
				cerrarConexion();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/*********************/

	public String  AssignEmployment(
			String dir_pliego, 
			String for_codigo,  
			String reg_code, 
			String gra_code, 
			String pue_nombre,
			String mov_anio,
	        String mov_mes,
	        String cod_sede
			) {
		
		
		
		

		CallableStatement cs = null;
		ResultSet rs = null; 
		 String  pue_codigo =  null;

		try {
			cs = getConexion().prepareCall("{call  PA_INSERTAR_PUESTO(?,?,?,?,?,?,?,?)}");
			cs.setString(1, dir_pliego);
			cs.setString(2, for_codigo);
			cs.setString(3, reg_code);
			cs.setString(4, gra_code);
			cs.setString(5, pue_nombre);
			cs.setString(6, mov_anio);
			cs.setString(7, mov_mes);
			cs.setString(8, cod_sede);
		
			rs = cs.executeQuery();
			if(rs.next()){
				
				pue_codigo =rs.getString(1);
						
			}
			
			 
			

		} catch (SQLException e) {
			
			e.printStackTrace();
		} finally {
			try {
				cs.close();
				rs.close();
				cerrarConexion();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return pue_codigo;

	}

	public List<MpuestoBean> doListAssignEmployment(String reg_code, String gra_code, String dir_sequence,
			String mov_year, String mov_month , String cod_sede ) {

		CallableStatement cs = null;
		ResultSet rs = null;
		MpuestoBean mEmploymentBean = null;
		List<MpuestoBean> listAssignEmployment = null;

		try {

			cs = getConexion().prepareCall("{call  PA_MPUESTO_ASIGNADO_LISTAR(?,?,?,?,?,?)}");
			cs.setString(1, reg_code);
			cs.setString(2, gra_code);
			cs.setString(3, dir_sequence);
			cs.setString(4, mov_year);
			cs.setString(5, mov_month);
			cs.setString(6, cod_sede);

			
			rs = cs.executeQuery();

			listAssignEmployment = new ArrayList<MpuestoBean>();

			while (rs.next()) {

				mEmploymentBean = new MpuestoBean();
				mEmploymentBean.setPue_codigo(rs.getString(1));
				mEmploymentBean.setPue_nombre(rs.getString(2));
				listAssignEmployment.add(mEmploymentBean);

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

		return listAssignEmployment;

	}

}
