package com.inei.gob.model.dao;

	import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.inei.gob.model.OrgnismoBean;
import com.inei.gob.model.util.DbConecction;

public class OganismoDao extends DbConecction {
	
	
	public List<OrgnismoBean> doOganizacionList( String  state){
		
		CallableStatement cs = null;
		ResultSet rs = null;
		OrgnismoBean  organizationBean = null;
		List<OrgnismoBean> listOrganizationBean = null;

		try {
			
			cs = getConexion().prepareCall("{call  PA_ORGANISMO_LISTA()}");
			rs = cs.executeQuery();
			
			listOrganizationBean = new ArrayList<OrgnismoBean>();
			
			
				
				organizationBean  =   new OrgnismoBean();
				organizationBean.setOrg_codigo("000");
				organizationBean.setOrg_nombre("-seleccione-");
				listOrganizationBean.add(organizationBean);
				
			
			
			while (rs.next()) {
				
				organizationBean  =   new OrgnismoBean();
				organizationBean.setOrg_codigo(rs.getString(1));
				organizationBean.setOrg_nombre(rs.getString(2));
				listOrganizationBean.add(organizationBean);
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

		return listOrganizationBean;

	}


}
