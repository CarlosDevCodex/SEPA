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

public class MovimientoModeloItemRenderer_private implements RowRenderer {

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

	public MovimientoModeloItemRenderer_private(FormDefenseController formDefenseController, Parametros parametros,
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

		final Textbox tb_contratado;
		final Textbox tb_otros;
		final Textbox tb_remuneracion;
		final Textbox tb_otro_inc;
		final Textbox tb_gratificacion;
		final Textbox tb_observacion;
		final Image img_mensaje;
		final Cell c1 = new Cell();
		final Cell c2 = new Cell();

		final Label lbl_grado_codigo = new Label();
		lbl_grado_codigo.setValue(getGra_codigo());

		final Label lbl_puesto_codigo = new Label();
		lbl_puesto_codigo.setValue(movimientoBean.getMpuestoBean().getPue_codigo());
		lbl_puesto_codigo.setParent(row);

		final Label lbl_pue_nombre = new Label();

		lbl_pue_nombre.setTooltiptext("Debe hacer  click en agregar cargo.");
		lbl_pue_nombre.setStyle(movimientoBean.getMpuestoBean().getPue_codigo().trim().equals("999")
				? "text-decoration: underline;cursor:pointer;color: blue;" : "");
		lbl_pue_nombre.setValue(movimientoBean.getMpuestoBean().getPue_codigo().trim().equals("999") ? "Agregar Cargo"
				: movimientoBean.getMpuestoBean().getPue_nombre());
		lbl_pue_nombre.setParent(row);

		/**
		 * contratados
		 */
		tb_contratado = new Textbox();
		tb_contratado.setId("AA"+partNameA);
		tb_contratado.setConstraint("no negative");
		tb_contratado.setWidth("55px");

		if (movimientoBean.getMov_contratado() != null) {
			tb_contratado.setValue(movimientoBean.getMov_contratado());
		}

		/// ocultar

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_contratado.setVisible(false);
		tb_contratado.setParent(row);

		/**
		 * otros
		 */
		tb_otros = new Textbox();
		tb_otros .setId("BB"+partNameB);
		tb_otros.setConstraint("no negative");
		tb_otros.setWidth("55px");

		if (movimientoBean.getMov_otr_pob() != null) {
			tb_otros.setValue(movimientoBean.getMov_otr_pob());
		}

		/// ocultar

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_otros.setVisible(false);

		tb_otros.setParent(row);

		/**
		 * Remunearción
		 */

		tb_remuneracion = new Textbox();
		tb_remuneracion.setId("CC"+partNameC);
		tb_remuneracion.setWidth("70px");

		if (movimientoBean.getMov_remu_imp() != null) {
			tb_remuneracion.setValue(movimientoBean.getMov_remu_imp());
		}

		/// ocultar
		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_remuneracion.setVisible(false);

		tb_remuneracion.setParent(row);

		/**
		 * otros incentivos
		 * 
		 */

		tb_otro_inc = new Textbox();
		tb_otro_inc .setId("DD"+partNameD);
		tb_otro_inc.setWidth("60px");
		if (movimientoBean.getMov_otr_inc() != null) {
			tb_otro_inc.setValue(movimientoBean.getMov_otr_inc());
		}

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_otro_inc.setVisible(false);
		tb_otro_inc.setParent(row);

		/**
		 * Gratificaición
		 * 
		 */

		tb_gratificacion = new Textbox();
		tb_gratificacion .setId("EE"+partNameE);
		tb_gratificacion.setWidth("60px");

		if (movimientoBean.getMov_grati() != null) {
			tb_gratificacion.setValue(movimientoBean.getMov_grati());
		}

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_gratificacion.setVisible(false);
		tb_gratificacion.setParent(row);

		/**
		 * Observación
		 */

		tb_observacion = new Textbox();
		tb_observacion .setId("FF"+partNameF);
		tb_observacion.setWidth("200px");

		if (movimientoBean.getMov_observacion() != null) {
			tb_observacion.setValue(movimientoBean.getMov_observacion());
		}

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			tb_observacion.setVisible(false);

		tb_observacion.setParent(row);

		/**
		 * Grabar
		 */
		Hbox hbox = new Hbox();
		final Button b_g_1 = new Button();
		b_g_1.setVisible(false);
		b_g_1.setImage("/images/btn_save2_16x16.gif");
		b_g_1.setParent(hbox);
		/**
		 * ocultar
		 */

		final Button b_o_1 = new Button();
		b_o_1.setImage("/images/btn_delete_16x16.gif");

		// ocultar

		if (hide(getReg_codigo().trim() + "" + getGra_codigo().trim() + ""
				+ movimientoBean.getMpuestoBean().getPue_codigo().trim()))
			b_o_1.setVisible(false);

		b_o_1.setParent(hbox);
		hbox.setParent(row);

		// mensaje
		img_mensaje = new Image();
		img_mensaje.setParent(row);

		/*
		 * 
		 * CONTRATADOS
		 */

		tb_contratado.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_contratado.getValue().trim().equals("")) {

					Messagebox.show("Ingrese el total del personas que ocupan el mismo cargo.", "Aviso", Messagebox.OK,
							Messagebox.ERROR);

				} else {

					if (tb_contratado.getValue().trim().length() > 0) {
						if (esNumero(tb_contratado.getValue().trim())) {

							if (tb_contratado.getValue().trim().indexOf(".") != -1
									|| tb_contratado.getValue().trim().indexOf(",") != -1) {

								Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,
										Messagebox.ERROR);

							} else {
								tb_otros.setFocus(true);
							}
						} else {

							Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,
									Messagebox.ERROR);
						}

					} else {

						tb_otros.setFocus(true);
					}

				}
			}
		});

		/**
		 * OTROS
		 * 
		 */

		tb_otros.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_contratado.getValue().trim().length() == 0 && tb_otros.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otros.getValue().trim().length() > 0 && !esNumero(tb_otros.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						try {

							if (Integer
									.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0"
											: tb_contratado.getValue().trim()) == 0
									&& Integer.valueOf(tb_otros.getValue()) == 0) {

								Messagebox.show(
										"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
												+ ".Por favor, elimine el cargo.",
										"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

							} else {

								if (tb_otros.getValue().trim().indexOf(".") != -1
										|| tb_otros.getValue().trim().indexOf(",") != -1) {
									Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,
											Messagebox.ERROR);
								} else {
									tb_remuneracion.setFocus(true);
								}

							}

						} catch (Exception e2) {
							Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
									Messagebox.EXCLAMATION);

						}
					}
				}

			}
		});

		/*
		 * Remuneración imponible
		 * 
		 */

		tb_remuneracion.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_contratado.getValue().trim().length() == 0 && tb_otros.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otros.getValue().trim().length() > 0 && !esNumero(tb_otros.getValue().trim()))) {

						Messagebox.show("El valor ingresaod no está permitido", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						if (Integer
								.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0"
										: !esNumero(tb_contratado.getValue().trim()) ? "0"
												: tb_contratado.getValue().trim()) == 0
								&& Integer.valueOf(tb_otros.getValue().trim().length() == 0 ? "0"
										: tb_otros.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona con el cargo" + lbl_pue_nombre.getValue().trim()
											+ ".Por favor, elimine el cargo.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_remuneracion.getValue().trim().length() > 0) {

								if (esNumero(tb_remuneracion.getValue().trim())) {

									tb_otro_inc.focus(); // ENTRAR

								} else {

									Messagebox.show("El valor ingresado no está pemitido", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);

								}

							} else {

								tb_otro_inc.focus(); // ENTRAR

							}
						}
					}
				}

			}
		});

		/**
		 * 
		 * otro tipo de incentivo
		 */

		tb_otro_inc.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_contratado.getValue().trim().length() == 0 && tb_otros.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otros.getValue().trim().length() > 0 && !esNumero(tb_otros.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitdo.", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						if (Integer
								.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0"
										: !esNumero(tb_contratado.getValue().trim()) ? "0"
												: tb_contratado.getValue().trim()) == 0
								&& Integer.valueOf(tb_otros.getValue().trim().length() == 0 ? "0"
										: tb_otros.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona con el cargo " + lbl_pue_nombre.getValue().trim()
											+ ".Por favor, elimine el cargo.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_otro_inc.getValue().trim().length() > 0) {

								if (esNumero(tb_otro_inc.getValue().trim())) {
									tb_gratificacion.focus(); // ENTRAR
								} else {
									Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);
								}
							} else {
								tb_gratificacion.focus(); // ENTRAR
							}
						}
					}
				}

			}
		});

		tb_gratificacion.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_contratado.getValue().trim().length() == 0 && tb_otros.getValue().trim().length() == 0) {

					Messagebox.show(
							"Si no existe ninguna persona con el cargo" + lbl_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				} else {

					if ((tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otros.getValue().trim().length() > 0 && !esNumero(tb_otros.getValue().trim()))) {

						Messagebox.show("El valor ingresado no  está permitido", "Aviso", Messagebox.OK,
								Messagebox.ERROR);

					} else {

						if (Integer
								.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0"
										: !esNumero(tb_contratado.getValue().trim()) ? "0"
												: tb_contratado.getValue().trim()) == 0
								&& Integer.valueOf(tb_otros.getValue().trim().length() == 0 ? "0"
										: tb_otros.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona con el cargo" + lbl_pue_nombre.getValue().trim()
											+ ".Por favor, elimine el cargo.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_gratificacion.getValue().trim().length() > 0) {
								if (esNumero(tb_gratificacion.getValue().trim())) {
									tb_observacion.focus(); // ENTRAR
								} else {
									Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);
								}
							} else {
								tb_observacion.focus(); // ENTRAR
							}
						}
					}
				}

			}
		});
		
		
		
		
		tb_observacion.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				
				 if (Integer.parseInt(tb_observacion.getId().toString().substring(2, tb_observacion.getId().length())) == j)
						return;

					Textbox tb_nombrado_v = ((Textbox) Path.getComponent("/wn_form_defense/AA"
							+ (Integer.parseInt(tb_observacion.getId().toString().substring(2, tb_observacion.getId().length()))
									+ 1)));
					
					tb_nombrado_v.focus();
				
				
			}
		});
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

		b_o_1.addEventListener("onClick", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				Messagebox.show("¿Seguro de elimiar?", "Aviso", Messagebox.OK | Messagebox.CANCEL, Messagebox.QUESTION,
						new org.zkoss.zk.ui.event.EventListener() {
					public void onEvent(Event evt) throws InterruptedException {
						if (evt.getName().equals("onOK")) {

							int state = getMovimientoDao().doMovimientoDelete(getParametros().getAnio(),
									getParametros().getMes(), getUserBean().getDirectorioBean().getDir_pliego(),
									getFor_codigo(), getReg_codigo(), getGra_codigo(), lbl_puesto_codigo.getValue(),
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

		b_g_1.addEventListener("onClick", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				// reg_codigo, gra_codigo, pue_codigo, mov_nombrado,
				// mov_contratado, mov_otr_pob, mov_remu_imp, mov_car_soc,
				// mov_ing_no_di, mov_aeta, mov_cafae, mov_otr_inc)

				if (

				(tb_contratado.getValue() == null || tb_contratado.getValue().equals(null))
						|| (tb_otros.getValue() == null || tb_otros.getValue().equals(null))
						|| (tb_remuneracion.getValue() == "" || tb_remuneracion.getValue().trim().equals(""))

				) {

					Messagebox.show("No se permite valores en blanco en el cargo." + lbl_pue_nombre.getValue().trim()
							+ ", elimine la fila.", "Aviso", Messagebox.OK, Messagebox.ERROR);
					return;
				} else if (true
				/*
				 * i3.getValue() == 0 && tb_contratado.getValue() == 0 &&
				 * tb_otros.getValue() == 0 &&
				 * Float.valueOf(tb_remuneracion.getValue()) ==0
				 */
				) {

					Messagebox.show(
							"No exite personal así como la remuneración, con el cargo "
									+ lbl_pue_nombre.getValue().trim() + ", elimine la fila.",
							"Aviso", Messagebox.OK, Messagebox.ERROR);
					return;
				}

				if (tb_contratado.getValue() == null || tb_contratado.getValue().equals(null)) {

					Messagebox.show("No se permite valores en blanco en personal contratado con el cargo"
							+ lbl_pue_nombre.getValue().trim(), "Aviso", Messagebox.OK, Messagebox.ERROR);
					tb_contratado.setStyle("border:1px red solid;");

					return;
				}

				tb_contratado.setStyle("");

				if (tb_otros.getValue() == null || tb_otros.getValue().equals(null)) {

					Messagebox.show(
							"No se permite valores en blanco en otros con el cargo" + lbl_pue_nombre.getValue().trim(),
							"Aviso", Messagebox.OK, Messagebox.ERROR);
					tb_otros.setStyle("border:1px red solid;");
					return;
				}

				tb_otros.setStyle("");

				/// Remuneración imponible

				if (tb_remuneracion.getValue().trim() == "" || tb_remuneracion.getValue().trim().equals("")) {

					Messagebox.show(
							"No se permite valores en blanco en remuneración imponible, con el cargo "
									+ lbl_pue_nombre.getValue().trim() + ", elimine la fila.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
					tb_remuneracion.setStyle("border:1px red solid;");
					return;

				}
				tb_remuneracion.setStyle("");

				if (tb_otro_inc.getValue() != "" || tb_otro_inc.getValue().trim().length() != 0) {
					if (!esNumero(tb_otro_inc.getValue().trim())) {
						Messagebox.show("El dato ingresado debe ser un numérico.", "Aviso", Messagebox.OK,
								Messagebox.ERROR);
						return;
					}

				}

				int state = 0;

				state = 0;

				if (state > 0) {
					Messagebox.show("Se ha grabado", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
				}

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

		if (valor.trim().equals("0501999") || valor.trim().equals("0601999")) {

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
