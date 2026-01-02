package com.inei.gob.model;

public class MovimientoBean {

	private MpuestoBean mpuestoBean;
	private String mov_anio;
	private String mov_mes;
	private String mov_nombrado;
	private String mov_contratado;
	private String mov_otr_pob;
	private String mov_remu_imp;
	private String mov_car_soc;
	private String mov_ing_no_di;
	private String mov_aeta;
	private String mov_cafae;
	private String mov_otr_inc;
	private String cod_sede;
	private String mov_personal;
	private String mov_aguinaldo;
	private String mov_grati;
	private String mov_observacion;

	public String getMov_aguinaldo() {
		return mov_aguinaldo;
	}

	public void setMov_aguinaldo(String mov_aguinaldo) {
		this.mov_aguinaldo = mov_aguinaldo;
	}

	public String getMov_grati() {
		return mov_grati;
	}

	public void setMov_grati(String mov_grati) {
		this.mov_grati = mov_grati;
	}

	public String getMov_observacion() {
		return mov_observacion;
	}

	public void setMov_observacion(String mov_observacion) {
		this.mov_observacion = mov_observacion;
	}

	public String getMov_personal() {
		return mov_personal;
	}

	public void setMov_personal(String mov_personal) {
		this.mov_personal = mov_personal;
	}

	public String getCod_sede() {
		return cod_sede;
	}

	public void setCod_sede(String cod_sede) {
		this.cod_sede = cod_sede;
	}

	private DirectorioBean directorioBean;

	public DirectorioBean getDirectorioBean() {
		if (directorioBean == null) {
			directorioBean = new DirectorioBean();
			setDirectorioBean(directorioBean);
		}

		return directorioBean;
	}

	public void setDirectorioBean(DirectorioBean directorioBean) {
		this.directorioBean = directorioBean;
	}

	public MpuestoBean getMpuestoBean() {
		if (mpuestoBean == null) {
			mpuestoBean = new MpuestoBean();
			setMpuestoBean(mpuestoBean);
		}
		return mpuestoBean;
	}

	public void setMpuestoBean(MpuestoBean mpuestoBean) {
		this.mpuestoBean = mpuestoBean;
	}

	public String getMov_anio() {
		return mov_anio;
	}

	public void setMov_anio(String mov_anio) {
		this.mov_anio = mov_anio;
	}

	public String getMov_mes() {
		return mov_mes;
	}

	public void setMov_mes(String mov_mes) {
		this.mov_mes = mov_mes;
	}

	public String getMov_nombrado() {
		return mov_nombrado;
	}

	public void setMov_nombrado(String mov_nombrado) {
		this.mov_nombrado = mov_nombrado;
	}

	public String getMov_contratado() {
		return mov_contratado;
	}

	public void setMov_contratado(String mov_contratado) {
		this.mov_contratado = mov_contratado;
	}

	public String getMov_otr_pob() {
		return mov_otr_pob;
	}

	public void setMov_otr_pob(String mov_otr_pob) {
		this.mov_otr_pob = mov_otr_pob;
	}

	public String getMov_remu_imp() {
		return mov_remu_imp;
	}

	public void setMov_remu_imp(String mov_remu_imp) {
		this.mov_remu_imp = mov_remu_imp;
	}

	public String getMov_car_soc() {
		return mov_car_soc;
	}

	public void setMov_car_soc(String mov_car_soc) {
		this.mov_car_soc = mov_car_soc;
	}

	public String getMov_ing_no_di() {
		return mov_ing_no_di;
	}

	public void setMov_ing_no_di(String mov_ing_no_di) {
		this.mov_ing_no_di = mov_ing_no_di;
	}

	public String getMov_aeta() {
		return mov_aeta;
	}

	public void setMov_aeta(String mov_aeta) {
		this.mov_aeta = mov_aeta;
	}

	public String getMov_cafae() {
		return mov_cafae;
	}

	public void setMov_cafae(String mov_cafae) {
		this.mov_cafae = mov_cafae;
	}

	public String getMov_otr_inc() {
		return mov_otr_inc;
	}

	public void setMov_otr_inc(String mov_otr_inc) {
		this.mov_otr_inc = mov_otr_inc;
	}

}
