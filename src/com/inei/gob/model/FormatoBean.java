package com.inei.gob.model;

public class FormatoBean {

	 private  String   for_codigo ;
	 private  String   for_nombre ;
	 private  int cantidad_for;  
	 private SectorBean  sectorBean;  
	 
	public SectorBean getSectorBean() {
		 if(sectorBean ==null){
			 sectorBean = new SectorBean();
			 setSectorBean(sectorBean); 
		 }
		
		return sectorBean;
	}
	public void setSectorBean(SectorBean sectorBean) {
		this.sectorBean = sectorBean;
	}
	public int getCantidad_for() {
		return cantidad_for;
	}
	public void setCantidad_for(int cantidad_for) {
		this.cantidad_for = cantidad_for;
	}
	public String getFor_codigo() {
		return for_codigo;
	}
	public void setFor_codigo(String for_codigo) {
		this.for_codigo = for_codigo;
	}
	public String getFor_nombre() {
		return for_nombre;
	}
	public void setFor_nombre(String for_nombre) {
		this.for_nombre = for_nombre;
	}
	 
	
}
