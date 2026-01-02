package com.dtie.gob.Office.Work.Controller.controller;

import java.util.List;



import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

import com.dtie.gob.poll.controller.PollController;
import com.inei.gob.model.OficinaBean;
import com.inei.gob.model.dao.OficinaDao;

public class OfficeWorkController extends GenericForwardComposer {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8610142878786997360L;
	private Window wn_officework;
	private Textbox tb_officework;
	private Button bn_officework;
	private Listbox lb_officework;
	private OficinaDao oficinaDao;
	private OficinaBean oficinaBean;
	private List<OficinaBean> oficinaList;
	private  PollController infoCtrl;
	private  String  flag="";

	public void onCreate$wn_officework() {
		
		
		
		 if(arg.containsKey("infoCtrl")){
			 
			 infoCtrl = (PollController) arg.get("infoCtrl");
			 doOficinaList();
			 
		 } else{
			 wn_officework.detach();
		 }
		
	}

	public void onClick$bn_officework() {

		if (tb_officework.getValue().trim().length() > 0) {
			
			 
			int   i  = 0;
			
		    for (OficinaBean oficina :  getOficinaList() ) {
			
		    	 if(oficina.getOfi_nombre().trim().compareTo(tb_officework.getValue().trim())==0){
		    		 Messagebox.show("Ya existe ", "Aviso", Messagebox.OK,
								Messagebox.EXCLAMATION);	 
		    		  i++;
		    		break; 
		    	 }
		    	 
		    	
			}
			
		    
		    
            if (i==1) return; 
		    
            int state = 0 ;
            
            if(flag.trim().equals("update")){

              state = getOficinaDao().doOfficeUpdate(((OficinaBean)lb_officework.getSelectedItem().getAttribute("data")).getOfi_codigo(), tb_officework.getValue().trim());
    			
			   			if (state >0) {
			   				Messagebox.show("Se actualizó", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
			   				doOficinaList(); 
			     			tb_officework.setValue("");
			     			infoCtrl.doOfficeList();
			   			} else {
			   				Messagebox.show("Verifique los datos", "Aviso", Messagebox.OK,
			   						Messagebox.EXCLAMATION);
			   			}
            	
            }else{
            	
            	
              state = getOficinaDao().doOfficeInsert(tb_officework.getValue().trim());
    			
		    			if (state >0) {
		    				Messagebox.show("Se ingreso una oficina", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
		    				doOficinaList(); 
		      			    tb_officework.setValue("");
		      			    infoCtrl.doOfficeList();
		    			} else {
		    				Messagebox.show("Verifique los datos", "Aviso", Messagebox.OK,
		    						Messagebox.EXCLAMATION);
		    			}
            	
            	
            }
 

		} else {

			Messagebox.show("Ingrese el nombre de la oficina", "Aviso", Messagebox.OK,
					Messagebox.EXCLAMATION);

		}

	}
	
	
	 public void   onClicked(){
		 
		  Listitem   item  =   lb_officework.getSelectedItem();
		  
		  
		  
		  
		  if(item!=null){
			  
			  bn_officework.setLabel("Actualizar");
			  tb_officework.setValue( ((OficinaBean)  item.getAttribute("data")).getOfi_nombre());
			  flag = "update"; 
		  }
		  
		 
		 
	 }
	

	private void doOficinaList() {
		
		setOficinaList(getOficinaDao().doOfficeList(""));
		lb_officework.setModel(new ListModelList(getOficinaList()));
		lb_officework.setItemRenderer(new OficinaItemRenderer(infoCtrl));
		
	}

	/**
	 * getter setter
	 * 
	 * @return
	 */

	public OficinaDao getOficinaDao() {
		if (oficinaDao == null) {
			oficinaDao = new OficinaDao();
			setOficinaDao(oficinaDao);
		}
		return oficinaDao;
	}

	public void setOficinaDao(OficinaDao oficinaDao) {
		this.oficinaDao = oficinaDao;
	}

	public OficinaBean getOficinaBean() {
		return oficinaBean;
	}

	public void setOficinaBean(OficinaBean oficinaBean) {
		this.oficinaBean = oficinaBean;
	}

	public List<OficinaBean> getOficinaList() {
		return oficinaList;
	}

	public void setOficinaList(List<OficinaBean> oficinaList) {
		this.oficinaList = oficinaList;
	}

}
