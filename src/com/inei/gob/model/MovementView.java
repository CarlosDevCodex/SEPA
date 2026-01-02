package com.inei.gob.model;


import java.util.Date;

public class MovementView {

	private DirectorioBean directoryBean;
	private String com_orden;
	private SectorBean sectorBean;
	private MasterClassBean masterClassBean;
	private String cod_linea;
	private String cod_producto;
	private String prod_nombre;
	private String var_estado;
	private String movdet_anio;
	private String movdet_mes;

	private float movdet_precioant;
	private String movdet_ceant;

	private float movdet_precioact;

	private String movdet_ce;

	private String movdet_dia;
	private UnitMeasureBean unitMeasureBean;
	private String var_marca;
	private String var_modelo;
	private String var_capacidad;
	private String var_presentacion;

	private String  modet_fecvar;


	private String movdet_tipo_precio;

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

	public String getCom_orden() {
		return com_orden;
	}

	public void setCom_orden(String com_orden) {
		this.com_orden = com_orden;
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

	public MasterClassBean getMasterClassBean() {

		if (masterClassBean == null) {

			masterClassBean = new MasterClassBean();
			setMasterClassBean(masterClassBean);

		}

		return masterClassBean;
	}

	public void setMasterClassBean(MasterClassBean masterClassBean) {
		this.masterClassBean = masterClassBean;
	}

	public String getCod_linea() {
		return cod_linea;
	}

	public void setCod_linea(String cod_linea) {
		this.cod_linea = cod_linea;
	}

	public String getCod_producto() {
		return cod_producto;
	}

	public void setCod_producto(String cod_producto) {
		this.cod_producto = cod_producto;
	}

	public String getProd_nombre() {
		return prod_nombre;
	}

	public void setProd_nombre(String prod_nombre) {
		this.prod_nombre = prod_nombre;
	}

	public String getVar_estado() {
		return var_estado;
	}

	public void setVar_estado(String var_estado) {
		this.var_estado = var_estado;
	}

	public String getMovdet_anio() {
		return movdet_anio;
	}

	public void setMovdet_anio(String movdet_anio) {
		this.movdet_anio = movdet_anio;
	}

	public String getMovdet_mes() {
		return movdet_mes;
	}

	public void setMovdet_mes(String movdet_mes) {
		this.movdet_mes = movdet_mes;
	}

	public String getMovdet_ce() {
		return movdet_ce;
	}

	public void setMovdet_ce(String movdet_ce) {
		this.movdet_ce = movdet_ce;
	}

	public String getMovdet_dia() {
		return movdet_dia;
	}

	public void setMovdet_dia(String movdet_dia) {
		this.movdet_dia = movdet_dia;
	}

	public UnitMeasureBean getUnitMeasureBean() {

		if (unitMeasureBean == null) {

			unitMeasureBean = new UnitMeasureBean();
			setUnitMeasureBean(unitMeasureBean);
		}

		return unitMeasureBean;
	}

	public void setUnitMeasureBean(UnitMeasureBean unitMeasureBean) {
		this.unitMeasureBean = unitMeasureBean;
	}

	public String getVar_marca() {
		return var_marca;
	}

	public void setVar_marca(String var_marca) {
		this.var_marca = var_marca;
	}

	public String getVar_modelo() {
		return var_modelo;
	}

	public void setVar_modelo(String var_modelo) {
		this.var_modelo = var_modelo;
	}

	public String getVar_capacidad() {
		return var_capacidad;
	}

	public void setVar_capacidad(String var_capacidad) {
		this.var_capacidad = var_capacidad;
	}

	public String getVar_presentacion() {
		return var_presentacion;
	}

	public void setVar_presentacion(String var_presentacion) {
		this.var_presentacion = var_presentacion;
	}

	public float getMovdet_precioant() {
		return movdet_precioant;
	}

	public void setMovdet_precioant(float movdet_precioant) {
		this.movdet_precioant = movdet_precioant;
	}

	public String getMovdet_ceant() {
		return movdet_ceant;
	}

	public void setMovdet_ceant(String movdet_ceant) {
		this.movdet_ceant = movdet_ceant;
	}

	public float getMovdet_precioact() {
		return movdet_precioact;
	}

	public void setMovdet_precioact(float movdet_precioact) {
		this.movdet_precioact = movdet_precioact;
	}

	public String getModet_fecvar() {
		return modet_fecvar;
	}

	public void setModet_fecvar(String modet_fecvar) {
		this.modet_fecvar = modet_fecvar;
	}

	public String getMovdet_tipo_precio() {
		return movdet_tipo_precio;
	}

	public void setMovdet_tipo_precio(String movdet_tipo_precio) {
		this.movdet_tipo_precio = movdet_tipo_precio;
	}

}
