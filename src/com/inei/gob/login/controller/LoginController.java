package com.inei.gob.login.controller;


import org.zkoss.zk.ui.Executions;



import org.zkoss.zk.ui.Sessions;

//   
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

import com.inei.gob.model.UserBean;
import com.inei.gob.model.dao.UserDao;
// MEDICIÓN 
// MATERIALES
// MANO DE OBRA
// MÁQUINAS 
// METODOS 
// MEDIO AMBIENTE
@SuppressWarnings("rawtypes")
public class LoginController extends GenericForwardComposer {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Textbox txt_user;
	private Textbox txt_password;
	@SuppressWarnings("unused")
	private Button btn_accept;
	private UserBean userBean;
	@SuppressWarnings("unused")
	private Window wdw_login;
	private UserDao userDao;



	public void onClick$btn_accept(Event e) {

		if (txt_user.getValue().trim().length() == 0) {
        /// MEDICION
			Messagebox.show("Error ingrese el usuario", "Aviso", Messagebox.OK, Messagebox.ERROR);
			return;
		}

		if (txt_password.getValue().trim().length() == 0) {

			Messagebox.show("Error ingrese la contraseña", "Aviso", Messagebox.OK, Messagebox.ERROR);
			return;
		}

		doValidate();
		
		
	}

	private void doValidate() {

		setUserBean(getUserDao().doAuteticationUser(txt_user.getValue(), txt_password.getValue().trim()));
		
		if(getUserBean().getUsu_estado() == 0) {
			
			Messagebox.show("Consulte al administrador para activar el usuario", "Aviso", Messagebox.OK, Messagebox.ERROR);
			
			return;
		}
		
		if(getUserBean().getUsu_id() <= 0) {
			Messagebox.show("Error el usuario no existe", "Aviso", Messagebox.OK, Messagebox.ERROR);
			return;
		}

		doCallPageController();

	}

	private void doCallPageController() {

		Sessions.getCurrent().setAttribute("session", getUserBean());
		Executions.sendRedirect("/apps/SpecialSurveyAgroExportProduct.zul");

	}

	/****
	 * 
	 * GETTER SETTER
	 */

	protected  UserDao getUserDao() {
		if (userDao == null) {

			userDao = new UserDao();
			setUserDao(userDao);

		}
		return userDao;
	}

	protected void setUserDao(UserDao userDao) {
		this.userDao = userDao;
	}

	protected UserBean getUserBean() {
		if (userBean == null) {
			userBean = new UserBean();
			setUserBean(userBean);
		}
		return userBean;
	}

	protected void setUserBean(UserBean userBean) {
		this.userBean = userBean;
	}

}
