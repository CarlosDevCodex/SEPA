package com.inei.gob.document.controller;





import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Iframe;
import org.zkoss.zul.Window;


public class documentController  extends GenericForwardComposer {
	
	  
	  private  Iframe ifr_document;
	  private   Window  wdw_coument;
	  
	   public void  onCreate$wdw_coument(){
		   


		   
			ifr_document.setSrc("/documento/Formularios_FG.pdf");

		   
	   }
	  
	   

}
