package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.EntidadBean;

public class entidadItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int i) throws Exception {

		EntidadBean entidad = (EntidadBean) data;

		Listcell cell = null;

		cell = new Listcell(entidad.getEnt_nombre());
		cell.setParent(item);

		cell = new Listcell(entidad.getEnt_codigo());
		cell.setParent(item);

		item.setAttribute("data", data);

	}

}
