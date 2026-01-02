package com.inei.gob.model;

public class DirectorioBean {

	private String dir_pliego;
	private String dir_organizacion;
	private String dir_direccion;
	private String dir_telefono;
	private String dir_correo;
	private DistrictBean districtBean;
	private SectorBean sectorBean;
	private FormatoBean formatoBean;
	private DirResBean dirResBean;
	private  String  ruc;

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public DirResBean getDirResBean() {
		if (dirResBean == null) {
			dirResBean = new DirResBean();
			setDirResBean(dirResBean);
		}
		return dirResBean;
	}

	public void setDirResBean(DirResBean dirResBean) {
		this.dirResBean = dirResBean;
	}

	public String getDir_pliego() {
		return dir_pliego;
	}

	public void setDir_pliego(String dir_pliego) {
		this.dir_pliego = dir_pliego;
	}

	public String getDir_organizacion() {
		return dir_organizacion;
	}

	public void setDir_organizacion(String dir_organizacion) {
		this.dir_organizacion = dir_organizacion;
	}

	public String getDir_direccion() {
		return dir_direccion;
	}

	public void setDir_direccion(String dir_direccion) {
		this.dir_direccion = dir_direccion;
	}

	public String getDir_telefono() {
		return dir_telefono;
	}

	public void setDir_telefono(String dir_telefono) {
		this.dir_telefono = dir_telefono;
	}

	public String getDir_correo() {
		return dir_correo;
	}

	public void setDir_correo(String dir_correo) {
		this.dir_correo = dir_correo;
	}

	public DistrictBean getDistrictBean() {
		if (districtBean == null) {
			districtBean = new DistrictBean();
			setDistrictBean(districtBean);
		}
		return districtBean;
	}

	public void setDistrictBean(DistrictBean districtBean) {
		this.districtBean = districtBean;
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

	public FormatoBean getFormatoBean() {
		if (formatoBean == null) {

			formatoBean = new FormatoBean();
			setFormatoBean(formatoBean);
		}

		return formatoBean;
	}

	public void setFormatoBean(FormatoBean formatoBean) {
		this.formatoBean = formatoBean;
	}

}