package com.dtie.gob.other.controller;




import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.Label;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

import com.inei.gob.defense.controller.FormDefenseController;
import com.inei.gob.model.Parametros;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.dao.MpuestoDao;



public class OtherController extends GenericForwardComposer {

	private Window wn_addOther;
	private Textbox tb_position;
	private Button bn_add;
	private Parametros paramter;
	private MpuestoDao mPuestoDao = null;
	private String for_code;
	private String reg_code;
	private String gra_code;
	private String cod_sede;
	
	private  Label  lbl_msg;
	
	private FormDefenseController infoCtrl;
	
	private UserBean userBean;

	public OtherController() {

		if (Sessions.getCurrent().getAttribute("session") == null)
			Executions.sendRedirect("/index.zul");

	}

	public void onCreate$wn_addOther() {

		
		 
		 
		
		
		setUserBean(null);
		setUserBean((UserBean) Sessions.getCurrent().getAttribute("session"));

		if (arg.containsKey("parameter") && arg.containsKey("for_code") && arg.containsKey("reg_code")
				&& arg.containsKey("gra_code") && arg.containsKey("cod_sede")) {

			setParamter((Parametros) arg.get("parameter"));
			for_code = (String) arg.get("for_code");
			reg_code = (String) arg.get("reg_code");
			gra_code = (String) arg.get("gra_code");
			cod_sede = (String) arg.get("cod_sede");

		} else {

			for_code = null;
			reg_code = null;
			gra_code = null;
			wn_addOther.detach();

		}

		if (arg.containsKey("infoCtrl")) {

			infoCtrl = (FormDefenseController) arg.get("infoCtrl");

		} else {

			infoCtrl = null;
		}

	}

	public void onClick$bn_add() {

		
		
		 String  pue_codigo =  null;
		 int    flag =  0;
		 
		 flag = getmPuestoDao().existsEmployment(cod_sede, 
				                          for_code, 
				                          getUserBean().getDirectorioBean().getDir_pliego(), 
				                          reg_code, 
				                          gra_code, 
				                          tb_position.getValue().trim());
		 if(flag>0){
			 
			 lbl_msg.setStyle("color:red");
			 lbl_msg.setValue("El cargo ingresado existe!");
			return;
			
		 }else {
			 lbl_msg.setValue(null);
			 
		 }
		 

		 
		 pue_codigo = getmPuestoDao().AssignEmployment(
				getUserBean().getDirectorioBean().getDir_pliego(), 
				for_code, 
				reg_code,
				gra_code, 
				tb_position.getValue().trim(), 
				getParamter().getAnio(), 
				getParamter().getMes(),
				cod_sede
				);
		 
		 
		 
		Messagebox.show(
		pue_codigo.trim().length()>0  ? "Se ha guardado satisfactoriamente. Cierre la ventana." : "Verifique el cargo ingresado.",
		"Aviso", Messagebox.OK, pue_codigo.trim().length()>0  ? Messagebox.INFORMATION : Messagebox.EXCLAMATION);

		if (pue_codigo != null){
						
			System.out.println( "===============================================================" );
			System.out.println( "getParamter().getAnio()  =>" + getParamter().getAnio() );
			System.out.println( "getParamter().getAnio()  =>" + getParamter().getMes());
			System.out.println( "getDir_pliego()  =>" + getUserBean().getDirectorioBean().getDir_pliego());
			System.out.println("for_code  =>" +  for_code);
			System.out.println( "reg_code  =>" + reg_code);
			System.out.println( "gra_code  =>" +  gra_code);
			System.out.println( "cod_sede  =>" +  cod_sede);
			System.out.println( "===========================================================" );
			
			
			
			infoCtrl.doMovimientoList(
					getParamter().getAnio(), 
					getParamter().getMes(),
					getUserBean().getDirectorioBean().getDir_pliego(),
					for_code,
					reg_code,
					gra_code, 
					cod_sede);
		
		}
		
	}
	
	
	
	

	public MpuestoDao getmPuestoDao() {
		if (mPuestoDao == null) {

			mPuestoDao = new MpuestoDao();
			setmPuestoDao(mPuestoDao);

		}
		return mPuestoDao;
	}

	public void setmPuestoDao(MpuestoDao mPuestoDao) {
		this.mPuestoDao = mPuestoDao;
	}

	public Parametros getParamter() {

		if (paramter == null) {
			paramter = new Parametros();
			setParamter(paramter);
		}
		return paramter;
	}

	public void setParamter(Parametros paramter) {
		this.paramter = paramter;
	}

	public UserBean getUserBean() {
		if (userBean == null) {
			userBean = new UserBean();
			setUserBean(userBean);
		}
		return userBean;
	}

	public void setUserBean(UserBean userBean) {
		this.userBean = userBean;
	}

}
