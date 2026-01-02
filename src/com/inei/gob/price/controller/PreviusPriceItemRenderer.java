package com.inei.gob.price.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.MovementView;

public class PreviusPriceItemRenderer implements ListitemRenderer {
	private int k = 1;

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {

		MovementView move = (MovementView) data;

		Listcell cell = null;

		cell = new Listcell(String.valueOf(k++));
		cell.setParent(item);

		cell = new Listcell(move.getMasterClassBean().getCod_division() + move.getMasterClassBean().getCod_grupo()
				+ move.getMasterClassBean().getCod_clase() + move.getCod_linea() + move.getCod_producto());
		cell.setParent(item);

		cell = new Listcell(move.getProd_nombre() + " - " + move.getVar_marca() + " - " + move.getVar_modelo() + " - "
				+ move.getVar_capacidad() + " - " + move.getVar_presentacion());
		cell.setParent(item);

		cell = new Listcell(move.getUnitMeasureBean().getUnid_abrev());
		cell.setParent(item);

		cell = new Listcell(String.valueOf(move.getMovdet_precioant()));
		cell.setParent(item);

	}

}
