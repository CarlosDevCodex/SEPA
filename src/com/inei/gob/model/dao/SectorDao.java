package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import com.inei.gob.model.SectorBean;
import com.inei.gob.model.util.DbConecction;

public class SectorDao  extends DbConecction {
	
	
	
	public List<SectorBean> doSectortList(String   org_codigo) {

		SectorBean sectorBean = null;
		CallableStatement cs = null;
		ResultSet rs = null;
		List<SectorBean> listSector = null;

		try {

			listSector = new ArrayList<SectorBean>();
			cs = getConexion().prepareCall("{call PA_SIP_SECTOR(?)}");
			cs.setString(1, org_codigo);
			rs = cs.executeQuery();
			
			sectorBean = new SectorBean();
			sectorBean.setSec_codigo("000");
			sectorBean.setSec_nombre("-seleccione-");
			listSector.add(sectorBean);
			
			while (rs.next()) {
				
				sectorBean = new SectorBean();
				sectorBean.setSec_codigo(rs.getString(1));
				sectorBean.setSec_nombre(rs.getString(2));
				listSector.add(sectorBean);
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

		return listSector;
	}
	

}
