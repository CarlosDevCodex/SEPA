package com.inei.gob.defense.controller;

import javax.swing.JOptionPane;

import org.zkoss.zk.ui.Path;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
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


public class MovimientoModeloItemRendererDefensa implements RowRenderer {

	
	int valor = 0;
	
	
	int a = 0;
	int b = 0;
	int c = 0;
	int d = 0;
	int e = 0;
	int f = 0;
	int g = 0;
	int h = 0;
	int i = 0;
	int  j = 0; 
	
	private MovimientoDao movimientoDao;
    private FormDefenseController infoCtrl;
	private Parametros parametros;
	private UserBean userBean;
	private String for_codigo;
	private String reg_codigo;
	private String gra_codigo;
	private String cod_sede;
	
	private  String  partNameA =null;
	private  String  partNameB =null;
	private  String  partNameC =null;
	private  String  partNameD =null;
	private  String  partNameE =null;
	private  String  partNameF =null;
	private  String  partNameG =null;
	private  String  partNameH =null;
	private  String  partNameI =null;
	

	public MovimientoModeloItemRendererDefensa(FormDefenseController formDefenseController, Parametros parametros,
			UserBean userBean, String for_codigo, String reg_codigo, String gra_codigo, String cod_sede) {
		// TODO Auto-generated constructor stub

		setParametros((Parametros) parametros);
		infoCtrl = (FormDefenseController) formDefenseController;
		setUserBean(userBean);
		setFor_codigo((String) for_codigo);
		setReg_codigo((String) reg_codigo);
		setGra_codigo((String) gra_codigo);
		setCod_sede((String) cod_sede);

	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public void render(final Row row, Object data, int arg2) throws Exception {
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

		final Textbox tb_nombrado;
		final Textbox tb_contratado;
		final Textbox tb_otr_pob;
		final Textbox tb_remu_imp;
		final Textbox tb_aeta;
		final Textbox tb_cafae;
		final Textbox tb_otr_inc;
		final Textbox tb_aguinaldo;
		final Textbox tb_observacion;
		final Image   Img_mensaje;

		final Cell c1 = new Cell();
		final Cell c2 = new Cell();

		final Label lb_grado = new Label();
		lb_grado.setValue(getGra_codigo());
		
		
		final Label lb_pue_codigo = new Label();
		lb_pue_codigo.setValue(movimientoBean.getMpuestoBean().getPue_codigo());
		lb_pue_codigo.setParent(row);
		
		
		
		

		final Label lb_pue_nombre = new Label();
		lb_pue_nombre.setValue(movimientoBean.getMpuestoBean().getPue_nombre());
		lb_pue_nombre.setParent(row);

		
		
		/*****
		 * nombrado
		 */
		
		tb_nombrado = new Textbox();
		tb_nombrado.setId("A"+partNameA);
		tb_nombrado.setConstraint("no negative");
        tb_nombrado.setWidth("55px");

		if (movimientoBean.getMov_nombrado() != null) {
			tb_nombrado.setValue(movimientoBean.getMov_nombrado());
		}

		tb_nombrado.setParent(row);
		
		
		
		/**
		 * contratados
		 */
		tb_contratado = new Textbox();
		tb_contratado.setId("B"+partNameB);
		tb_contratado.setConstraint("no negative");
		tb_contratado.setWidth("55px");
		
		if (movimientoBean.getMov_contratado() != null) {
			tb_contratado.setValue(movimientoBean.getMov_contratado());
		}
		tb_contratado.setParent(row);

		
		
		/**
		 * otros
		 */
		tb_otr_pob = new Textbox();
		tb_otr_pob.setId("C"+partNameC);
		tb_otr_pob.setConstraint("no negative");
		tb_otr_pob.setWidth("55px");

		if (movimientoBean.getMov_otr_pob() != null) {
			tb_otr_pob.setValue(movimientoBean.getMov_otr_pob());
		}
		tb_otr_pob.setParent(row);
		

		/**
		 * Remuneración 
		 */
		tb_remu_imp = new Textbox();
		tb_remu_imp.setId("D"+partNameD);
		tb_remu_imp.setWidth("70px");
		if (movimientoBean.getMov_remu_imp() != null) {
			tb_remu_imp.setValue(movimientoBean.getMov_remu_imp());
		}	
		tb_remu_imp.setParent(row);
		
		
		/**
		 * aeta
		 */
        tb_aeta = new Textbox();
        tb_aeta .setId("E"+partNameE);
        tb_aeta.setWidth("60px");
		if (movimientoBean.getMov_aeta() != null) {
			tb_aeta.setValue(movimientoBean.getMov_aeta());
		}
		tb_aeta.setParent(row);
		
		

		/**
		 * cafae
		 */

		tb_cafae = new Textbox();
		tb_cafae.setId("F"+partNameF);
		tb_cafae.setWidth("60px");
		if (movimientoBean.getMov_cafae() != null) {
			tb_cafae.setValue(movimientoBean.getMov_cafae());
		}
		tb_cafae.setParent(row);
		
		/*****************/
	
		/**
		 *   otros
		 */
		
		tb_otr_inc = new Textbox();
		tb_otr_inc.setId("G"+partNameG);
		tb_otr_inc.setWidth("60px");
		if (movimientoBean.getMov_otr_inc() != null) {
			tb_otr_inc.setValue(movimientoBean.getMov_otr_inc());
		}
		tb_otr_inc.setParent(row);

		/************/
		
		
		/**
		 *   Aguinaldo
		 */
		
		tb_aguinaldo  =  new Textbox();
		tb_aguinaldo.setId("H"+partNameH);
		tb_aguinaldo.setWidth("60px");
		if (movimientoBean.getMov_aguinaldo() != null) {
			tb_aguinaldo.setValue(movimientoBean.getMov_aguinaldo());
		}
    	tb_aguinaldo.setParent(row);
		
		
		/**
		 *  Observación
		 * 
		 **/
    	
    	
		tb_observacion  =  new Textbox();
		tb_observacion.setId("I"+partNameI);
		tb_observacion.setWidth("150px");
		if (movimientoBean.getMov_observacion() != null) {
			tb_observacion.setValue(movimientoBean.getMov_observacion());
		}
		tb_observacion.setParent(row);
		

		/**
		 * ocultar
		 */

		Hbox hbox = new Hbox();
		final Button bn_eliminar = new Button();
		bn_eliminar.setImage("/images/btn_delete_16x16.gif");
		bn_eliminar.setParent(hbox);
        hbox.setParent(row);

		Img_mensaje  = new Image();
		Img_mensaje.setParent(row);

		/*
		 * NOMBRADO
		 */
		tb_nombrado.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				if (tb_nombrado.getValue().trim().length() > 0) {
					if (esNumero(tb_nombrado.getValue().trim())) {
						if (tb_nombrado.getValue().trim().indexOf(".") != -1 || tb_nombrado.getValue().trim().indexOf(",") != -1) {
							Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,Messagebox.ERROR);
						} else {
							tb_contratado.setFocus(true);
						}
					} else {
     					Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK, Messagebox.ERROR);
					}
				} else {
					tb_contratado.setFocus(true);
				}
			}
		});

		/*
		 * 
		 * CONTRATADOS
		 */
		tb_contratado.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				if (tb_contratado.getValue().trim().length() > 0) {
					if (esNumero(tb_contratado.getValue().trim())) {
						if (tb_contratado.getValue().trim().indexOf(".") != -1 || tb_contratado.getValue().trim().indexOf(",") != -1) {
							Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK,
									Messagebox.ERROR);
						} else {
							tb_otr_pob.setFocus(true);
						}
					} else {
						Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK, Messagebox.ERROR);
					}
				} else {
					tb_otr_pob.setFocus(true);
				}

			}
		});

		/**
		 * OTROS
		 * 
		 */

		tb_otr_pob.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				if (       tb_nombrado.getValue().trim().length() == 0 
						&& tb_contratado.getValue().trim().length() == 0
						&& tb_otr_pob.getValue().trim().length() == 0){
					
					Messagebox.show(
							"Si no existe ninguna persona con el cargo " + lb_pue_nombre.getValue().trim() 
							+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
					
				} else {
					
					if ((tb_nombrado.getValue().trim().length() > 0 && !esNumero(tb_nombrado.getValue().trim()))
							|| (tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otr_pob.getValue().trim().length() > 0 && !esNumero(tb_otr_pob.getValue().trim()))) {
						
						Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK, Messagebox.ERROR);
						
					} else {
						if (
								Integer.valueOf(tb_nombrado.getValue().trim().length() == 0 ? "0" : tb_nombrado.getValue().trim()) == 0	&& 
								Integer.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0" : tb_contratado.getValue().trim()) == 0 && 
								Integer.valueOf(tb_otr_pob.getValue()) == 0
								
							) {
								
							Messagebox.show("Si no existe ninguna persona con el cargo " + lb_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
	
						} else {
							
							if (tb_otr_pob.getValue().trim().indexOf(".") != -1 || tb_otr_pob.getValue().trim().indexOf(",") != -1) {
								Messagebox.show("El valor ingresado no es permitido", "Aviso", Messagebox.OK,Messagebox.ERROR);
							} else {
								
								
								 if(tb_otr_pob.getValue().trim().length()>0 && !esNumero(tb_otr_pob.getValue().trim())  ){
								
									 Messagebox.show("El valor ingresado no es permitido", "Aviso", Messagebox.OK,Messagebox.ERROR);
									 
								 }else{
									 
									 tb_remu_imp.setFocus(true);	 
									 
								 }
							}
					
						}
					}
				}

			}
		});

		/*
		 * Remuneración imponible
		 * 
		 */

		tb_remu_imp.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_nombrado.getValue().trim().length() == 0 && tb_contratado.getValue().trim().length() == 0
						&& tb_otr_pob.getValue().trim().length() == 0) {
					
					Messagebox.show(
							"Si no existe ninguna persona con el cargo " + lb_pue_nombre.getValue().trim() + 
							".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
				} else {

					if ((tb_nombrado.getValue().trim().length() > 0 && !esNumero(tb_nombrado.getValue().trim()))
							|| (tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otr_pob.getValue().trim().length() > 0 && !esNumero(tb_otr_pob.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK, Messagebox.ERROR);

					} else {

						if (
								Integer.valueOf(tb_nombrado.getValue().trim().length() == 0 ? "0" : tb_nombrado.getValue().trim()) == 0
								&& Integer.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0" : tb_contratado.getValue().trim()) == 0
								&& Integer.valueOf(tb_otr_pob.getValue().trim().length() == 0 ? "0" : tb_otr_pob.getValue().trim()) == 0) {

							   Messagebox.show("Si no existe ninguna persona con el cargo " + lb_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_remu_imp.getValue().trim().length() > 0) {
								if (esNumero(tb_remu_imp.getValue().trim())) {
									tb_aeta.setFocus(true); // ENTRAR
								} else {
									Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);
								}
							} else {
								tb_aeta.setFocus(true); // ENTRAR
							}
						}
					}
				}

			}
		});

		
		tb_aeta.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_nombrado.getValue().trim().length() == 0 && tb_contratado.getValue().trim().length() == 0
						&& tb_otr_pob.getValue().trim().length() == 0) {
					Messagebox.show(
							"Si no existe ninguna persona con el cargo " + lb_pue_nombre.getValue().trim() + 
							".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
				} else {

					if ((tb_nombrado.getValue().trim().length() > 0 && !esNumero(tb_nombrado.getValue().trim()))
							|| (tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otr_pob.getValue().trim().length() > 0 && !esNumero(tb_otr_pob.getValue().trim()))) {

						Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK, Messagebox.ERROR);

					} else {

						if (Integer.valueOf(tb_nombrado.getValue().trim().length() == 0 ? "0" : tb_nombrado.getValue().trim()) == 0
								&& Integer.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0" : tb_contratado.getValue().trim()) == 0
								&& Integer.valueOf(tb_otr_pob.getValue().trim().length() == 0 ? "0" : tb_otr_pob.getValue().trim()) == 0) {

							Messagebox.show("Si no existe ninguna persona con el cargo " + lb_pue_nombre.getValue().trim()
									+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

						} else {

							if (tb_aeta.getValue().trim().length() > 0) {
								if (esNumero(tb_aeta.getValue().trim())) {
									tb_cafae.setFocus(true); // ENTRAR
								} else {
									Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK, 	Messagebox.EXCLAMATION);
								}

							} else {

								tb_cafae.setFocus(true); // ENTRAR

							}
						}
					}
				}

			}
		});

		tb_cafae.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {

				if (tb_nombrado.getValue().trim().length() == 0 && tb_contratado.getValue().trim().length() == 0
						&& tb_otr_pob.getValue().trim().length() == 0) {
					
					Messagebox.show(
							"Si no existe ninguna persona  con el cargo " + lb_pue_nombre.getValue().trim() + ", "
									+ "por favor, elimine el cargo para que no sea considerado para el próximo mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
					
				} else {

					if ((tb_nombrado.getValue().trim().length() > 0 && !esNumero(tb_nombrado.getValue().trim()))
							|| (tb_contratado.getValue().trim().length() > 0 && !esNumero(tb_contratado.getValue().trim()))
							|| (tb_otr_pob.getValue().trim().length() > 0 && !esNumero(tb_otr_pob.getValue().trim()))) {

						Messagebox.show("el valor ingresado no está permitido", "Aviso", Messagebox.OK, Messagebox.ERROR);

					} else {

						if (Integer.valueOf(tb_nombrado.getValue().trim().length() == 0 ? "0" : tb_nombrado.getValue().trim()) == 0
								&& Integer.valueOf(tb_contratado.getValue().trim().length() == 0 ? "0" : tb_contratado.getValue().trim()) == 0
								&& Integer.valueOf(
										tb_otr_pob.getValue().trim().length() == 0 ? "0" : tb_otr_pob.getValue().trim()) == 0) {

							Messagebox.show(
									"Si no existe ninguna persona  con el cargo " + lb_pue_nombre.getValue().trim() + ", "
											+ "por favor, elimine el cargo para que no sea considerado para el próximo mes.",
									"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
							
						

						} else {

							if (tb_cafae.getValue().trim().length() > 0) {

								if (esNumero(tb_cafae.getValue().trim())) {
									tb_otr_inc.setFocus(true); // ENTRAR
								} else {
									Messagebox.show("Ingrese el monto de Comite de Adminsitración del Fondo de Asistencia y Estímulo.", "Aviso", Messagebox.OK,
											Messagebox.EXCLAMATION);
								}

							} else {

								tb_otr_inc.setFocus(true); // ENTRAR

							}
						}
					}
				}

			}
		});

		
		/****
		 * tb_otr_inc
		 * ***/
		 
		tb_otr_inc.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				
				if(
				  tb_nombrado.getValue().trim().length()==0 &&  
				  tb_contratado.getValue().trim().length()==0 &&
				  tb_otr_pob.getValue().trim().length()==0
				  ){
					
					Messagebox.show(
							"Si no existe ninguna persona  con el cargo" + lb_pue_nombre.getValue().trim() + ", "
									+ "por favor, elimine el cargo para que no sea considerado para el próximo mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
					
				}else{
					
         					 if(
							  (tb_nombrado.getValue().trim().length()>0  && !esNumero(tb_nombrado.getValue().trim())) ||
							  (tb_contratado.getValue().trim().length()>0 && !esNumero(tb_contratado.getValue().trim())) ||
 							  (tb_otr_pob.getValue().trim().length()>0  && !esNumero(tb_otr_pob.getValue().trim()))						
							 ){
						 
         						Messagebox.show("Ingrese la cantidad de personal", "Aviso", Messagebox.OK, Messagebox.ERROR);
         						
					         }else{
			
 					        	 if(tb_otr_inc.getValue().trim().length()>0 ){
 					        		  if(!esNumero(tb_otr_pob.getValue().trim())){
 											Messagebox.show("El valor ingreso no está permitido", "Aviso", Messagebox.OK,
 													Messagebox.EXCLAMATION);
 					        		  }else{
 		  					                tb_aguinaldo.focus(); 					        		  					        			  
 					        		  }
 					        	 }else{
  					                tb_aguinaldo.focus(); 					        		 
 					        	 }
					         }
     				}
                
			}});
		
		// aguinaldo
		tb_aguinaldo.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				
				if(
						  tb_nombrado.getValue().trim().length()==0 &&  
						  tb_contratado.getValue().trim().length()==0 &&
						  tb_otr_pob.getValue().trim().length()==0
						  ){
							
					Messagebox.show(
							"Si no existe ninguna persona  con el cargo " + lb_pue_nombre.getValue().trim() + ", "
									+ "por favor, elimine el cargo para que no sea considerado para el próximo mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
					
							
						}else{
							
		         					 if(
									  (tb_nombrado.getValue().trim().length()>0  && !esNumero(tb_nombrado.getValue().trim())) ||
									  (tb_contratado.getValue().trim().length()>0 && !esNumero(tb_contratado.getValue().trim())) ||
		 							  (tb_otr_pob.getValue().trim().length()>0  && !esNumero(tb_otr_pob.getValue().trim()))						
									 ){
								 
		         						Messagebox.show("El valor ingresado no está permitido.", "Aviso", Messagebox.OK, Messagebox.ERROR);
		         						
							         }else{
					
		 					        	 if(tb_aguinaldo.getValue().trim().length()>0 ){
		 					        		  if(!esNumero(tb_aguinaldo.getValue().trim())){
		 											Messagebox.show("Ingrese el monto de aguinaldo", "Aviso", Messagebox.OK,
		 													Messagebox.EXCLAMATION);
		 					        		  }else{
		 					        			 tb_observacion.focus(); 					        		  					        			  
		 					        		  }
		 					        	 }else{
		 					        		tb_observacion.focus(); 					        		 
		 					        	 }
							         }
		     				}
				
				

		  
		  
		  
	    }});

		//  observación
		tb_observacion.addEventListener("onOK", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				
				
				if(
						  tb_nombrado.getValue().trim().length()==0 &&  
						  tb_contratado.getValue().trim().length()==0 &&
						  tb_otr_pob.getValue().trim().length()==0
						  ){
							

					Messagebox.show(
							"Si no existe ninguna persona  con el cargo " + lb_pue_nombre.getValue().trim() + ", "
									+ "por favor, elimine el cargo para que no sea considerado para el próximo mes.",
							"Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
					
							
						}else{
							
		         					if(
									  (tb_nombrado.getValue().trim().length()>0  && !esNumero(tb_nombrado.getValue().trim())) ||
									  (tb_contratado.getValue().trim().length()>0 && !esNumero(tb_contratado.getValue().trim())) ||
		 							  (tb_otr_pob.getValue().trim().length()>0  && !esNumero(tb_otr_pob.getValue().trim()))						
									 ){
		         						Messagebox.show("El valor ingresado no está permitido", "Aviso", Messagebox.OK, Messagebox.ERROR);
							         }else{
							        	 
							        	 
							        	 if (Integer.parseInt(tb_observacion.getId().toString().substring(1, tb_observacion.getId().length())) == j)
												return;

							        	 
							        	 
							        	 
							        	 
							        	 
							        	 
											Textbox tb_nombrado_v = ((Textbox) Path.getComponent("/wn_form_defense/A"
													+ (Integer.parseInt(tb_observacion.getId().toString().substring(1, tb_observacion.getId().length()))
															+ 1)));
											
											
											
											
											tb_nombrado_v.focus();
							        	 
							        	 
							         }
		     				}
	    }});
		
		
		
		/*************** Eliminar ****************/

		bn_eliminar.addEventListener("onClick", new EventListener() {
			public void onEvent(final Event e) throws Exception {
				Messagebox.show("¿Seguro de elimiar?", "Aviso", Messagebox.OK | Messagebox.CANCEL, Messagebox.QUESTION,
						new org.zkoss.zk.ui.event.EventListener() {
					public void onEvent(Event evt) throws InterruptedException {
						if (evt.getName().equals("onOK")) {

							int state = getMovimientoDao().doMovimientoDelete(
									getParametros().getAnio(),
									getParametros().getMes(), 
									getUserBean().getDirectorioBean().getDir_pliego(),
									getFor_codigo(), 
									getReg_codigo(), 
									getGra_codigo(), 
									lb_pue_codigo.getValue(), 
									getCod_sede()
									);

							row.detach();

							if (state > 0) {

								Messagebox.show("Se eliminó", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
								infoCtrl.doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
										getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(),
										getReg_codigo(), getGra_codigo(), getCod_sede());

							}
						} else {

						}
					}
				});

				// doMovimientoList
			}
		});

		
		
		
	}

	private boolean esEntero(Object obj) {

		if (obj instanceof Integer) {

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

