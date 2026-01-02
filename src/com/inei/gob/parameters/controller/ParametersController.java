package com.inei.gob.parameters.controller;

import java.util.HashMap;



import org.apache.poi.hssf.record.CalcCountRecord;
import org.zkoss.zk.ui.Execution;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.WrongValueException;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.Label;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

import com.dtie.gob.poll.controller.PollController;
import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.Parametros;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.UsuDirBean;
import com.inei.gob.model.dao.DirectorioDao;
import com.inei.gob.model.util.Fecha;

public class ParametersController extends GenericForwardComposer {

	private Label ll_entity;
	private DirectorioBean directorioBean;
	private DirectorioDao directorioDao;
	private UserBean usuarioBean;
	private Window wdw_parameters;

	private Button bt_accept;
	private Button bt_exit;
	private int year;
	private String month;
	private  String estado;
	private Textbox tb_year;
	private Listbox lb_month;
	private  String  dir_pliego;

	private   PollController infoCtrl;
	 


	private  Parametros  parametros; 

	public ParametersController() {
		if (Sessions.getCurrent().getAttribute("session") == null)
			Executions.sendRedirect("/index.zul");
	}

	// tb_year

	public void onCreate$wdw_parameters() {
 
		
		setUsuarioBean(null);
		setUsuarioBean((UserBean) Sessions.getCurrent().getAttribute("session"));
		
		if(arg.containsKey("state")){
			
			 setEstado((String)arg.get("state")  );
			
			  if(getEstado().trim().equals("show")){
			
				  setDirectorioBean(getDirectorioDao().doShowDirectoryReason(getUsuarioBean().getDirectorioBean().getDir_pliego()));
				  ll_entity.setValue(getDirectorioBean().getDir_organizacion());
				  tb_year.setValue(String.valueOf(getYear()));
				  doMonthSelect(getMonth());
					
				  infoCtrl = (PollController) arg.get("infoCtrl");
					 
					 
			  }else if(getEstado().trim().equals("show_")){
				  
				    setDir_pliego((String) arg.get("dir_pliego"));
				    setParametros( (Parametros) arg.get("parameters") );
				    infoCtrl = (PollController) arg.get("infoCtrl");
				    ll_entity.setValue(getDir_pliego());
				    tb_year.setValue(getParametros().getAnio());
				    doMonthSelect( getParametros().getMes());
				  
			  }
			
		}else{
			
			
			
		}
		
		
		
		
		
		
		
		

	}

	public void onClick$bt_accept(){
		
		if (Integer.valueOf(tb_year.getValue()) >= getYear()
				&& Integer.valueOf(tb_year.getValue()) <= Integer.valueOf(new Fecha().getYear())) {

			 getParametros().setAnio(tb_year.getValue().trim());
			 getParametros().setMes(lb_month.getSelectedItem().getValue().toString());
			 infoCtrl.doShowDirectory( getParametros());
			 wdw_parameters.detach();
			 
			
		} else {
			
			throw new WrongValueException(tb_year, "El año ingresado no es válido");
			
		}

	}

	private void doMonthSelect(String index) {

		int i = 0;

		for (Listitem item : lb_month.getItems()){
			
			if (lb_month.getItems().get(i).getValue().toString().compareTo(index) == 0) {
				lb_month.setSelectedIndex(i);
				break;
			}
			i++;
		}

	}

	public void onClick$bt_exit() {

		Sessions.getCurrent().removeAttribute("session");
		Executions.sendRedirect("/index.zul");

	}

	public DirectorioBean getDirectorioBean() {
		return directorioBean;
	}

	public void setDirectorioBean(DirectorioBean directorioBean) {
		this.directorioBean = directorioBean;
	}

	public DirectorioDao getDirectorioDao() {
		if (directorioDao == null) {
			directorioDao = new DirectorioDao();
			setDirectorioDao(directorioDao);
		}
		return directorioDao;
	}

	public void setDirectorioDao(DirectorioDao directorioDao) {
		this.directorioDao = directorioDao;
	}

	public UserBean getUsuarioBean() {

		if (usuarioBean == null) {
			usuarioBean = new UserBean();
			setUsuarioBean(usuarioBean);

		}
		return usuarioBean;
	}

	public void setUsuarioBean(UserBean usuarioBean) {
		this.usuarioBean = usuarioBean;
	}

	public int getYear() {
		return 2016;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getMonth() {
		return "01";
	}

	public void setMonth(String month) {
		this.month = month;
	}
	
	public Parametros getParametros() {
		
		if(parametros ==null){
			parametros =  new Parametros();
			setParametros(parametros);
			
		}
		return parametros;
	}

	public void setParametros(Parametros parametros) {
		this.parametros = parametros;
	}
	
	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	 public String getDir_pliego() {
		return dir_pliego;
	}

	public void setDir_pliego(String dir_pliego) {
		this.dir_pliego = dir_pliego;
	}

}
