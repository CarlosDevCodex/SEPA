 	package com.dtie.gob.Office.Work.Controller.controller;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.sys.ComponentsCtrl;
import org.zkoss.zul.Button;
import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;
import org.zkoss.zul.Messagebox;

import com.dtie.gob.poll.controller.PollController;
import com.inei.gob.model.CargoBean;
import com.inei.gob.model.OficinaBean;
import com.inei.gob.model.dao.CargoDao;
import com.inei.gob.model.dao.OficinaDao;

public class OficinaItemRenderer implements ListitemRenderer {

	private OficinaDao oficinaDao;

	int i = 0;
	
	private   PollController   infoCtrl;

	public OficinaItemRenderer(PollController infoCtrl) {
		// TODO Auto-generated constructor stub
		
		this.infoCtrl  = (PollController) infoCtrl;
		
	}

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub

		i++;

		OficinaBean oficina = (OficinaBean) data;

		Listcell cell = null;

		cell = new Listcell(i + "");
		cell.setParent(item);

		cell = new Listcell(oficina.getOfi_nombre());
		cell.setParent(item);

		
		
		cell = new Listcell();
		cell.appendChild(this.eliminarCargo(oficina, cell, item));
		
		
		item.setAttribute("data", data);
		ComponentsCtrl.applyForward(item, "onClick=onClicked");
		
		

	}

	private Component eliminarCargo(final OficinaBean oficina, Listcell cell, final Listitem item) {
		// TODO Auto-generated method stub

		final Button bn_delete = new Button();

		bn_delete.addEventListener("onClick", new org.zkoss.zk.ui.event.EventListener() {

			private boolean isAsap() {
				return false;
			}

			public void onEvent(Event event) throws Exception {

				Messagebox.show("Está seguro de eliminar", "Encuesta de Remuneraciones",
						Messagebox.OK | Messagebox.CANCEL, Messagebox.QUESTION, new EventListener() {
					@Override
					public void onEvent(Event event2) throws Exception {
						if (!"onOK".equals(event2.getName())) {

							return;

						} else {

							int i = 0;

							i = getOficinaDao().doOfficeDelete(oficina.getOfi_codigo());

							if (i == 1) {

								Messagebox.show("Se eliminó", "Encuesta de Remuneraciones", Messagebox.OK,
										Messagebox.EXCLAMATION);
 
								 infoCtrl.doOfficeList();
								
								item.setVisible(i == 1 ? false : true);

							} else {

								Messagebox.show("Verifique que los datos sean los correctos",
										"Encuesta de Remuneraciones", Messagebox.OK, Messagebox.EXCLAMATION);
							}
							return;
						}
					}
				});
			}
		});

		bn_delete.setStyle("width:50px;height:20px;");
		bn_delete.setImage("/images/btn_delete_16x16.gif");
		cell.appendChild(bn_delete);
		cell.setParent(item);
		return bn_delete;
	}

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
	
	

}
