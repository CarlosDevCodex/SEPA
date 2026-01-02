package com.inei.gob.defense.controller;

import java.util.HashMap;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Path;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.sys.ComponentsCtrl;
import org.zkoss.zul.Button;
import org.zkoss.zul.Cell;
import org.zkoss.zul.Hbox;
import org.zkoss.zul.Image;
import org.zkoss.zul.Intbox;
import org.zkoss.zul.Label;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Row;
import org.zkoss.zul.RowRenderer;
import org.zkoss.zul.Textbox;

import com.inei.gob.model.MovimientoBean;
import com.inei.gob.model.Parametros;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.dao.MovimientoDao;

public class MovimientoModeloItemRendererLocal implements RowRenderer {

	int valor = 0;

	private MovimientoDao movimientoDao;

	private FormDefenseController infoCtrl;

	private Parametros parametros;
	private UserBean userBean;
	private String for_codigo;
	private String reg_codigo;
	private String gra_codigo;
	private String cod_sede;

	private int a = 0;
	private int b = 0;
	private int c = 0;
	private int d = 0;
	private int e = 0;
	private int f = 0;
	private int g = 0;
	private int h = 0;
	private int i = 0;
	private int j = 0;

	private String partNameA;
	private String partNameB;
	private String partNameC;
	private String partNameD;
	private String partNameE;
	private String partNameF;
	private String partNameG;
	private String partNameH;
	private String partNameI;

	public MovimientoModeloItemRendererLocal(FormDefenseController formDefenseController, Parametros parametros,
			UserBean userBean, String for_codigo, String reg_codigo, String gra_codigo, String cod_sede) {

		setParametros((Parametros) parametros);
		infoCtrl = (FormDefenseController) formDefenseController;
		setUserBean(userBean);
		setFor_codigo((String) for_codigo);
		setReg_codigo((String) reg_codigo);
		setGra_codigo((String) gra_codigo);
		setCod_sede((String) cod_sede);

	}

	@Override
	public void render(final Row row, Object data, int index) throws Exception {
		// TODO Auto-generated method stub

		a++;
		b++;
		c++;
		d++;
		e++;
		f++;
		g++;
		h++;
		i++;
		j++;

		partNameA = String.valueOf(a);
		partNameB = String.valueOf(b);
		partNameC = String.valueOf(c);
		partNameD = String.valueOf(d);
		partNameE = String.valueOf(e);
		partNameF = String.valueOf(f);
		partNameG = String.valueOf(g);
		partNameH = String.valueOf(h);
		partNameI = String.valueOf(i);

		MovimientoBean movimientoBean = (MovimientoBean) data;

		final Textbox tb_personal;

		final Textbox tb_remuneracion;

		final Textbox tb_aeta;
		final Textbox tb_cafae;
		final Textbox tb_otros;

		final Textbox tb_observacion;
		final Image img_mesaje;

		final Cell c1 = new Cell();
		final Cell c2 = new Cell();
		final Label l1 = new Label();

		final Label lbl_gra_codigo = new Label();
		lbl_gra_codigo.setValue(getGra_codigo());

		final Label lbl_pue_codigo = new Label();
		lbl_pue_codigo.setValue(movimientoBean.getMpuestoBean().getPue_codigo());
		lbl_pue_codigo.setParent(row);

		final Label lbl_pue_nombre = new Label();

		lbl_pue_nombre.setTooltiptext("Debe hacer  click en agregar cargo.");
		lbl_pue_nombre.setStyle(movimientoBean.getMpuestoBean().getPue_codigo().trim().equals("999")
				? "text-decoration: underline;cursor:pointer;color: blue;" : "");
		lbl_pue_nombre.setValue(movimientoBean.getMpuestoBean().getPue_codigo().trim().equals("999") ? "Agregar Cargo"
				: movimientoBean.getMpuestoBean().getPue_nombre());
		lbl_pue_nombre.setParent(row);

		/**
		 * personal
		 */
		tb_personal = new Textbox();
		tb_personal.setId("AAAAAA" + partNameA);
		tb_personal.setConstraint("no negative");
		tb_personal.setWidth("55px");

		if (movimientoBean.getMov_personal() != null) {
			tb_personal.setValue(movimientoBean.getMov_personal());
		}

		/// ocultar

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_personal.setVisible(false);

		tb_personal.setParent(row);

		/**
		 * remuneración importación
		 */
		tb_remuneracion = new Textbox();
		tb_remuneracion.setId("CCCCCC" + partNameC);
		tb_remuneracion.setWidth("70px");

		if (movimientoBean.getMov_remu_imp() != null) {
			tb_remuneracion.setValue(movimientoBean.getMov_remu_imp());
		}

		/// ocultar

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_remuneracion.setVisible(false);

		tb_remuneracion.setParent(row);

		// tb_aeta;

		tb_aeta = new Textbox();
		tb_aeta.setId("DDDDDD" + partNameD);
		tb_aeta.setWidth("62px");

		if (movimientoBean.getMov_aeta() != null) {
			tb_aeta.setValue(movimientoBean.getMov_aeta());
		}

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_aeta.setVisible(false);

		tb_aeta.setParent(row);

		// tb_cafae;

		tb_cafae = new Textbox();
		tb_cafae.setId("EEEEEE" + partNameE);
		tb_cafae.setWidth("62px");

		if (movimientoBean.getMov_cafae() != null) {
			tb_cafae.setValue(movimientoBean.getMov_cafae());
		}

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_cafae.setVisible(false);

		tb_cafae.setParent(row);

		// tb_otros;

		tb_otros = new Textbox();
		tb_otros.setId("FFFFFF" + partNameF);
		tb_otros.setWidth("62px");

		if (movimientoBean.getMov_otr_inc() != null) {
			tb_otros.setValue(movimientoBean.getMov_otr_inc());
		}

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_otros.setVisible(false);

		tb_otros.setParent(row);

		/*****
		 **** observación
		 ***/

		tb_observacion = new Textbox();
		tb_observacion.setId("GGGGGG" + partNameG);
		tb_observacion.setWidth("240px");
		tb_observacion.setPlaceholder("Especifíque al régimen laboral que pertecene.");

		if (movimientoBean.getMov_observacion() != null) {
			tb_observacion.setValue(movimientoBean.getMov_observacion());
		}

		/// ocultar

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_observacion.setVisible(false);

		tb_observacion.setParent(row);

		/**
		 * Grabar
		 */
		Hbox hbox = new Hbox();

		/**
		 * ocultar
		 */

		final Button bt_grabar = new Button();
		bt_grabar.setImage("/images/btn_delete_16x16.gif");

		// ocultar

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			bt_grabar.setVisible(false);

		bt_grabar.setParent(hbox);
		hbox.setParent(row);

		/**
		 * mensaje
		 * 
		 */
		img_mesaje = new Image();
		img_mesaje.setParent(row);

		/*
		 * 
		 * CONTRATADOS
		 */

		tb_personal.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_personal.getValue().trim().length() > 0) {

					if (esNumero(tb_personal.getValue().trim())) {

						if (tb_personal.getValue().trim().indexOf(".") != -1
								|| tb_personal.getValue().trim().indexOf(",") != -1) {

							Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
									Messagebox.ERROR);

						} else {

							tb_remuneracion.setFocus(true);

						}

					} else {

						Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					}

				} else {

					tb_remuneracion.setFocus(true);
				}

			}
		});

		/*
		 * Remuneración imponible
		 * 
		 */

		tb_remuneracion.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_personal.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo  " + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_personal.getValue().trim().length() > 0 && !esNumero(tb_personal.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						if (Integer.valueOf(tb_personal.getValue().trim().length() == 0 ? "0"
								: !esNumero(tb_personal.getValue().trim()) ? "0"
										: tb_personal.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
											+ ".Por favor, elimine el cargo.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_remuneracion.getValue().trim().length() > 0) {

								if (esNumero(tb_remuneracion.getValue().trim())) {

									tb_aeta.focus();

								} else {

									Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);

								}

							} else {
								
								Messagebox.show("Ingrese la remuneración", "Aviso", Messagebox.OK,
										Messagebox.EXCLAMATION);

							}
						}
					}
				}

			}
		});

		/****** AETA ****/

		tb_aeta.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_personal.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo  " + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_personal.getValue().trim().length() > 0 && !esNumero(tb_personal.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						if (Integer.valueOf(tb_personal.getValue().trim().length() == 0 ? "0"
								: !esNumero(tb_personal.getValue().trim()) ? "0"
										: tb_personal.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
											+ ".Por favor, elimine el cargo.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_aeta.getValue().trim().length() > 0) {

								if (esNumero(tb_aeta.getValue().trim())) {
									tb_cafae.focus();
								} else {
									Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);
								}
							} else {
								tb_cafae.focus();
							}
						}
					}
				}

			}
		});

		/******* CAFAE *******/
		tb_cafae.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_personal.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo  " + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_personal.getValue().trim().length() > 0 && !esNumero(tb_personal.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						if (Integer.valueOf(tb_personal.getValue().trim().length() == 0 ? "0"
								: !esNumero(tb_personal.getValue().trim()) ? "0"
										: tb_personal.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
											+ ".Por favor, elimine el cargo.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_cafae.getValue().trim().length() > 0) {
								if (esNumero(tb_cafae.getValue().trim())) {
									tb_otros.focus();
								} else {
									Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);
								}
							} else {

								tb_otros.focus();
							}

						}
					}
				}

			}
		});

		/******* CAFAE *******/
		tb_otros.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_personal.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo  " + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_personal.getValue().trim().length() > 0 && !esNumero(tb_personal.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						if (Integer.valueOf(tb_personal.getValue().trim().length() == 0 ? "0"
								: !esNumero(tb_personal.getValue().trim()) ? "0"
										: tb_personal.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
											+ ".Por favor, elimine el cargo.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_otros.getValue().trim().length() > 0) {

								if (esNumero(tb_otros.getValue().trim())) {

									tb_observacion.focus();

								} else {

									Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);

								}

							} else {

								tb_observacion.focus();
							}
						}
					}
				}

			}
		});

		tb_observacion.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (Integer
						.parseInt(tb_observacion.getId().toString().substring(6, tb_observacion.getId().length())) == j)
					return;

				Textbox tb_personal_v = ((Textbox) Path.getComponent("/wn_form_defense/AAAAAA" + (Integer.parseInt(
						tb_observacion.getId().toString().substring(6, tb_observacion.getId().length())) + 1)));
				tb_personal_v.focus();
			}
		});

		/***************/
		bt_grabar.addEventListener("onClick", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				Messagebox.show("¿Seguro de elimiar?", "Aviso", Messagebox.OK | Messagebox.CANCEL, Messagebox.QUESTION,
						new org.zkoss.zk.ui.event.EventListener() {
					public void onEvent(Event evt) throws InterruptedException {
						if (evt.getName().equals("onOK")) {

							int state = getMovimientoDao().doMovimientoDelete(getParametros().getAnio(),
									getParametros().getMes(), getUserBean().getDirectorioBean().getDir_pliego(),
									getFor_codigo(), getReg_codigo(), getGra_codigo(), lbl_pue_codigo.getValue().trim(),
									getCod_sede().trim());

							row.detach();

							if (state > 0) {

								Messagebox.show("Se eliminó", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
								infoCtrl.doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
										getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(),
										getReg_codigo(), getGra_codigo(), getCod_sede().trim());

							}
						} else {

						}
					}
				});

				// doMovimientoList
			}
		});

		if ((getReg_codigo().trim().equals("06") || getReg_codigo().trim().equals("05"))
				&& movimientoBean.getMpuestoBean().getPue_codigo().trim().equals("999")) {

			HashMap map = new HashMap();
			map.put("data", data);

			Executions.getCurrent().setAttribute("data", map);
			ComponentsCtrl.applyForward(lbl_pue_nombre, "onClick=onDoubleClicked");

		}

	}

	private boolean hide(String valor) {
		if (valor.trim().equals("0501999") || valor.trim().equals("0601999") || valor.trim().equals("0701999")) {
			return true;
		} else {
			return false;
		}

	}

	private boolean esNumero(String valor) {

		try {

			Double.parseDouble(valor.trim());
			return true;
		} catch (NumberFormatException nfe) {
			return false;
		}

	}

	public MovimientoDao getMovimientoDao() {
		if (movimientoDao == null) {
			movimientoDao = new MovimientoDao();
			setMovimientoDao(movimientoDao);
		}

		return movimientoDao;
	}

	public void setMovimientoDao(MovimientoDao movimientoDao) {
		this.movimientoDao = movimientoDao;
	}

	private void doLimpiar(Intbox intbox) {

		intbox.setValue(null);

	}

	public Parametros getParametros() {
		if (parametros == null)
			parametros = new Parametros();
		setParametros(parametros);
		return parametros;
	}

	public void setParametros(Parametros parametros) {
		this.parametros = parametros;
	}

	public UserBean getUserBean() {
		if (userBean == null) {
			userBean = new UserBean();
			setUserBean(userBean);
		}
		return userBean;
	}

	public void setUserBean(UserBean userBean) {
		this.userBean = userBean;
	}

	public String getFor_codigo() {
		return for_codigo;
	}

	public void setFor_codigo(String for_codigo) {
		this.for_codigo = for_codigo;
	}

	public String getReg_codigo() {
		return reg_codigo;
	}

	public void setReg_codigo(String reg_codigo) {
		this.reg_codigo = reg_codigo;
	}

	public String getGra_codigo() {
		return gra_codigo;
	}

	public void setGra_codigo(String gra_codigo) {
		this.gra_codigo = gra_codigo;
	}

	public String getCod_sede() {
		return cod_sede;
	}

	public void setCod_sede(String cod_sede) {
		this.cod_sede = cod_sede;
	}

}
