package com.dtie.gob.consulta.controller;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;

import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.dao.DirectorioDao;

public class consultaController extends GenericForwardComposer {

	private Textbox tb_cruc;
	private Button bn_buscar;
	private Listbox lbx_directorio;
	

	

	private DirectorioDao directorioDao = null;



	public void onClick$bn_buscar() {
		
		List<DirectorioBean> directoryAll =null;
		if(directoryAll ==null)
		directoryAll = new ListModelList<DirectorioBean>();
		
		
		
		directoryAll = getDirectorioDao().doShowDirectory(tb_cruc.getValue().trim());
	
		
		if(directoryAll ==null){
			
			Messagebox.show("No existe el RUC", "Aviso", Messagebox.OK, Messagebox.ERROR);
			
			return;
		}
		
		
		lbx_directorio.setModel( new ListModelList<DirectorioBean>(directoryAll));
		lbx_directorio.setItemRenderer( new  DirectorioModeloItemRenderer());
		
		 
	
		
	
		
		
		 

	}
	
	
	
	
	public DirectorioDao getDirectorioDao() {
		if(directorioDao ==null){
			directorioDao =  new DirectorioDao();
			setDirectorioDao(directorioDao);
		}
		return directorioDao;
	}

	public void setDirectorioDao(DirectorioDao directorioDao) {
		this.directorioDao = directorioDao;
	}
	
	

}
