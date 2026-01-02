package com.inei.gob.model;

public class UsuDirBean {

	private UserBean userBean;
	private DirectorioBean directorioBean;
	private String usu_dir_estado;

	public DirectorioBean getDirectorioBean() {

		if (directorioBean == null) {
			directorioBean = new DirectorioBean();
			setDirectorioBean(directorioBean);
		}

		return directorioBean;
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

	public void setDirectorioBean(DirectorioBean directorioBean) {
		this.directorioBean = directorioBean;
	}

	public String getUsu_dir_estado() {
		return usu_dir_estado;
	}

	public void setUsu_dir_estado(String usu_dir_estado) {
		this.usu_dir_estado = usu_dir_estado;
	}

}
