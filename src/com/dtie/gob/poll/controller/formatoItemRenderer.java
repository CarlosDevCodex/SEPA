package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.EntidadBean;
import com.inei.gob.model.FormatoBean;

public class formatoItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub

		FormatoBean formatoBean = (FormatoBean) data;
		
		Listcell  cell =  null;
		cell =  new Listcell(formatoBean.getFor_nombre());
		cell.setParent(item);
		
		cell =  new Listcell(formatoBean.getFor_codigo());
		cell.setParent(item);
		
		item.setAttribute("data",data);
		
	}

}
