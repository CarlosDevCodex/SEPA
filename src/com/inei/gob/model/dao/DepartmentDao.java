package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.DepartmentBean;
import com.inei.gob.model.util.DbConecction;

public class DepartmentDao extends DbConecction {

	public List<DepartmentBean> doDepartmentList() {

		DepartmentBean departmentBean = null;
		CallableStatement cs = null;
		ResultSet rs = null;
		List<DepartmentBean> listDepartmen = null;

		try {

			listDepartmen = new ArrayList<DepartmentBean>();
			
			cs = getConexion().prepareCall("{call IPP_SIP_DEPARTAMENTO()}");
			rs = cs.executeQuery();
			
			
			departmentBean = new DepartmentBean();
			departmentBean.setDpto_codigo("00");
			departmentBean.setDpto_nombr("-SELECCIONE-");
			listDepartmen.add(departmentBean);
			
			while (rs.next()) {
				departmentBean = new DepartmentBean();
				departmentBean.setDpto_codigo(rs.getString(1));
				departmentBean.setDpto_nombr(rs.getString(2));
				listDepartmen.add(departmentBean);
			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {
			try {

				rs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return listDepartmen;
	}

}
