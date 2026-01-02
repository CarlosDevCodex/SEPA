package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.MgradoBean;
import com.inei.gob.model.util.DbConecction;

public class MgradoDao  extends DbConecction{

	
	public List<MgradoBean> doListDegree( String  reg_code,  
			String gra_codigo
			) {

		CallableStatement cs = null;
		ResultSet rs = null;
		MgradoBean mDegreeBean  = null;
		List<MgradoBean> listDegree = null;

		try {

			cs = getConexion().prepareCall("{call  PA_MGRADO_LISTAR(?,?)}");
			cs.setString(1, reg_code );
			cs.setString(2, gra_codigo );
			
			
			rs = cs.executeQuery();
			
			listDegree  = new ArrayList<MgradoBean>();
			mDegreeBean =  new  MgradoBean();
			mDegreeBean.setGra_codigo("00");
			mDegreeBean.setGra_nombre("-seleccione-");
			listDegree.add(mDegreeBean);
			
			while(rs.next()) {

				mDegreeBean =  new  MgradoBean();
				mDegreeBean.setGra_codigo(rs.getString(1));
				mDegreeBean.setGra_nombre(rs.getString(2));
				listDegree.add(mDegreeBean);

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

		return listDegree;

	}
	
	
	
	
}
