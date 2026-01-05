package com.dtie.gob.poll.controller;

import java.util.HashMap;

import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.Include;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Window;

public class SurveysController extends GenericForwardComposer {

	private Window wdwFormulario;
	private Button btnGuardar;
	private Listbox lbxProducto;
	private Include window_child;

	public void onCreate$wdwFormulario() {

		lbxProducto.setSelectedIndex(0);
	}
	
	
	 public void onClikc$btnGuardar() {
		 
		 
		 
		 
		 
	 }
	

	public void onSelect$lbxProducto() {

		switch (lbxProducto.getSelectedIndex()) {
		case -1:
		case -0:

			Messagebox.show("Seleccione la sede", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
			window_child.setSrc(null);
			break;

		case 1:
		case 2:
		case 3:
		case 4:
		case 5:	

			doShowForm();

			break;

		}

	}

	public void doShowForm() {

		window_child.setSrc(null);

		HashMap map = new HashMap();

		/*
		map.put("cod_sede", lb_sede.getSelectedItem().getValue().toString());
		map.put("for_codigo", getDirectorioBean().getFormatoBean().getFor_codigo());
		map.put("parametros", getParametros());
		map.put("infoCtrl", this);
		*/
		

		window_child.setSrc("/apps/form/harvestedArea.zul");
		window_child.setDynamicProperty("data", map);

	}

}
