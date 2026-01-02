package com.dtie.gob.infodocument.controller;

import java.util.HashMap;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Iframe;
import org.zkoss.zul.Window;

public class InfoController extends GenericForwardComposer {

	private Iframe ifr_document;

	private Window wdw_infoDocument;
	private String type = null;

	public void onCreate$wdw_infoDocument(){
		  
		  if(arg.containsKey("type")){
			  type =  (String)arg.get("type");
			   if(type.equals("ficha_tecnica")){
				   wdw_infoDocument.setTitle("Ficha Técnica Amplia Muestra");
				   ifr_document.setSrc("/documento/Ficha_Tecnica_amplia_muestra.pdf");
				   
			   }else   if(type.equals("resolucion_jefa")){
				   wdw_infoDocument.setTitle("R. J. de Encuesta de Remuneraciones");
				   ifr_document.setSrc("/documento/R_J_de_Encuesta_de_Remuneraciones.pdf");
            	   
               } else  if (type.equals("base_legal")){
            	   
            	   wdw_infoDocument.setTitle("Base Legal");
				   ifr_document.setSrc("/documento/Base_Legal.pdf");
            	   
				   
               }
			   
			   
				   
		  
		  }
		  
	  }

}
