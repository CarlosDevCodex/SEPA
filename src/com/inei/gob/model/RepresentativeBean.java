package com.inei.gob.model;

import java.util.Date;

public class RepresentativeBean {

	private Date  fecha;
	private String repres_nombre;
	private    int  cod_cargo;
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public String getRepres_nombre() {
		return repres_nombre;
	}
	public void setRepres_nombre(String repres_nombre) {
		this.repres_nombre = repres_nombre;
	}
	public int getCod_cargo() {
		return cod_cargo;
	}
	public void setCod_cargo(int cod_cargo) {
		this.cod_cargo = cod_cargo;
	}
	

	


}
