package com.inei.gob.model;

public class DirResBean {

	private String dir_res_anio;
	private String dir_res_mes;
	private  String dir_res_nombre;
	private String dir_res_telefono;
	private String dir_res_correo;
	private String dir_res_reg;
	private String dir_res_dia;
	private OficinaBean oficinaBean;
	private CargoBean cargoBean;

	public String getDir_res_nombre() {
		return dir_res_nombre;
	}

	public void setDir_res_nombre(String dir_res_nombre) {
		this.dir_res_nombre = dir_res_nombre;
	}

	
	public String getDir_res_anio() {
		return dir_res_anio;
	}

	public void setDir_res_anio(String dir_res_anio) {
		this.dir_res_anio = dir_res_anio;
	}

	public String getDir_res_mes() {
		return dir_res_mes;
	}

	public void setDir_res_mes(String dir_res_mes) {
		this.dir_res_mes = dir_res_mes;
	}

	public String getDir_res_telefono() {
		return dir_res_telefono;
	}

	public void setDir_res_telefono(String dir_res_telefono) {
		this.dir_res_telefono = dir_res_telefono;
	}

	public String getDir_res_correo() {
		return dir_res_correo;
	}

	public void setDir_res_correo(String dir_res_correo) {
		this.dir_res_correo = dir_res_correo;
	}

	public String getDir_res_reg() {
		return dir_res_reg;
	}

	public void setDir_res_reg(String dir_res_reg) {
		this.dir_res_reg = dir_res_reg;
	}

	public String getDir_res_dia() {
		return dir_res_dia;
	}

	public void setDir_res_dia(String dir_res_dia) {
		this.dir_res_dia = dir_res_dia;
	}

	public OficinaBean getOficinaBean() {
		if (oficinaBean == null) {
			oficinaBean = new OficinaBean();
			setOficinaBean(oficinaBean);
		}

		return oficinaBean;
	}

	public void setOficinaBean(OficinaBean oficinaBean) {
		this.oficinaBean = oficinaBean;
	}

	public CargoBean getCargoBean() {
		if (cargoBean == null) {

			cargoBean = new CargoBean();
			setCargoBean(cargoBean);

		}
		return cargoBean;
	}

	public void setCargoBean(CargoBean cargoBean) {
		this.cargoBean = cargoBean;
	}

}
