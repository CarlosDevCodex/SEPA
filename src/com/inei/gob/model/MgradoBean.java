package com.inei.gob.model;

public class MgradoBean {

	private MregimenBean mregimenBean;
	private String gra_codigo;
	private String gra_nombre;
	private int cantidad_gra;

	public MregimenBean getMregimenBean() {
		if (mregimenBean == null) {

			mregimenBean = new MregimenBean();
			setMregimenBean(mregimenBean);
		}

		return mregimenBean;
	}

	public void setMregimenBean(MregimenBean mregimenBean) {
		this.mregimenBean = mregimenBean;
	}

	public String getGra_codigo() {
		return gra_codigo;
	}

	public void setGra_codigo(String gra_codigo) {
		this.gra_codigo = gra_codigo;
	}

	public String getGra_nombre() {
		return gra_nombre;
	}

	public void setGra_nombre(String gra_nombre) {
		this.gra_nombre = gra_nombre;
	}

	public int getCantidad_gra() {
		return cantidad_gra;
	}

	public void setCantidad_gra(int cantidad_gra) {
		this.cantidad_gra = cantidad_gra;
	}
}
