package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.inei.gob.model.OrganizationLegalBean;
import com.inei.gob.model.util.DbConecction;

public class OrganizationLegalDao extends DbConecction {

	public List<OrganizationLegalBean> doOrganizationList() {

		CallableStatement cs = null;
		ResultSet rs = null;
		List<OrganizationLegalBean> listOganizationL = null;

		OrganizationLegalBean organizationLegalBean = null;

		try {

			cs = getConexion().prepareCall("{call  PA_IPP_ORGANIZACION_JURIDICA()}");
			rs = cs.executeQuery();
			
			listOganizationL = new ArrayList<OrganizationLegalBean>();
			
			
			organizationLegalBean = new OrganizationLegalBean();
			organizationLegalBean.setCodorg("00");
			organizationLegalBean.setNomlorg("");
			organizationLegalBean.setNomcorg("-seleccione-");
			organizationLegalBean.setEstado_org("I");
			listOganizationL.add(organizationLegalBean);
			
			

			while (rs.next()) {

				organizationLegalBean = new OrganizationLegalBean();
				organizationLegalBean.setCodorg(rs.getString(1));
				organizationLegalBean.setNomlorg(rs.getString(2));
				organizationLegalBean.setNomcorg(rs.getString(3));
				organizationLegalBean.setEstado_org(rs.getString(4));
				listOganizationL.add(organizationLegalBean);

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

		return listOganizationL;
	}

}
