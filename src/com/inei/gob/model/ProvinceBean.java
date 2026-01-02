package com.inei.gob.model;

public class ProvinceBean {
	
	
	 private   String   prov_codigo;
	 private   String   prov_nombre;
	 private   DepartmentBean  departmentBean;
	 
	 
	public String getProv_codigo() {
		return prov_codigo;
	}
	public void setProv_codigo(String prov_codigo) {
		this.prov_codigo = prov_codigo;
	}
	public String getProv_nombre() {
		return prov_nombre;
	}
	public void setProv_nombre(String prov_nombre) {
		this.prov_nombre = prov_nombre;
	}
	public DepartmentBean getDepartmentBean() {
		 if(departmentBean ==null){
			 	
			 departmentBean = new DepartmentBean();
			 setDepartmentBean(departmentBean);
			 
		 }
		
		return departmentBean;
	}
	public void setDepartmentBean(DepartmentBean departmentBean) {
		this.departmentBean = departmentBean;
	} 
	

}
