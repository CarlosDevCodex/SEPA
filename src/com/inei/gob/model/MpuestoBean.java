package com.inei.gob.model;

public class MpuestoBean {

	private MgradoBean mgradoBean;
	private String pue_codigo;
	private String pue_nombre;
	private int cantidad_pue;
	
	public MgradoBean getMgradoBean() {
		
		if (mgradoBean == null) {
			mgradoBean = new MgradoBean();
			setMgradoBean(mgradoBean);
		}
		
		return mgradoBean;
	}
	public void setMgradoBean(MgradoBean mgradoBean) {
		this.mgradoBean = mgradoBean;
	}
	public String getPue_codigo() {
		return pue_codigo;
	}
	public void setPue_codigo(String pue_codigo) {
		this.pue_codigo = pue_codigo;
	}
	public String getPue_nombre() {
		return pue_nombre;
	}
	public void setPue_nombre(String pue_nombre) {
		this.pue_nombre = pue_nombre;
	}
	public int getCantidad_pue() {
		return cantidad_pue;
	}
	public void setCantidad_pue(int cantidad_pue) {
		this.cantidad_pue = cantidad_pue;
	}
	
	
}