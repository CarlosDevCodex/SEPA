package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.PositionBean;
import com.inei.gob.model.util.DbConecction;

public class PositionDao extends DbConecction {

	public List<PositionBean> doPositionList() {

		CallableStatement cs = null;
		ResultSet rs = null;
		List<PositionBean> lisPosition = null;

		PositionBean positionBean = null;

		try {

			cs = getConexion().prepareCall("{call  PA_IPP_sip_cargo()}");
			rs = cs.executeQuery();
			
			lisPosition = new ArrayList<PositionBean>();
			
			
			positionBean = new PositionBean();
			positionBean.setCod_cargo("0");
			positionBean.setNom_cargo("-seleccione-");
			lisPosition.add(positionBean);
			
			while(rs.next()) {
				
				positionBean = new PositionBean();
				positionBean.setCod_cargo(rs.getString(1));
				positionBean.setNom_cargo(rs.getString(2));
				lisPosition.add(positionBean);
				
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
		return  lisPosition;

	}

	/* PA_IPP_sip_cargo */

}
