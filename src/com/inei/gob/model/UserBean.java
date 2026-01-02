package com.inei.gob.model;

public class UserBean {

	private int usu_id = 0;
	private String usu_login;
	private String usu_clave;
	private String usu_nombre;
	private String usu_apellido;
	private int usu_estado;
	private String usu_fec_cre;
	private String usu_fec_act;
	private EntidadBean EntidadBean;
	private DirectorioBean directorioBean;

	public int getUsu_id() {
		return usu_id;
	}

	public void setUsu_id(int usu_id) {
		this.usu_id = usu_id;
	}

	public String getUsu_login() {
		return usu_login;
	}

	public void setUsu_login(String usu_login) {
		this.usu_login = usu_login;
	}

	public String getUsu_clave() {
		return usu_clave;
	}

	public void setUsu_clave(String usu_clave) {
		this.usu_clave = usu_clave;
	}

	public String getUsu_nombre() {
		return usu_nombre;
	}

	public void setUsu_nombre(String usu_nombre) {
		this.usu_nombre = usu_nombre;
	}

	public String getUsu_apellido() {
		return usu_apellido;
	}

	public void setUsu_apellido(String usu_apellido) {
		this.usu_apellido = usu_apellido;
	}

	public int getUsu_estado() {
		return usu_estado;
	}

	public void setUsu_estado(int usu_estado) {
		this.usu_estado = usu_estado;
	}

	public String getUsu_fec_cre() {
		return usu_fec_cre;
	}

	public void setUsu_fec_cre(String usu_fec_cre) {
		this.usu_fec_cre = usu_fec_cre;
	}

	public String getUsu_fec_act() {
		return usu_fec_act;
	}

	public void setUsu_fec_act(String usu_fec_act) {
		this.usu_fec_act = usu_fec_act;
	}

	public EntidadBean getEntidadBean() {
		return EntidadBean;
	}

	public void setEntidadBean(EntidadBean entidadBean) {
		EntidadBean = entidadBean;
	}

	public DirectorioBean getDirectorioBean() {
		if (directorioBean == null) {

			directorioBean = new DirectorioBean();
			setDirectorioBean(directorioBean);
		}
		return directorioBean;
	}

	public void setDirectorioBean(DirectorioBean directorioBean) {
		this.directorioBean = directorioBean;
	}

}
