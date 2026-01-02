package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.ProvinceBean;



public class ProvinceItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int index) throws Exception {
		 ProvinceBean  prov = (ProvinceBean) data; 
		
		
		 Listcell cell =  null;
		 
		 cell = new  Listcell(prov.getProv_nombre());	 
		 cell.setParent(item);
		 
		 cell = new  Listcell(prov.getProv_codigo());	 
		 cell.setParent(item);
		 
		 
		 cell = new  Listcell(prov.getDepartmentBean().getDpto_codigo());	 
		 cell.setParent(item);
		    
		  	item.setAttribute("data", data);
		 
	}

}
