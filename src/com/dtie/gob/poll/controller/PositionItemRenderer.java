package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.PositionBean;

public class PositionItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int index) throws Exception {
		
		 PositionBean  posi = (PositionBean)data;
		 
		Listcell  cell = null;
		
		cell  = new  Listcell(posi.getNom_cargo());
		cell .setParent(item);
		
		cell  = new  Listcell(posi.getCod_cargo());
		cell .setParent(item);
		
		
		
		item.setAttribute("data", data);

	}

}
