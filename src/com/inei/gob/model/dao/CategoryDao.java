package com.inei.gob.model.dao;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.inei.gob.model.CategoryBean;
import com.inei.gob.model.util.DbConecction;

public class CategoryDao extends DbConecction {

	public List<CategoryBean> doCategoryList() {

		CallableStatement cs = null;
		ResultSet rs = null;
		CategoryBean categoryBean = null;
		List<CategoryBean> listCategory = null;

		try {

			cs = getConexion().prepareCall("{call  PA_IPP_CATEGORIA()}");
			rs = cs.executeQuery();
			
			listCategory = new ArrayList<CategoryBean>();

			categoryBean = new CategoryBean();
			categoryBean.setCod_categoria("0");
			categoryBean.setNomabrev("-seleccione-");
			categoryBean.setNomcateg("------------");
			listCategory.add(categoryBean);
			
			
			while(rs.next()) {

				categoryBean = new CategoryBean();
				categoryBean.setCod_categoria(rs.getString(1));
				categoryBean.setNomcateg(rs.getString(2));
				categoryBean.setNomabrev(rs.getString(3));
				listCategory.add(categoryBean);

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

		return listCategory;

	}

}
