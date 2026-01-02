package com.inei.gob.price.controller;

import java.util.ArrayList;
import java.util.List;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Window;

import com.inei.gob.model.MovementView;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.util.Fecha;

@SuppressWarnings("serial")
public class PreviusPrice extends GenericForwardComposer {

	private Window wdw_price;
	private Listbox lb_previus_month;
	private List<MovementView> movementList = null;

	public void onCreate$wdw_price() {

		if (Sessions.getCurrent().getAttribute("session") != null) {

			if (arg.containsKey("infoCtrl") && arg.containsKey("movementList")) {
				
				this.movementList =  (ArrayList<MovementView>) arg.get("movementList"); 
				
				doPreviusMonthList( this.movementList);
				wdw_price.doModal();

			} else {

				wdw_price.detach();

			}

		} else {

			Executions.sendRedirect("/index.zul");

		}

	}

	private void doPreviusMonthList(List<MovementView> movementList ) {

		lb_previus_month.setModel(new ListModelList(movementList));
		lb_previus_month.setItemRenderer(new PreviusPriceItemRenderer());

	}

}
