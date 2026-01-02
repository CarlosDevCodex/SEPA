package com.dtie.gob.responsible.assignment.controller;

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
import com.inei.gob.model.dao.CargoDao;

public class cargoItemRenderer implements ListitemRenderer {

	
	private    PollController infoCtrl;
	private CargoDao cargoDao;
	int i = 0;
	
	public cargoItemRenderer(PollController infoCtrl) {

		 this.infoCtrl = (PollController) infoCtrl; 
		
	}

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {
		// TODO Auto-generated method stub

		i++;

		CargoBean cargo = (CargoBean) data;

		Listcell cell = null;

		cell = new Listcell(i + "");
		cell.setParent(item);

		cell = new Listcell(cargo.getCar_nombre());
		cell.setParent(item);

		
		item.setAttribute("data", data);
		ComponentsCtrl.applyForward(item, "onClick=onClicked");
		
		cell = new Listcell();
		cell.appendChild(this.eliminarCargo(cargo, cell, item));
		
		
		

	}

	private Component eliminarCargo(final  CargoBean cargo, Listcell cell, final   Listitem item) {
		// TODO Auto-generated method stub

		final Button bn_delete = new Button();

		bn_delete.addEventListener("onClick", new org.zkoss.zk.ui.event.EventListener() {

			private boolean isAsap() {
				return false;
			}

			public void onEvent(Event event) throws Exception {

				Messagebox.show("Está seguro de eliminar el cargo", "Encuesta de Remuneraciones",
						Messagebox.OK | Messagebox.CANCEL, Messagebox.QUESTION, new EventListener() {
					@Override
					public void onEvent(Event event2) throws Exception {
						if (!"onOK".equals(event2.getName())) {

							return;

						} else {

							int i = 0;

							i = getCargoDao().doResponsibleAssignmenDelete(cargo.getCar_codigo());

							if (i == 1) {

								Messagebox.show("Se eliminó el cargo", "Encuesta de Remuneraciones",
										Messagebox.OK, Messagebox.EXCLAMATION);

								infoCtrl.doPoditionList();
								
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
	
	
	public CargoDao getCargoDao() {
		if(cargoDao==null){
			
			cargoDao =  new CargoDao();
			setCargoDao(cargoDao);
		}
		return cargoDao;
	}

	public void setCargoDao(CargoDao cargoDao) {
		this.cargoDao = cargoDao;
	}

	

}
