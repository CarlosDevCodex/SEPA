package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.CategoryBean;

public class CategoryItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int index) throws Exception {

		CategoryBean categ = (CategoryBean) data;

		Listcell cell = null;

		cell = new Listcell(categ.getNomabrev());
		cell.setParent(item);
		
		cell = new Listcell(categ.getNomcateg());
		cell.setParent(item);
		
		cell = new Listcell(categ.getCod_categoria());
		cell.setParent(item);

		item.setAttribute("data", data);

	}

}
