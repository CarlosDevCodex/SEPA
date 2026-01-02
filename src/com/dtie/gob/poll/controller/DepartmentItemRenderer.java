package com.dtie.gob.poll.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.DepartmentBean;

public class DepartmentItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub
		
		   
		
		  DepartmentBean   Depart      = (DepartmentBean)  data ;
		  
		    Listcell cell  = null;
		    
		    cell = new Listcell(Depart.getDpto_nombr());
		    cell.setParent(item);
		    
		    cell = new Listcell(Depart.getDpto_codigo());
		    cell.setParent(item);
		    
		  	item.setAttribute("data", data);
		
	}
	
	
	

}
