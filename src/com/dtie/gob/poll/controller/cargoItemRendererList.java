package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.CargoBean;

public class cargoItemRendererList implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub

		CargoBean cargoBean = (CargoBean) data;
		
		Listcell cell=null;
		
		cell = new Listcell(cargoBean.getCar_nombre());
		cell.setParent(item);
		
		cell = new Listcell(cargoBean.getCar_codigo());
		cell.setParent(item);
		
		item.setAttribute("data", data);
		
		
	}

}
