package com.inei.gob.model;

public class PanelBean {

	private int pan_id;
	private String pan_fecha;
	private UserBean userBean;
	private int estado;
	private String pan_dia;
	private String pan_anio;
	
	public int getPan_id() {
		return pan_id;
	}
	public void setPan_id(int pan_id) {
		this.pan_id = pan_id;
	}
	public String getPan_fecha() {
		return pan_fecha;
	}
	public void setPan_fecha(String pan_fecha) {
		this.pan_fecha = pan_fecha;
	}
	public UserBean getUserBean() {
		return userBean;
	}
	public void setUserBean(UserBean userBean) {
		this.userBean = userBean;
	}
	public int getEstado() {
		return estado;
	}
	public void setEstado(int estado) {
		this.estado = estado;
	}
	public String getPan_dia() {
		return pan_dia;
	}
	public void setPan_dia(String pan_dia) {
		this.pan_dia = pan_dia;
	}
	public String getPan_anio() {
		return pan_anio;
	}
	public void setPan_anio(String pan_anio) {
		this.pan_anio = pan_anio;
	}

}
