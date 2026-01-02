package com.inei.gob.newRow.Controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.MpuestoBean;

public class employmentItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub

		  MpuestoBean  mEmploymentBean  =  (MpuestoBean) data ; 
		
		    Listcell cell =  null;
		    
		     cell =  new Listcell("");
             cell.setParent(item);		

		     cell =  new Listcell(mEmploymentBean.getPue_codigo());
		     cell.setParent(item);
            
		     cell =  new Listcell(mEmploymentBean.getPue_nombre());
             cell.setParent(item);		  
		     
		     item.setAttribute("data", data);
	}

}
