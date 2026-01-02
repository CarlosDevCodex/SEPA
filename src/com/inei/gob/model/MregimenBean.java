package com.inei.gob.model;

public class MregimenBean {

    private  FormatoBean formatoBean;	
	private String reg_codigo;
	private String reg_nombre;
	private int cantidad_reg;
	

 	public FormatoBean getFormatoBean() {
 		
 		if(formatoBean ==null){
 			
 			formatoBean =  new FormatoBean();
 			 setFormatoBean(formatoBean);
 		}
 		
		return formatoBean;
	}
	public void setFormatoBean(FormatoBean formatoBean) {
		this.formatoBean = formatoBean;
	}
	
	
	
	public String getReg_codigo() {
		return reg_codigo;
	}
	public void setReg_codigo(String reg_codigo) {
		this.reg_codigo = reg_codigo;
	}
	public String getReg_nombre() {
		return reg_nombre;
	}
	public void setReg_nombre(String reg_nombre) {
		this.reg_nombre = reg_nombre;
	}
	public int getCantidad_reg() {
		return cantidad_reg;
	}
	public void setCantidad_reg(int cantidad_reg) {
		this.cantidad_reg = cantidad_reg;
	}
	

}