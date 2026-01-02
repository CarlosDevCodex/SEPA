package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import com.inei.gob.model.CargoBean;
import com.inei.gob.model.DepartmentBean;
import com.inei.gob.model.DirResBean;
import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.DistrictBean;
import com.inei.gob.model.FormatoBean;
import com.inei.gob.model.OficinaBean;
import com.inei.gob.model.ProvinceBean;
import com.inei.gob.model.util.DbConecction;

public class DirectorioDao extends DbConecction {

	public String doDirectorioInsertar(String dir_pliego, String dir_organizacion, String dir_direccion,
			String dir_telefono, String dir_correo, String dep_codigo, String pro_codigo, String dis_codigo,
			String dir_res_anio, String dir_res_mes, String dir_res_nombre, String dir_res_telefono,
			String dir_res_correo, String ofi_codigo, String car_codigo

	) {

		
		
		
		
		DirectorioBean directorioBean = null;
		ResultSet rs = null;
		CallableStatement cs = null;
		String message = null;

		try {

			cs = getConexion().prepareCall("{call PA_DIRECTORIO_INSERTAR(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

			cs.setString(1, dir_pliego);
			cs.setString(2, dir_organizacion);
			cs.setString(3, dir_direccion);
			cs.setString(4, dir_telefono);
			cs.setString(5, dir_correo);
			cs.setString(6, dep_codigo);
			cs.setString(7, pro_codigo);
			cs.setString(8, dis_codigo);
			cs.setString(9, dir_res_anio);
			cs.setString(10, dir_res_mes);
			cs.setString(11, dir_res_nombre);
			cs.setString(12, dir_res_telefono);
			cs.setString(13, dir_res_correo);
			cs.setString(14, ofi_codigo);
			cs.setString(15, car_codigo);
			rs = cs.executeQuery();
			while (rs.next()) {

				message = rs.getString(1);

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

		return message;

	}

	/*****************/

	public DirectorioBean doShowDirectory(

			String dir_pliego, String dir_res_anio, String dir_res_mes

	) {

		DirectorioBean directorioBean = null;
		DistrictBean distritoBean = null;
		FormatoBean formatoBean = null;
		ResultSet rs = null;
		CallableStatement cs = null;
        DirResBean  dirResBean   =  null;
		OficinaBean   oficinaBean =  null;
		CargoBean   cargoBean =null;
        
		try {

			cs = getConexion().prepareCall("{call PA_DIRECTORIO_LISTA(?,?,?)}");
			cs.setString(1, dir_pliego);
			cs.setString(2, dir_res_anio);
			cs.setString(3, dir_res_mes);
			rs = cs.executeQuery();

			while (rs.next()) {

				directorioBean = new DirectorioBean();

				directorioBean.setDir_pliego(rs.getString(1));
				directorioBean.setDir_organizacion(rs.getString(2));
				directorioBean.setDir_direccion(rs.getString(3));
				directorioBean.setDir_telefono(rs.getString(4));
				directorioBean.setDir_correo(rs.getString(5));

				distritoBean = new DistrictBean();

				distritoBean.getProvinceBean().getDepartmentBean().setDpto_codigo(rs.getString(6));
				distritoBean.getProvinceBean().setProv_codigo(rs.getString(7));
				distritoBean.setDist_codigo(rs.getString(8));

				directorioBean.setDistrictBean(distritoBean);

				formatoBean = new FormatoBean();
				formatoBean.getSectorBean().getOrgnismoBean().setOrg_codigo(rs.getString(9));
				formatoBean.getSectorBean().setSec_codigo(rs.getString(10));
				formatoBean.setFor_codigo(rs.getString(11));

				
				directorioBean.setFormatoBean(formatoBean);

				dirResBean =  new  DirResBean();
				dirResBean.setDir_res_nombre(rs.getString(12));
				dirResBean.setDir_res_telefono(rs.getString(13));
				dirResBean.setDir_res_correo(rs.getString(14));
				dirResBean.setDir_res_dia(rs.getString(15));
 				
				oficinaBean =  new  OficinaBean();
				oficinaBean.setOfi_codigo(rs.getString(16));
				dirResBean.setOficinaBean(oficinaBean);
				
				cargoBean =  new CargoBean();
				cargoBean.setCar_codigo(rs.getString(17));
				dirResBean.setCargoBean(cargoBean);
				
				directorioBean.setDirResBean(dirResBean);
				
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

		return directorioBean;

	}

	
	
	
	
	/******************************************************************************************/
	
	
	
	
	public List<DirectorioBean> doShowDirectory(

			String ruc

	) {

		
		List<DirectorioBean>   directoryAll=   null;
		
		DirectorioBean directorioBean = null;
		DistrictBean distritoBean = null;
		ProvinceBean  provinceBean =null;
		DepartmentBean departmentBean =null;
		ResultSet rs = null;
		CallableStatement cs = null;
        
		
		
        
		try {

			cs = getConexion().prepareCall("{call PA_DIRECTORIO_CONSULTA(?)}");
			cs.setString(1, ruc);
			
			
			
			rs = cs.executeQuery();

			directoryAll  =  new ArrayList<DirectorioBean>();
			
			while (rs.next()) {

				directorioBean = new DirectorioBean();
				
				directorioBean.setDir_organizacion(rs.getString(1));
				directorioBean.setRuc(rs.getString(2));
				
				
				distritoBean = new DistrictBean();
				
				
				distritoBean.getProvinceBean().getDepartmentBean().setDpto_nombr(rs.getString(3));
				distritoBean.getProvinceBean().setProv_nombre(rs.getString(4));
				
 				
				distritoBean.setDist_nombre(rs.getString(5));
				directorioBean.setDistrictBean(distritoBean);

				directoryAll.add(directorioBean);
				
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

		return directoryAll;

	}
	
	
	
	
	
	
	
	/*************************************************************************/

	public DirectorioBean doShowDirectoryReason(

			String dir_pliego

	) {

		DirectorioBean directorioBean = null;

		ResultSet rs = null;
		CallableStatement cs = null;

		try {

			cs = getConexion().prepareCall("{call PA_DIRECTORIO_RAZON(?)}");
			cs.setString(1, dir_pliego);
			rs = cs.executeQuery();

			while (rs.next()) {

				directorioBean = new DirectorioBean();
				directorioBean.setDir_organizacion(rs.getString(1));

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

		return directorioBean;

	}

}
