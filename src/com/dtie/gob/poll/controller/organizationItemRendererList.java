package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.OrgnismoBean;
import com.inei.gob.model.PositionBean;

public class organizationItemRendererList implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object   data  , int arg2) throws Exception {

		
		OrgnismoBean  org = (OrgnismoBean)data;
		 
		Listcell  cell = null;
		
		cell  = new  Listcell(org.getOrg_nombre());
		cell .setParent(item);
		
		cell  = new  Listcell(org.getOrg_nombre());
		cell .setParent(item);
		
		item.setAttribute("data", data);

		

	}

}
