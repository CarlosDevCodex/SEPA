package com.inei.gob.model;

public class EntidadBean {

	
	private SectorBean sectorBean;
	private String ent_codigo;
	private String ent_nombre;
	
	public SectorBean getSectorBean() {
		if(sectorBean == null ){
			 
			sectorBean = new  SectorBean();
			 setSectorBean(sectorBean);
			
		}
		
		return sectorBean;
	}
	public void setSectorBean(SectorBean sectorBean) {
		this.sectorBean = sectorBean;
	}
	public String getEnt_codigo() {
		return ent_codigo;
	}
	public void setEnt_codigo(String ent_codigo) {
		this.ent_codigo = ent_codigo;
	}
	public String getEnt_nombre() {
		return ent_nombre;
	}
	public void setEnt_nombre(String ent_nombre) {
		this.ent_nombre = ent_nombre;
	}


	
	
	
}
