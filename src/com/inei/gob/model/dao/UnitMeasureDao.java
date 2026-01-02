package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.UnitMeasureBean;
import com.inei.gob.model.util.DbConecction;

public class UnitMeasureDao extends DbConecction {

	public List<UnitMeasureBean> doUnitMeasureList() {

		CallableStatement cs = null;
		ResultSet rs = null;
		UnitMeasureBean unitMeasureBean = null;
		List<UnitMeasureBean> listUnitMeasure = null;

		try {

			cs = getConexion().prepareCall("{call PA_IPP_M_LISTA_UNIDAD()}");
			rs = cs.executeQuery();

			listUnitMeasure = new ArrayList<UnitMeasureBean>();

			while (rs.next()) {

				unitMeasureBean = new UnitMeasureBean();
				unitMeasureBean.setCod_unidad(rs.getString(1));
				unitMeasureBean.setUnid_nombre(rs.getString(2));
				unitMeasureBean.setUnid_abrev(rs.getString(3));
				listUnitMeasure.add(unitMeasureBean);

			}

		} catch (SQLException e) {

			e.printStackTrace();
		} finally {

			try {

				 rs.close();
				 cerrarConexion();
				
			} catch (Exception e) {

				e.printStackTrace();

			}

		}

		return listUnitMeasure;

	}

}
