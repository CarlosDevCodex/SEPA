package com.inei.gob.model;

public class MasterClassBean {

	private String cod_division;
	private String cod_grupo;
	private String cod_clase;
	private String clas_nombre;
	private String clas_nom_boletin;
	private SectorBean sectorBean;
    private DirectorioBean directoryBean;

	public DirectorioBean getDirectoryBean() {
		if (directoryBean == null) {

			directoryBean = new DirectorioBean();
			setDirectoryBean(directoryBean);
		}

		return directoryBean;
	}

	public void setDirectoryBean(DirectorioBean directoryBean) {
		this.directoryBean = directoryBean;
	}

	public String getCod_division() {
		return cod_division;
	}

	public void setCod_division(String cod_division) {
		this.cod_division = cod_division;
	}

	public String getCod_grupo() {
		return cod_grupo;
	}

	public void setCod_grupo(String cod_grupo) {
		this.cod_grupo = cod_grupo;
	}

	public String getCod_clase() {
		return cod_clase;
	}

	public void setCod_clase(String cod_clase) {
		this.cod_clase = cod_clase;
	}

	public String getClas_nombre() {
		return clas_nombre;
	}

	public void setClas_nombre(String clas_nombre) {
		this.clas_nombre = clas_nombre;
	}

	public String getClas_nom_boletin() {
		return clas_nom_boletin;
	}

	public void setClas_nom_boletin(String clas_nom_boletin) {
		this.clas_nom_boletin = clas_nom_boletin;
	}

	public SectorBean getSectorBean() {
		if (sectorBean == null) {

			sectorBean = new SectorBean();
			setSectorBean(sectorBean);

		}
		return sectorBean;
	}

	public void setSectorBean(SectorBean sectorBean) {
		this.sectorBean = sectorBean;
	}

	/*
	 * is the concatenation of the fields: "cod_division", "cod_grupo", and
	 * "cod_clase"
	 * 
	 */

}
