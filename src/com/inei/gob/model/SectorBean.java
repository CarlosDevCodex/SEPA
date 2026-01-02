package com.inei.gob.model;

public class SectorBean {

	  
	
	
	private   String  sec_codigo;
	private   String  sec_nombre;
	private   OrgnismoBean orgnismoBean ; 
	

	public OrgnismoBean getOrgnismoBean() {
		if(orgnismoBean ==null){
			 orgnismoBean =  new OrgnismoBean();
			 setOrgnismoBean(orgnismoBean);
		}
		return orgnismoBean;
	}
	
	public void setOrgnismoBean(OrgnismoBean orgnismoBean) {
		this.orgnismoBean = orgnismoBean;
	}
	public String getSec_codigo() {
		return sec_codigo;
	}
	public void setSec_codigo(String sec_codigo) {
		this.sec_codigo = sec_codigo;
	}
	public String getSec_nombre() {
		return sec_nombre;
	}
	public void setSec_nombre(String sec_nombre) {
		this.sec_nombre = sec_nombre;
	}
	
	
	
	
	  
	
	
}
