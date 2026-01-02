package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.DistrictBean;
import com.inei.gob.model.util.DbConecction;

public class DireResp extends DbConecction {

	public int doExistDirResp(

	    String dir_res_anio, String dir_res_mes, String dir_pliego) {

		CallableStatement cs = null;
		ResultSet rs = null;
		
		int   flag =   0 ; 

		try {

			cs = getConexion().prepareCall("{call PA_EXISTE_RES(?,?,?)}");
			cs.setString(1, dir_res_anio);
			cs.setString(2, dir_res_mes);
			cs.setString(3, dir_pliego);
            rs = cs.executeQuery();
			
			while (rs.next()) {

				flag =   rs.getInt(1);

			}

		} catch (Exception e) {

		} finally {
			try {

				rs.close();
				cerrarConexion();
			} catch (Exception e2) {
				// TODO: handle exception
			}

		}

		return flag;
	}

}
