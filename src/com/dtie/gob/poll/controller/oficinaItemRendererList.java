package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.OficinaBean;

public class oficinaItemRendererList implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub
		
		  OficinaBean oficinaBea = (OficinaBean)data; 
		  
		  
		    Listcell   cell =  null;
		  
		    cell  = new  Listcell(oficinaBea.getOfi_nombre()); 
		    cell.setParent(item);		

		    cell  = new  Listcell(oficinaBea.getOfi_codigo()); 
		    cell.setParent(item);	
		    
		    item.setAttribute("data", data);
		    

	}

}
