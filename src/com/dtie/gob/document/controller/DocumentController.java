package com.dtie.gob.document.controller;

import java.util.HashMap;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Label;
import org.zkoss.zul.Window;

public class DocumentController extends GenericForwardComposer {

	private Label lbl_ficha_tecnica;
	private Label lbl_resolucion_jefatural;
	private Label lbl_guía_usuario;
	private Label lbl_base_legal;

	public void onClick$lbl_ficha_tecnica() {

		HashMap map = new HashMap();
		map.put("type", "ficha_tecnica");
		Window vna = null;

		if (vna == null) {
			vna = (Window) Executions.createComponents("/apps/document/infoDocument.zul", null, map);
			vna.doModal();
		}

	}

	public void onClick$lbl_resolucion_jefatural() {

		HashMap map = new HashMap();
		map.put("type", "resolucion_jefa");
		Window vna = null;
		if (vna == null) {

			vna = (Window) Executions.createComponents("/apps/document/infoDocument.zul", null, map);
			vna.doModal();
		}

	}

	public void onClick$lbl_base_legal() {

		HashMap map = new HashMap();
		map.put("type", "base_legal");
		Window vna = null;

		if (vna == null) {
			vna = (Window) Executions.createComponents("/apps/document/infoDocument.zul", null, map);
			vna.doModal();
		}

	}

}
