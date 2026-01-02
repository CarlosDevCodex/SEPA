package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;
import com.inei.gob.model.SectorBean;

public class SectorItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub
		
		
		 SectorBean  sector = (SectorBean)data;
		 
			Listcell  cell = null;
			
			cell  = new  Listcell(sector.getSec_nombre());
			cell .setParent(item);
			
			cell  = new  Listcell(sector.getSec_codigo());
			cell .setParent(item);
			
			
			
			item.setAttribute("data", data);
		

	}

}
