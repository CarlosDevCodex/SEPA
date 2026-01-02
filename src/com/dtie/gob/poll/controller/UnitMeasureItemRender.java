package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.UnitMeasureBean;

public class UnitMeasureItemRender implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int index) throws Exception {

		UnitMeasureBean unit = (UnitMeasureBean) data;

		Listcell  cell = null;
		
		cell = new  Listcell(unit.getUnid_abrev());
		cell.setParent(item);
		
		cell = new  Listcell(unit.getCod_unidad());
		cell.setParent(item);
		
		
		
		item.setAttribute("data", data );
	}

}
