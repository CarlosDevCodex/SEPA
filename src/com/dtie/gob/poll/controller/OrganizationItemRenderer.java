package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;
import com.inei.gob.model.OrganizationLegalBean;

public class OrganizationItemRenderer implements ListitemRenderer {
	
	@Override
	public void render(Listitem item, Object data, int index) throws Exception {
		
		 OrganizationLegalBean  org = (OrganizationLegalBean) data;
		 
		 Listcell  cell = null;
		 
		 cell = new  Listcell(org.getNomcorg());
		 cell.setParent(item);
		 
		 cell = new  Listcell(org.getCodorg());
		 cell.setParent(item);
		 
		 
		 
		 
		 cell = new  Listcell(org.getNomlorg());
		 cell.setParent(item);

		 item.setAttribute("data", data);
	}

}
