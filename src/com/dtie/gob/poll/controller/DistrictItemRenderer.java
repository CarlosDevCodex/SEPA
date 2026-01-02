package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.DistrictBean;



public class DistrictItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int index) throws Exception {
		// TODO Auto-generated method stub

		DistrictBean distr = (DistrictBean) data;

		Listcell cell = null;

		cell = new Listcell(distr.getDist_nombre());
		cell.setParent(item);
		cell = new Listcell(distr.getDist_codigo());
		cell.setParent(item);
		cell = new Listcell(distr.getProvinceBean().getProv_codigo());
		cell.setParent(item);
		cell = new Listcell(distr.getProvinceBean().getDepartmentBean().getDpto_codigo());
		cell.setParent(item);
		
		item.setAttribute("data", data);

	}

}
