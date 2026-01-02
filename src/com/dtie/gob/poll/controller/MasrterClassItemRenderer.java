package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.MasterClassBean;

public class MasrterClassItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int index) throws Exception {

		MasterClassBean mast = (MasterClassBean) data;

		Listcell lc = null;
		lc = new Listcell(mast.getCod_division() + mast.getCod_grupo() + mast.getCod_clase());
		lc.setParent(item);

		lc = new Listcell(mast.getClas_nombre());
		lc.setParent(item);
		
		item.setAttribute("data", data);

	}

}
