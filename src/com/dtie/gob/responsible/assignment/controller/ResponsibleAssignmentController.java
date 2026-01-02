package com.dtie.gob.responsible.assignment.controller;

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
import com.inei.gob.model.CargoBean;
import com.inei.gob.model.OficinaBean;
import com.inei.gob.model.dao.CargoDao;

public class ResponsibleAssignmentController extends GenericForwardComposer {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Window wn_responsibleAssignment;
	private Textbox tb_responsibleAssignment;
	private Button bn_responsibleAssignment;
	private Listbox lb_responsibleAssignment;
	private CargoDao cargoDao;
	private CargoBean cargoBean;
	private List<CargoBean> cargoList;
	private PollController infoCtrl;

	private String flag = "";

	public void onCreate$wn_responsibleAssignment() {

		if (arg.containsKey("infoCtrl")) {

			infoCtrl = (PollController) arg.get("infoCtrl");
			doCargoiList();

		} else {

			wn_responsibleAssignment.detach();

		}

	}

	public void onClick$bn_responsibleAssignment() {

		if (tb_responsibleAssignment.getValue().trim().length() > 0) {

			int i = 0;

			for (CargoBean cargo : getCargoList()) {

				if (cargo.getCar_nombre().trim().compareTo(tb_responsibleAssignment.getValue().trim()) == 0) {

					Messagebox.show("Ya existe", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

					i++;
					break;
				}

			}

			if (i == 1)
				return;
			int state  = 0;
			
			if (flag.trim().equals("update")) {

				 state = getCargoDao().doResponsibleAssignmenUpdate(((CargoBean)lb_responsibleAssignment.getSelectedItem().getAttribute("data")).getCar_codigo().trim(),tb_responsibleAssignment.getValue().trim());

				if (state > 0) {
					Messagebox.show("Se actualizó", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
					doCargoiList();
					tb_responsibleAssignment.setValue("");
					infoCtrl.doPoditionList();

				} else {

					Messagebox.show("Verifique los datos", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
				}
				

		     } else {
			
			
			 state = getCargoDao().doResponsibleAssignmenInsert(tb_responsibleAssignment.getValue().trim());

			if (state > 0) {
				Messagebox.show("Se ingresó un cargo", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
				doCargoiList();
				tb_responsibleAssignment.setValue("");
				infoCtrl.doPoditionList();

			} else {

				Messagebox.show("Verifique los datos", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
			}
			
			
			
			

		}
			
			
		} else {

			Messagebox.show("Ingrese el nombre del Cargo", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

		}

	}

	public void onClicked() {

		Listitem item = lb_responsibleAssignment.getSelectedItem();

		if (item != null) {

			bn_responsibleAssignment.setLabel("Actualizar");
			tb_responsibleAssignment.setValue(((CargoBean) item.getAttribute("data")).getCar_nombre());
			flag = "update";
		}

	}

	private void doCargoiList() {

		setCargoList(getCargoDao().doResponsibleAssignmentList(""));

		lb_responsibleAssignment.setModel(new ListModelList(getCargoList()));
		lb_responsibleAssignment.setItemRenderer(new cargoItemRenderer(infoCtrl));

	}

	/*
	 * GETTER SETTER
	 * 
	 */

	public CargoDao getCargoDao() {
		if (cargoDao == null) {
			cargoDao = new CargoDao();
			setCargoDao(cargoDao);
		}
		return cargoDao;
	}

	public void setCargoDao(CargoDao cargoDao) {
		this.cargoDao = cargoDao;
	}

	public CargoBean getCargoBean() {
		return cargoBean;
	}

	public void setCargoBean(CargoBean cargoBean) {
		this.cargoBean = cargoBean;
	}

	public List<CargoBean> getCargoList() {
		return cargoList;
	}

	public void setCargoList(List<CargoBean> cargoList) {
		this.cargoList = cargoList;
	}

}
