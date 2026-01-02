package com.inei.gob.model;

public class DistrictBean {

	
	private ProvinceBean provinceBean;
	private String dist_codigo;
	private String dist_nombre;

	
	
	

	public ProvinceBean getProvinceBean() {
		if(provinceBean ==null ){
			provinceBean = new  ProvinceBean();
			setProvinceBean(provinceBean);
			
		}
		return provinceBean;
	}

	public void setProvinceBean(ProvinceBean provinceBean) {
		this.provinceBean = provinceBean;
	}
	
	

	public String getDist_codigo() {
		return dist_codigo;
	}

	public void setDist_codigo(String dist_codigo) {
		this.dist_codigo = dist_codigo;
	}

	public String getDist_nombre() {
		return dist_nombre;
	}

	public void setDist_nombre(String dist_nombre) {
		this.dist_nombre = dist_nombre;
	}

}
