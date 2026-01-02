package com.inei.gob.defense.controller;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;



import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.Grid;
import org.zkoss.zul.Iframe;
import org.zkoss.zul.Image;
import org.zkoss.zul.Label;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Tab;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Toolbar;
import org.zkoss.zul.Toolbarbutton;
import org.zkoss.zul.Window;

import com.dtie.gob.poll.controller.PollController;
import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.FormatoBean;
import com.inei.gob.model.MgradoBean;
import com.inei.gob.model.MovimientoBean;
import com.inei.gob.model.MpuestoBean;
import com.inei.gob.model.PanelBean;
import com.inei.gob.model.Parametros;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.UsuDirBean;
import com.inei.gob.model.dao.MovimientoDao;
import com.inei.gob.model.dao.PanelDao;

import net.sf.jasperreports.engine.JRException;

public class FormDefenseController extends GenericForwardComposer {

	private Window wn_form_defense;
	private MovimientoDao movimientoDao;
	private MovimientoBean movimientoBean;

	private List<MovimientoBean> listMovimiento_rp; // régimen público
	private List<MovimientoBean> listMovimiento_rpd; // régimen privado
	private List<MovimientoBean> listMovimiento_re; // régimen especial
	private List<MovimientoBean> listMovimiento_fa; // régimen especial
	private List<MovimientoBean> listMovimiento_ca;
	private List<MovimientoBean> listMovimiento_lc; // SIN RÉGIMEN LABORAL
	private List<MovimientoBean> listMovimiento_ls; // LOCADOR DE SERVIOS

	private Tab tab_public_rules; // RÉGIMEN PÚBLICO" />
	private Tab tab_private_regime; // RÉGIMEN PRIVADO" />
	private Tab tab_armed_forces; // FUERZAS ARMADAS" />
	private Tab tab_cas; // CAS" />
	private Tab tab_consolidated; // CONSOLIDADO" />
	private Tab tab_service_locators; // locadores de servicios
	private Grid gd_form_service_locators;
	private Button bt_add_row_ls;
	private Button bt_save_ls;
	private Toolbarbutton tbl_pu_em_service_locators;

	private Label lbl_fd_ls_title;

	private Toolbar tl_download;
	private Iframe ifr_report_a;

	private FormatoBean formatoBean;
	private UsuDirBean usuDirBean;

	private UserBean userBean;
	private PollController infoCtrl;

	private String reg_codigo;
	private String for_codigo;
	private String gra_codigo;

	/**
	 * grabar
	 * 
	 */

	private Button bt_save_fd;

	/**
	 * 
	 * permiso
	 * 
	 * @throws JRException
	 * @throws SQLException
	 * @throws InterruptedException
	 */

	private PanelDao panelDao;
	private PanelBean panelBean;
	private DirectorioBean directorioBean;

	private Parametros parametros;

	/**************************/

	private Button bt_add_row;
	private Button bt_add_row_private;
	private Button bt_add_row_armedForce;
	private Button bt_add_row_cas;

	/**************************/

	private Grid gd_form_defense;
	private Grid gd_form_defense_private;
	private Grid gd_form_defense_armedForce;
	private Grid gd_form_defense_cas;
	private Grid gd_form_defense_specialRaces;
	private Grid gd_form_defense_local;

	/***************************/

	private Label lbl_fd_pu_title; // regimen publico
	private Label lbl_dp_rp_title; // regimen privado
	private Label lbl_df_sr_title; // regimen especial
	private Label lbl_df_af_title; // fuerzas armdas
	private Label lbl_ca_ca_title; // cas
	private Label lbl_ca_local_title; // locación

	/************** regimén público ******************/

	private Toolbarbutton tbl_pu_em_director; // FUNCIONARIO Y DIRECTIVO
	private Toolbarbutton tbl_pu_professional; // PROFESIONALES
	private Toolbarbutton tbl_pu_technical; // técnico
	private Toolbarbutton tbl_pu_auxiliares; // auxiliares

	/*******************************/

	/******************* regimén privado *********************/

	private Toolbarbutton tlb_pr_executive; // directivos
	private Toolbarbutton tlb_pr_professional; // profesionales

	private Toolbarbutton tlb_pr_technical; // técnicos
	private Toolbarbutton tlb_pr_auxiliaries; // auxiliares

	/***************************** regimen especila ***********/

	private Toolbarbutton tlb_sr_diplomants; // DIPLOMÁTICOS
	private Toolbarbutton tlb_sr_do_university; // DOCENTE UNIVERSITARIO

	private Toolbarbutton tlb_sr_sc_healt; // ESCALAFONADOS DE LA SALUD
	private Toolbarbutton tlb_sr_he_professional; // PROFESIONALES DE LA SALUD
	private Toolbarbutton tlb_sr_ma_judicial; // MAGISTRADOS DEL PODER JUDICIAL
	private Toolbarbutton tlb_sr_ma_reforma; // REFORMA MAGISTERIAL

	/****************** fuerzas armadas ***********/

	private Toolbarbutton tlb_af_pe_army; // EJERCITO PERUANO" />
	private Toolbarbutton tlb_af_ma_wa_peru; // MARINA DE GUERRA DEL PERÚ" />
	private Toolbarbutton tlb_af_ai_fo_peru; // FUERZA AÉREA DEL PERÚ" />
	private Toolbarbutton tlb_af_na_po_peru; // POLICÍA NACIONAL DEL PERÚ" />

	/******************** cas ****************************/

	private Toolbarbutton tlb_cas_cas; // cas

	/******************** locacopo ****************************/
	private Toolbarbutton tlb_cas_local; // locación

	/******************************/
	private Window vna = null;
	/*******************/
	private String cod_sede = null;

	/***************/

	// estado de tab locación
	int on_lc = 0;

	// estado de tab cas
	int on_cs = 0;

	public FormDefenseController() {

		if (Sessions.getCurrent().getAttribute("session") == null)
			Executions.sendRedirect("/index.zul");

	}

	public void onCreate$wn_form_defense() throws JRException, SQLException, InterruptedException {

		setUserBean(null);
		setUserBean((UserBean) Sessions.getCurrent().getAttribute("session"));
		HashMap map = (HashMap) Executions.getCurrent().getAttribute("data");

		if (map != null) {

			setCod_sede((String) map.get("cod_sede"));
			setParametros((Parametros) map.get("parametros"));
			infoCtrl = (PollController) map.get("infoCtrl");
			setFor_codigo((String) map.get("for_codigo"));

			setReg_codigo("01");

			setGra_codigo("01");

			lbl_fd_pu_title.setValue(" > " + tbl_pu_em_director.getLabel());

			tbl_pu_em_director.setStyle("background:#0093F9;color:#FFFFFF;");

			if (!getCod_sede().trim().equals("00")) {

				doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
						getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
						getGra_codigo(), getCod_sede().trim());

			}

		} else {
			wn_form_defense.detach();

		}

	}

	/*
	 * LOCADORES DE SERVCIOS
	 * 
	 */

	public void onClick$tab_service_locators() {

		tbl_pu_em_service_locators.setStyle("background:#0093F9;color:#FFFFFF;");
		lbl_fd_ls_title.setValue(" > " + tbl_pu_em_service_locators.getLabel());

		setReg_codigo("07");
		setGra_codigo("01");

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_cas_cas() {

		tlb_cas_cas.setStyle("background:#0093F9;color:#FFFFFF;");

		setGra_codigo("01");
		lbl_ca_ca_title.setValue(" > " + tlb_cas_cas.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	/**************************
	 * fuerzas armandas
	 ************************************/

	public void onClick$tlb_af_pe_army() {

		tlb_af_pe_army.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_af_ma_wa_peru.setStyle("background:#D2EDFB;");
		tlb_af_ai_fo_peru.setStyle("background:#D2EDFB;");
		tlb_af_na_po_peru.setStyle("background:#D2EDFB;");

		setGra_codigo("01");

		lbl_df_af_title.setValue(" > " + tlb_af_pe_army.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_af_ma_wa_peru() {

		tlb_af_pe_army.setStyle("background:#D2EDFB;");
		tlb_af_ma_wa_peru.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_af_ai_fo_peru.setStyle("background:#D2EDFB;");
		tlb_af_na_po_peru.setStyle("background:#D2EDFB;");

		setGra_codigo("02");

		lbl_df_af_title.setValue(" > " + tlb_af_ma_wa_peru.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_af_ai_fo_peru() {

		tlb_af_pe_army.setStyle("background:#D2EDFB;");
		tlb_af_ma_wa_peru.setStyle("background:#D2EDFB;");
		tlb_af_ai_fo_peru.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_af_na_po_peru.setStyle("background:#D2EDFB;");

		setGra_codigo("03");

		lbl_df_af_title.setValue(" > " + tlb_af_ai_fo_peru.getLabel());
		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_af_na_po_peru() {

		tlb_af_pe_army.setStyle("background:#D2EDFB;");
		tlb_af_ma_wa_peru.setStyle("background:#D2EDFB;");
		tlb_af_ai_fo_peru.setStyle("background:#D2EDFB;");
		tlb_af_na_po_peru.setStyle("background:#0093F9;color:#FFFFFF;");

		setGra_codigo("04");

		lbl_df_af_title.setValue(" > " + tlb_af_na_po_peru.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	/*****************************
	 * régimen especial
	 ****************************/

	public void onClick$tlb_sr_diplomants() {

		tlb_sr_diplomants.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_sr_do_university.setStyle("background:#D2EDFB;");
		tlb_sr_sc_healt.setStyle("background:#D2EDFB;");
		tlb_sr_he_professional.setStyle("background:#D2EDFB;");
		tlb_sr_ma_judicial.setStyle("background:#D2EDFB;");
		tlb_sr_ma_reforma.setStyle("background:#D2EDFB;");

		setGra_codigo("01");

		lbl_df_sr_title.setValue(" > " + tlb_sr_diplomants.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_sr_do_university() {

		tlb_sr_diplomants.setStyle("background:#D2EDFB;");
		tlb_sr_do_university.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_sr_sc_healt.setStyle("background:#D2EDFB;");
		tlb_sr_he_professional.setStyle("background:#D2EDFB;");
		tlb_sr_ma_judicial.setStyle("background:#D2EDFB;");
		tlb_sr_ma_reforma.setStyle("background:#D2EDFB;");

		setGra_codigo("02");

		lbl_df_sr_title.setValue(" > " + tlb_sr_do_university.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_sr_sc_healt() {

		tlb_sr_diplomants.setStyle("background:#D2EDFB;");
		tlb_sr_do_university.setStyle("background:#D2EDFB;");
		tlb_sr_sc_healt.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_sr_he_professional.setStyle("background:#D2EDFB;");
		tlb_sr_ma_judicial.setStyle("background:#D2EDFB;");
		tlb_sr_ma_reforma.setStyle("background:#D2EDFB;");

		setGra_codigo("03");

		lbl_df_sr_title.setValue(" > " + tlb_sr_sc_healt.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_sr_he_professional() {

		tlb_sr_diplomants.setStyle("background:#D2EDFB;");
		tlb_sr_do_university.setStyle("background:#D2EDFB;");
		tlb_sr_sc_healt.setStyle("background:#D2EDFB;");
		tlb_sr_he_professional.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_sr_ma_judicial.setStyle("background:#D2EDFB;");
		tlb_sr_ma_reforma.setStyle("background:#D2EDFB;");

		setGra_codigo("04");

		lbl_df_sr_title.setValue(" > " + tlb_sr_he_professional.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_sr_ma_judicial() {

		tlb_sr_diplomants.setStyle("background:#D2EDFB;");
		tlb_sr_do_university.setStyle("background:#D2EDFB;");
		tlb_sr_sc_healt.setStyle("background:#D2EDFB;");
		tlb_sr_he_professional.setStyle("background:#D2EDFB;");
		tlb_sr_ma_judicial.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_sr_ma_reforma.setStyle("background:#D2EDFB;");

		setGra_codigo("05");

		lbl_df_sr_title.setValue(" > " + tlb_sr_ma_judicial.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_sr_ma_reforma() {

		tlb_sr_diplomants.setStyle("background:#D2EDFB;");
		tlb_sr_do_university.setStyle("background:#D2EDFB;");
		tlb_sr_sc_healt.setStyle("background:#D2EDFB;");
		tlb_sr_he_professional.setStyle("background:#D2EDFB;");
		tlb_sr_ma_judicial.setStyle("background:#D2EDFB;");
		tlb_sr_ma_reforma.setStyle("background:#0093F9;color:#FFFFFF;");

		setGra_codigo("06");

		lbl_df_sr_title.setValue(" > " + tlb_sr_ma_reforma.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	/************************ régimen privado ****************/

	public void onClick$tlb_pr_executive() {

		tlb_pr_executive.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_pr_professional.setStyle("background:#D2EDFB;");
		tlb_pr_technical.setStyle("background:#D2EDFB;");
		tlb_pr_auxiliaries.setStyle("background:#D2EDFB;");

		setGra_codigo("01");

		lbl_dp_rp_title.setValue(" > " + tlb_pr_executive.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_pr_professional() {

		tlb_pr_executive.setStyle("background:#D2EDFB;");
		tlb_pr_professional.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_pr_technical.setStyle("background:#D2EDFB;");
		tlb_pr_auxiliaries.setStyle("background:#D2EDFB;");

		setGra_codigo("02");

		lbl_dp_rp_title.setValue(" > " + tbl_pu_professional.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_pr_technical() {

		tlb_pr_executive.setStyle("background:#D2EDFB;");
		tlb_pr_professional.setStyle("background:#D2EDFB;");
		tlb_pr_technical.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_pr_auxiliaries.setStyle("background:#D2EDFB;");

		setGra_codigo("03");

		lbl_dp_rp_title.setValue(" > " + tlb_pr_technical.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tlb_pr_auxiliaries() {

		tlb_pr_executive.setStyle("background:#D2EDFB;");
		tlb_pr_professional.setStyle("background:#D2EDFB;");
		tlb_pr_technical.setStyle("background:#D2EDFB;");
		tlb_pr_auxiliaries.setStyle("background:#0093F9;color:#FFFFFF;");

		setGra_codigo("04");

		lbl_dp_rp_title.setValue(" > " + tlb_pr_auxiliaries.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	/***************** RÉGIMEN PÚBLICO *********************/

	public void onClick$tbl_pu_em_director() {

		tbl_pu_em_director.setStyle("background:#0093F9;color:#FFFFFF;");
		tbl_pu_professional.setStyle("background:#D2EDFB;");
		tbl_pu_technical.setStyle("background:#D2EDFB;");
		tbl_pu_auxiliares.setStyle("background:#D2EDFB;");

		setGra_codigo("01");
		lbl_fd_pu_title.setValue(" > " + tbl_pu_em_director.getLabel());
		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tbl_pu_professional() {

		tbl_pu_em_director.setStyle("background:#D2EDFB;");
		tbl_pu_professional.setStyle("background:#0093F9;color:#FFFFFF;");
		tbl_pu_technical.setStyle("background:#D2EDFB;");
		tbl_pu_auxiliares.setStyle("background:#D2EDFB;");

		setGra_codigo("02");

		lbl_fd_pu_title.setValue(" > " + tbl_pu_professional.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tbl_pu_technical() {

		tbl_pu_em_director.setStyle("background:#D2EDFB;");
		tbl_pu_professional.setStyle("background:#D2EDFB;");
		tbl_pu_technical.setStyle("background:#0093F9;color:#FFFFFF;");
		tbl_pu_auxiliares.setStyle("background:#D2EDFB;");

		setGra_codigo("03");

		lbl_fd_pu_title.setValue(" > " + tbl_pu_technical.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tbl_pu_auxiliares() {

		tbl_pu_em_director.setStyle("background:#D2EDFB;");
		tbl_pu_professional.setStyle("background:#D2EDFB;");
		tbl_pu_technical.setStyle("background:#D2EDFB;");
		tbl_pu_auxiliares.setStyle("background:#0093F9;color:#FFFFFF;");

		setGra_codigo("04");

		lbl_fd_pu_title.setValue(" > " + tbl_pu_auxiliares.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	/***************** fin público *********************/

	public void onClick$bt_add_row() {
		window();
	}

	public void onClick$bt_add_row_private() {
		window();
	}

	private void window() {

		vna = null;

		HashMap map = new HashMap();
		map.put("state", "addRow");
		map.put("cod_sede", getCod_sede().trim());
		map.put("parameters", getParametros());
		map.put("reg_codigo", getReg_codigo());
		map.put("gra_codigo", getGra_codigo());
		map.put("for_codigo", getFor_codigo());
		map.put("infoCtrl", this);

		if (vna == null || vna.equals(null)) {

			vna = (Window) Executions.createComponents("/apps/form/addRow.zul", null, map);
			vna.doModal();

		} else {

			vna.detach();
		}

	}

	public void onClick$bt_add_row_specialRaces() {
		window();
	}

	public void onClick$bt_add_row_armedForce() {
		window();
	}

	// 21052018

	public void onClick$bt_add_row_cas() {

		window();
	}

	public void onClick$bt_add_row_ls() {

		window();

	}

	public void onClick$bt_add_row_local() {

		window();

	}

	/*
	 * régimen público
	 */

	public void onClick$tab_public_rules() {

		tbl_pu_em_director.setStyle("background:#0093F9;color:#FFFFFF;");
		tbl_pu_professional.setStyle("background:#D2EDFB;");
		tbl_pu_technical.setStyle("background:#D2EDFB;");
		tbl_pu_auxiliares.setStyle("background:#D2EDFB;");

		setReg_codigo("01");
		setGra_codigo("01");
		lbl_fd_pu_title.setValue(" > " + tbl_pu_em_director.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tab_private_regime() {

		tlb_pr_executive.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_pr_professional.setStyle("background:#D2EDFB;");
		tlb_pr_technical.setStyle("background:#D2EDFB;");
		tlb_pr_auxiliaries.setStyle("background:#D2EDFB;");

		setReg_codigo("02");
		setGra_codigo("01");
		lbl_dp_rp_title.setValue(" > " + tlb_pr_executive.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tab_special_races() {

		tlb_sr_diplomants.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_sr_do_university.setStyle("background:#D2EDFB;");
		tlb_sr_sc_healt.setStyle("background:#D2EDFB;");
		tlb_sr_he_professional.setStyle("background:#D2EDFB;");
		tlb_sr_ma_judicial.setStyle("background:#D2EDFB;");
		tlb_sr_ma_reforma.setStyle("background:#D2EDFB;");

		setReg_codigo("03");
		setGra_codigo("01");
		lbl_df_sr_title.setValue(" > " + tlb_sr_diplomants.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tab_armed_forces() {

		tlb_af_pe_army.setStyle("background:#0093F9;color:#FFFFFF;");
		tlb_af_ma_wa_peru.setStyle("background:#D2EDFB;");
		tlb_af_ai_fo_peru.setStyle("background:#D2EDFB;");
		tlb_af_na_po_peru.setStyle("");

		setReg_codigo("04");

		setGra_codigo("01");
		lbl_df_af_title.setValue(" > " + tlb_af_pe_army.getLabel());

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void onClick$tab_cas() {

		tlb_cas_cas.setStyle("background:#0093F9;color:#FFFFFF;");

		setReg_codigo("05");
		setGra_codigo("01");
		lbl_ca_ca_title.setValue(" > " + tlb_cas_cas.getLabel());

		// if (on_cs == 0) {

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());
		// on_cs = 1;
		// }

	}

	public void onClick$tab_local() {

		setReg_codigo("06");
		setGra_codigo("01");

		tlb_cas_local.setStyle("background:#0093F9;color:#FFFFFF;");
		lbl_ca_local_title.setValue(" > " + tlb_cas_local.getLabel());

		// if(on_lc == 0) {

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());
		// on_lc = 1;
		// }

	}

	public void onClick$tab_consolidated() throws JRException, SQLException, InterruptedException {

		getMovimientoDao().doFormatA(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getCod_sede(), ifr_report_a,
				"/WEB-INF/reporte/rpto_format_A.jasper", "pdf");

	}

	public void onClick$tl_download() throws JRException, SQLException, InterruptedException {

		getMovimientoDao().doFormatA(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getCod_sede(), ifr_report_a,
				"/WEB-INF/reporte/rpto_format_A.jasper", "xls");

	}

	// añadir

	public void addCargo(String pue_codigo, String tb_position)

	{

		doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(), getGra_codigo(),
				getCod_sede());

	}

	public void doMovimientoList(String mov_anio, String mov_mes, String dir_secuencia, String for_codigo,
			String reg_codigo, String gra_codigo, String cod_sede) {

		if (reg_codigo.trim().equals("01")) {

			setListMovimiento_rp(null);
			setListMovimiento_rp(getMovimientoDao().doMovimientoList(mov_anio, mov_mes, dir_secuencia, for_codigo,
					reg_codigo, gra_codigo, cod_sede));

			doListModelList(getListMovimiento_rp());

		} else if (reg_codigo.trim().equals("02")) {

			setListMovimiento_rpd(null);
			setListMovimiento_rpd(getMovimientoDao().doMovimientoList(mov_anio, mov_mes, dir_secuencia, for_codigo,
					reg_codigo, gra_codigo, cod_sede));

			doListModelList(getListMovimiento_rpd());

		} else if (reg_codigo.trim().equals("03")) {

			setListMovimiento_re(null);
			setListMovimiento_re(getMovimientoDao().doMovimientoList(mov_anio, mov_mes, dir_secuencia, for_codigo,
					reg_codigo, gra_codigo, cod_sede));

			doListModelList(getListMovimiento_re());

		} else if (reg_codigo.trim().equals("04")) {

			setListMovimiento_re(null);

			setListMovimiento_fa(getMovimientoDao().doMovimientoList(mov_anio, mov_mes, dir_secuencia, for_codigo,
					reg_codigo, gra_codigo, cod_sede));

			doListModelList(getListMovimiento_fa());

		} else if (reg_codigo.trim().equals("05")) {

			setListMovimiento_ca(null);
			setListMovimiento_ca(getMovimientoDao().doMovimientoList(mov_anio, mov_mes, dir_secuencia, for_codigo,
					reg_codigo, gra_codigo, cod_sede));

			doListModelList(getListMovimiento_ca());

		} else if (reg_codigo.trim().equals("06")) {

			setListMovimiento_lc(null);
			setListMovimiento_lc(getMovimientoDao().doMovimientoList(mov_anio, mov_mes, dir_secuencia, for_codigo,
					reg_codigo, gra_codigo, cod_sede));

			doListModelList(getListMovimiento_lc());

		} else if (reg_codigo.trim().equals("07")) {

			setListMovimiento_ls(null);
			setListMovimiento_ls(getMovimientoDao().doMovimientoList(mov_anio, mov_mes, dir_secuencia, for_codigo,
					reg_codigo, gra_codigo, cod_sede));

			doListModelList(getListMovimiento_ls());

		}

	}

	public void onClick$bt_save_fd() {
		save(gd_form_defense);
	}

	/********** LOCACIONS DE SERVCIOS ********/

	public void onClick$bt_save_ls() {
		String flag = "no save";
		String pue_codigo = null;
		String pue_nombre = null;
		String mov_contratado = null;
		String mov_remu_imp = null;
		String observacion = null;
		Image img_mensaje = null;
		int state = 0;
		for (int i = 0; i < gd_form_service_locators.getRows().getChildren().size(); i++) {
			flag = "save";
			pue_codigo = null;
			pue_nombre = null;
			mov_contratado = null;
			mov_remu_imp = null;
			observacion = null;
			img_mensaje = null;
			for (int j = 0; j < gd_form_service_locators.getRows().getChildren().get(i).getChildren().size(); j++) {
				Object o = gd_form_service_locators.getRows().getChildren().get(i).getChildren().get(j);

				switch (j) {
				case 0: // código puesto
					pue_codigo = ((Label) o).getValue().toString();
					break;
				case 1: // código puesto
					pue_nombre = ((Label) o).getValue().toString();
					break;
				case 2: // contratados
					mov_contratado = ((Textbox) o).getValue().toString();
					break;
				case 3: // remuneración
					mov_remu_imp = ((Textbox) o).getValue().toString();
					break;
				case 4: // observación
					observacion = ((Textbox) o).getValue();
					break;
				case 6: // otros
					img_mensaje = new Image();
					img_mensaje = ((Image) o);
					break;
				}
			}

			if (mov_contratado.trim().equals("")) {
				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Si no existe ninguna persona en  el cargo " + pue_nombre
						+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.");
				msg(img_mensaje, pue_codigo);
				continue;
			}

			if (mov_contratado.trim().length() > 0 && !esNumero(mov_contratado.trim())) {
				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado en nombrado no está permitido.");
				msg(img_mensaje, pue_codigo);
				continue;
			}

			if (mov_contratado.trim().length() > 0 && !esNumero(mov_contratado.trim())) {
				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado en contratado no está permitido.");
				msg(img_mensaje, pue_codigo);
				continue;
			}

			if (mov_remu_imp.trim().equals("")) {
				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Ingrese al menos una tasa de remuneración permanente.");
				msg(img_mensaje, pue_codigo);
				continue;
			}

			if (mov_remu_imp.trim().length() > 0) {
				if (!esNumero(mov_remu_imp.trim())) {
					flag = "no save";
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);

					continue;
				}
			}

			if (flag.equals("save")) {
				state = getMovimientoDao().doMovimientoUpdate(getParametros().getAnio(), getParametros().getMes(),
						getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
						getGra_codigo(), pue_codigo, null,
						mov_contratado.equals("") || mov_contratado.equals(null) ? null : mov_contratado.trim(), null,
						mov_remu_imp.equals("") || mov_remu_imp.equals(null) ? null : mov_remu_imp.trim(), null, null,
						null, null, null, getCod_sede().trim(), null, null,
						observacion.equals("") || observacion.equals(null) ? null : observacion.trim(), null);

				if (state > 0) {
					img_mensaje.setSrc("/images/grabado.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("Se registró");
					msg(img_mensaje, pue_codigo);
				} else {
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("No se ha grabado.");
				}
			}
		}

	}

	public void onClick$bt_save_specialRaces() {
		save(gd_form_defense_specialRaces);
	}

	public void onClick$bt_save_armedForce() {
		save(gd_form_defense_armedForce);
	}

	private void save(Grid grdDetail) {

		/*
		 * getMovimientoBean().set()
		 */

		String flag = "no save";

		String pue_codigo = null;
		String mov_nombrado = null;
		String mov_contratado = null;
		String mov_otr_pob = null;
		String mov_remu_imp = null;
		String mov_aeta = null;
		String mov_cafae = null;
		String mov_otr_inc = null;
		String pue_nombre = null;
		String aguinaldo = null;
		String observacion = null;

		Image img_mensaje = null;

		int state = 0;

		for (int i = 0; i < grdDetail.getRows().getChildren().size(); i++) {

			flag = "save";
			pue_codigo = null;
			pue_nombre = null;
			mov_nombrado = null;
			mov_contratado = null;
			mov_otr_pob = null;
			mov_remu_imp = null;
			mov_aeta = null;
			mov_cafae = null;
			mov_otr_inc = null;
			aguinaldo = null;
			observacion = null;
			img_mensaje = null;

			for (int j = 0; j < grdDetail.getRows().getChildren().get(i).getChildren().size(); j++) {
				Object o = grdDetail.getRows().getChildren().get(i).getChildren().get(j);

				switch (j) {
				case 0: // código puesto
					pue_codigo = ((Label) o).getValue().toString();
					break;

				case 1: // código puesto

					pue_nombre = ((Label) o).getValue().toString();
					break;

				case 2: // nombrados

					mov_nombrado = ((Textbox) o).getValue().toString();
					break;

				case 3: // contratados

					mov_contratado = ((Textbox) o).getValue().toString();
					break;

				case 4: // otros

					mov_otr_pob = ((Textbox) o).getValue().toString();
					break;

				case 5: // remuneración

					mov_remu_imp = ((Textbox) o).getValue().toString();
					break;

				case 6: // AETA

					mov_aeta = ((Textbox) o).getValue().toString();
					break;

				case 7: // cafae

					mov_cafae = ((Textbox) o).getValue();
					break;

				case 8: // otros

					mov_otr_inc = ((Textbox) o).getValue();
					break;

				case 9: // aguinaldo

					aguinaldo = ((Textbox) o).getValue();

					break;

				case 10: // observación

					observacion = ((Textbox) o).getValue();

					break;

				case 12: // otros

					img_mensaje = new Image();
					img_mensaje = ((Image) o);

					break;

				}
			}

			if (mov_nombrado.trim().equals("") && mov_contratado.trim().equals("") && mov_otr_pob.trim().equals("")) {

				flag = "no save";

				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Si no existe ninguna persona en  el cargo " + pue_nombre
						+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.");

				msg(img_mensaje, pue_codigo);
				continue;

			}

			if ((mov_nombrado.trim().length() > 0 && !esNumero(mov_nombrado.trim()))
					|| (mov_contratado.trim().length() > 0 && !esNumero(mov_contratado.trim()))
					|| (mov_otr_pob.trim().length() > 0 && !esNumero(mov_otr_pob.trim()))) {

				flag = "no save";

				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado en nombrado no está permitido.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_contratado.trim().length() > 0 && !esNumero(mov_contratado.trim())) {

				flag = "no save";

				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado en contratado no está permitido.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_otr_pob.trim().length() > 0 && !esNumero(mov_otr_pob.trim())) {
				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado en otros no está permitido.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_remu_imp.trim().equals("") && mov_aeta.trim().equals("") && mov_cafae.trim().equals("")
					&& mov_otr_inc.trim().equals("")) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Ingrese al menos una tasa de remuneración permanente.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_remu_imp.trim().length() > 0) {
				if (!esNumero(mov_remu_imp.trim())) {

					flag = "no save";
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);

					continue;
				}
			}

			if (mov_aeta.trim().length() > 0) {
				if (!esNumero(mov_aeta.trim())) {

					flag = "no save";
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);

					continue;
				}

			}

			if (mov_cafae.trim().length() > 0) {
				if (!esNumero(mov_cafae.trim())) {

					flag = "no save";

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);

					continue;
				}

			}

			if (mov_otr_inc.trim().length() > 0) {
				if (!esNumero(mov_otr_inc.trim())) {

					flag = "no save";
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);
					continue;
				}

			}

			if (aguinaldo.trim().length() > 0) {
				if (!esNumero(aguinaldo.trim())) {
					flag = "no save";

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);
					continue;
				}

			}

			if (flag.equals("save")) {

				state = getMovimientoDao().doMovimientoUpdate(getParametros().getAnio(), getParametros().getMes(),
						getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
						getGra_codigo(), pue_codigo,
						mov_nombrado.equals("") || mov_nombrado.equals(null) ? null : mov_nombrado.trim(),
						mov_contratado.equals("") || mov_contratado.equals(null) ? null : mov_contratado.trim(),
						mov_otr_pob.equals("") || mov_otr_pob.equals(null) ? null : mov_otr_pob.trim(),
						mov_remu_imp.equals("") || mov_remu_imp.equals(null) ? null : mov_remu_imp.trim(), null, null,
						mov_aeta.equals("") || mov_aeta.equals(null) ? null : mov_aeta.trim(),
						mov_cafae.equals("") || mov_cafae.equals(null) ? null : mov_cafae.trim(),
						mov_otr_inc.equals("") || mov_otr_inc.equals(null) ? null : mov_otr_inc.trim(),
						getCod_sede().trim(), aguinaldo.equals("") || aguinaldo.equals(null) ? null : aguinaldo.trim(),
						null, observacion.equals("") || observacion.equals(null) ? null : observacion.trim(), null);

				if (state > 0) {

					img_mensaje.setSrc("/images/grabado.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("Se registró");
					msg(img_mensaje, pue_codigo);

				} else {

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("No se ha grabado.");

				}
			}
		}

	}

	/// CAS
	public void onClick$bt_save_cas() {

		int state = 0;
		String pue_codigo = null;
		String mov_contratado = null;
		String mov_otr_pob = null;
		String mov_remu_imp = null;
		String mov_otr_inc = null;
		Label pue_nombre = null;
		String flag = "no save";
		String mov_aguinaldo = null;
		String mov_observacion = null;
		Image img_mensaje = null;

		for (int i = 0; i < gd_form_defense_cas.getRows().getChildren().size(); i++) {
			flag = "save";
			pue_codigo = null;
			pue_nombre = null;
			mov_contratado = null;
			mov_otr_pob = null;
			mov_remu_imp = null;
			mov_otr_inc = null;
			img_mensaje = null;
			mov_aguinaldo = null;
			mov_observacion = null;

			for (int j = 0; j < gd_form_defense_cas.getRows().getChildren().get(i).getChildren().size(); j++) {
				Object o = gd_form_defense_cas.getRows().getChildren().get(i).getChildren().get(j);

				switch (j) {
				case 0: // código puesto
					pue_codigo = ((Label) o).getValue().toString();
					break;

				case 1: // código puesto

					pue_nombre = new Label();
					pue_nombre = ((Label) o);
					break;

				case 2: // contratados
					mov_contratado = ((Textbox) o).getValue().toString().trim();
					break;

				case 3: // otros
					mov_otr_pob = ((Textbox) o).getValue().toString().trim();
					break;

				case 4: // remuneración
					mov_remu_imp = ((Textbox) o).getValue().toString().trim();
					break;

				case 5: // mov_otr_inc
					mov_otr_inc = ((Textbox) o).getValue().toString().trim();
					break;

				case 6: // mov_otr_inc
					mov_aguinaldo = ((Textbox) o).getValue().toString().trim();
					break;

				case 7: // otros
					mov_observacion = ((Textbox) o).getValue().toString().trim();
					break;

				case 9: // mensaje
					img_mensaje = ((Image) o);
					break;

				}
			}

			if (mov_contratado.trim().equals("") && mov_otr_pob.trim().equals("")) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Si no existe ninguna persona con el cargo " + pue_nombre.getValue()
						+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_contratado.trim().length() > 0 && !esNumero(mov_contratado.trim())) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_otr_pob.trim().length() > 0 && !esNumero(mov_otr_pob.trim())) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_remu_imp.trim().equals("") && mov_otr_inc.trim().equals("")) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext(
						"Ingrese la remuneración o otros incentivos  del cargo " + pue_nombre.getValue() + ".");
				msg(img_mensaje, pue_codigo);
				continue;
			}

			if (mov_remu_imp.trim().length() > 0) {
				if (!esNumero(mov_remu_imp.trim())) {

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);
					continue;
				}
			}

			if (mov_otr_inc.trim().length() > 0) {
				if (!esNumero(mov_otr_inc.trim())) {

					flag = "no save";
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);
					continue;
				}
			}

			if (mov_aguinaldo.trim().length() > 0) {
				if (!esNumero(mov_aguinaldo.trim())) {
					flag = "no save";
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no está permitido.");
					msg(img_mensaje, pue_codigo);
					continue;
				}
			}

			if (flag.equals("save")) {

				state = getMovimientoDao().doMovimientoUpdate(getParametros().getAnio(), getParametros().getMes(),
						getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), // For_codigo
						getReg_codigo(), // Reg_codigo
						getGra_codigo(), // Gra_codigo
						pue_codigo, null, // mov_nombrado
						mov_contratado.equals("") ? null : mov_contratado.trim(),
						mov_otr_pob.equals("") ? null : mov_otr_pob.trim(),
						mov_remu_imp.equals("") ? null : mov_remu_imp.trim(), null, // mov_car_soc
						null, // mov_ing_no_di
						null, // mov_aeta.equals("") ? null : mov_aeta.trim(),
						null, // mov_cafae.equals("") ? null : mov_cafae.trim(),
						mov_otr_inc.equals("") ? null : mov_otr_inc.trim(), getCod_sede(), mov_aguinaldo, // mov_aguinaldo
						null, // mov_grati
						mov_observacion, null // mov_personsal
				);

				if (state > 0) {

					img_mensaje.setSrc("/images/grabado.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("No se registró.");
					msg(img_mensaje, pue_codigo);

				} else {

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("No se registró.");
					msg(img_mensaje, pue_codigo);

				}

			}

		}
	}

	// RÉGIMEN PRIVADO
	public void onClick$bt_save_private() {

		int state = 0;
		String pue_codigo = null;
		String mov_contratado = null;
		String mov_otr_pob = null;
		String mov_remu_imp = null;
		String mov_otr_inc = null;
		String mov_grati = null;
		String mov_observacion = null;
		Label pue_nombre = null;
		String flag = "no save";
		Image img_mensaje = null;

		for (int i = 0; i < gd_form_defense_private.getRows().getChildren().size(); i++) {

			flag = "save";
			pue_codigo = null;
			pue_nombre = null;
			mov_contratado = null;
			mov_otr_pob = null;
			mov_remu_imp = null;
			mov_otr_inc = null;
			img_mensaje = null;
			mov_grati = null;
			mov_observacion = null;
			img_mensaje = null;

			for (int j = 0; j < gd_form_defense_private.getRows().getChildren().get(i).getChildren().size(); j++) {
				Object o = gd_form_defense_private.getRows().getChildren().get(i).getChildren().get(j);

				switch (j) {
				case 0: // código puesto
					pue_codigo = ((Label) o).getValue().toString();
					break;

				case 1: // código puesto

					pue_nombre = new Label();
					pue_nombre = ((Label) o);
					break;

				case 2: // contratados

					mov_contratado = ((Textbox) o).getValue().toString();
					break;

				case 3: // otros

					mov_otr_pob = ((Textbox) o).getValue().toString();
					break;

				case 4: // remuneración

					mov_remu_imp = ((Textbox) o).getValue().toString();
					break;

				case 5: // otros

					mov_otr_inc = ((Textbox) o).getValue();
					break;

				case 6: // gratificación

					mov_grati = ((Textbox) o).getValue();
					break;

				case 7: // observación

					mov_observacion = ((Textbox) o).getValue();
					break;

				case 9: // mesaje

					img_mensaje = ((Image) o);
					break;

				}
			}

			if (mov_contratado.trim().equals("") && mov_otr_pob.trim().equals("")) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext(
						"Si no existe ningún personal con el cargo " + pue_nombre.getValue() + ".Elimine el cargo.");
				continue;

			}

			if ((mov_contratado.trim().length() > 0 && !esNumero(mov_contratado.trim()))
					|| (mov_otr_pob.trim().length() > 0 && !esNumero(mov_otr_pob.trim()))) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Sólo se permiten valores númericos");

				continue;

			}

			if (mov_remu_imp.trim().equals("") && mov_otr_inc.trim().equals("")) {

				flag = "no save";

				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Si no existe ningún personal con esa remuneración " + pue_nombre.getValue()
						+ ". Elimine el cargo.");

				continue;
			}

			if (mov_remu_imp.trim().length() > 0) {
				if (!esNumero(mov_remu_imp.trim())) {

					flag = "no save";

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("Sólo se permiten valores númericos.");

					continue;
				}
			}

			if (mov_otr_inc.trim().length() > 0) {
				if (!esNumero(mov_otr_inc.trim())) {

					flag = "no save";

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("Sólo se permiten valores númericos");

					continue;
				}

			}

			if (flag.equals("no save")) {

				flag = "no save";

				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Se  registró correctamente.");

				continue;

			}

			if (flag.equals("save")) {

				state = getMovimientoDao().doMovimientoUpdate(getParametros().getAnio().toString(),
						getParametros().getMes().toString(),
						getUserBean().getDirectorioBean().getDir_pliego().toString(), getFor_codigo().toString(),
						getReg_codigo().toString(), getGra_codigo().toString(), pue_codigo.trim(), null, // mov_nombrado
						mov_contratado.equals("") ? null : mov_contratado.trim(),
						mov_otr_pob.equals("") ? null : mov_otr_pob.trim(),
						mov_remu_imp.equals("") ? null : mov_remu_imp.trim(), null, // mov_car_soc
						null, // mov_ing_no_di
						null, // mov_aeta
						null, // mov_cafae.trim(),
						mov_otr_inc.equals("") ? null : mov_otr_inc.trim(), getCod_sede().trim(), null, // mov_aguinaldo
																										// ,
						mov_grati.trim(), // mov_grati ,
						mov_observacion.trim(), // mov_observacion
						null // mov_personal
				);

				if (state > 0) {

					img_mensaje.setSrc("/images/grabado.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("Se  registró correctamente.");

				} else {

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("No se registró.");

				}

			}

		}

	}

	/*************** SIN RÉGIMEN LABORAL ************************/

	public void onClick$bt_save_local() {

		int state = 0;
		String flag = "no save";
		String pue_codigo = null;
		String mov_personal = null;

		String mov_remu_imp = null;
		String aeta = null;
		String cafae = null;
		String otros = null;
		
		Label pue_nombre = null;
		String mov_observacion = null;
		Image img_mensaje = null;

		for (int i = 0; i < gd_form_defense_local.getRows().getChildren().size(); i++) {
			flag = "save";

			pue_codigo = null;
			mov_personal = null;

			mov_remu_imp = null;
			aeta = null;
			cafae = null;
			otros = null;
			
			
			pue_nombre = null;
			mov_observacion = null;

			img_mensaje = null;

			for (int j = 0; j < gd_form_defense_local.getRows().getChildren().get(i).getChildren().size(); j++) {
				Object o = gd_form_defense_local.getRows().getChildren().get(i).getChildren().get(j);

				switch (j) {
				case 0: // código puesto
					pue_codigo = ((Label) o).getValue().toString();
					break;

				case 1: // código puesto

					pue_nombre = new Label();
					pue_nombre = ((Label) o);
					
				
					
					break;

				case 2: // contratados

					mov_personal = ((Textbox) o).getValue().toString();

					
					break;
				case 3: // remuneración

					mov_remu_imp = ((Textbox) o).getValue().toString();
					
					
					
					break;
					
	
				case 4: // aeta

					aeta = ((Textbox) o).getValue().toString();
					break;
					
				case 5: // cafae

					cafae = ((Textbox) o).getValue().toString();
					break;	
					
					
				case 6: // otros

					otros = ((Textbox) o).getValue().toString();
					break;
					
				case 7: // otros

					mov_observacion = ((Textbox) o).getValue().toString();
					break;	
					

				case 9: // otros

					img_mensaje = ((Image) o);

					break;

				}
			}

			if (mov_personal.trim().equals("")) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Si no existe ninguna persona con el cargo " + pue_nombre.getValue()
						+ ".Por favor, elimine el cargo para que no sea considerado para el siguiente mes.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_personal.trim().length() > 0 && !esNumero(mov_personal.trim())) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("El valor ingresado no es númerico.");
				msg(img_mensaje, pue_codigo);
				continue;

			}

			if (mov_remu_imp.trim().equals("")) {

				flag = "no save";
				img_mensaje.setSrc("/images/error.jpg");
				img_mensaje.setStyle("cursor:help");
				img_mensaje.setTooltiptext("Ingrese la tasa de la población ocupada.");
				msg(img_mensaje, pue_codigo);
				continue;
			}

			if (mov_remu_imp.trim().length() > 0) {
				if (!esNumero(mov_remu_imp.trim())) {

					flag = "no save";

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no es númerico.");
					msg(img_mensaje, pue_codigo);

					continue;
				}
			}
			

			if (aeta.trim().length() > 0) {
				if (!esNumero(aeta.trim())) {

					flag = "no save";

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no es númerico.");
					msg(img_mensaje, pue_codigo);

					continue;
				}
			}
			

			if (cafae.trim().length() > 0) {
				if (!esNumero(cafae.trim())) {

					flag = "no save";

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no es númerico.");
					msg(img_mensaje, pue_codigo);

					continue;
				}
			}
			
			if (otros.trim().length() > 0) {
				if (!esNumero(otros.trim())) {
					flag = "no save";
					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("El valor ingresado no es númerico.");
					msg(img_mensaje, pue_codigo);

					continue;
				}
			}
			
			
			
			
			
			

			if (flag.equals("save")) {

				state = getMovimientoDao().doMovimientoUpdate(getParametros().getAnio(), getParametros().getMes(),
						getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
						getGra_codigo(), pue_codigo, null, // mov_nombrado
						null, // mov_contratado
						null, // mov_otr_pob
						mov_remu_imp.equals("") ? null : mov_remu_imp.trim(), // mov_remu_imp
						null, // mov_car_soc
						null, // mov_ing_no_di
						aeta.equals("") ? null :  aeta.trim(), // mov_aeta
						cafae.equals("") ? null :  cafae.trim(), // mov_cafae
						otros.equals("") ? null :  otros.trim(), // mov_otr_inc
						getCod_sede().trim(), // cod_sede
						null, // mov_aguinaldo
						null, // mov_grati
						mov_observacion, // mov_observacion
						mov_personal // mov_personal
				);

				if (state > 0) {

					img_mensaje.setSrc("/images/grabado.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("Se registró");
					msg(img_mensaje, pue_codigo);

				} else {

					img_mensaje.setSrc("/images/error.jpg");
					img_mensaje.setStyle("cursor:help");
					img_mensaje.setTooltiptext("Se no registró");

					msg(img_mensaje, pue_codigo);

				}

			}

		}

	}

	private void msg(Object img_mensaje, String pue_cod) {

		if (pue_cod.trim().equals("999")) {
			((Image) img_mensaje).setSrc(null);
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

	/**
	 * 
	 * Lista la grilla según el tipo de regimen
	 * 
	 * @param listMovement
	 */

	private void doListModelList(List<MovimientoBean> listMovement) {

		// getChildren().clear();

		if (getReg_codigo().trim().equals("01")) {

			gd_form_defense.setModel(new ListModelList(listMovement));
			gd_form_defense.setRowRenderer(new MovimientoModeloItemRendererPublic(this, getParametros(), getUserBean(),
					getFor_codigo(), getReg_codigo(), getGra_codigo(), getCod_sede()));

		} else if (getReg_codigo().trim().equals("02")) {

			gd_form_defense_private.setModel(new ListModelList(listMovement));
			gd_form_defense_private.setRowRenderer(new MovimientoModeloItemRenderer_private(this, getParametros(),
					getUserBean(), getFor_codigo(), getReg_codigo(), getGra_codigo(), getCod_sede()));

		} else if (getReg_codigo().trim().equals("03")) {

			gd_form_defense_specialRaces.setModel(new ListModelList(listMovement));
			gd_form_defense_specialRaces.setRowRenderer(new MovimientoModeloItemRendererSpecials(this, getParametros(),
					getUserBean(), getFor_codigo(), getReg_codigo(), getGra_codigo(), getCod_sede()));

		} else if (getReg_codigo().trim().equals("04")) {

			gd_form_defense_armedForce.setModel(new ListModelList(listMovement));
			gd_form_defense_armedForce.setRowRenderer(new MovimientoModeloItemRendererArmed(this, getParametros(),
					getUserBean(), getFor_codigo(), getReg_codigo(), getGra_codigo(), getCod_sede()));

		} else if (getReg_codigo().trim().equals("05")) {

			gd_form_defense_cas.setModel(new ListModelList(listMovement));
			gd_form_defense_cas.setRowRenderer(new MovimientoModeloItemRendererCas(this, getParametros(), getUserBean(),
					getFor_codigo(), getReg_codigo(), getGra_codigo(), getCod_sede()));

		} else if (getReg_codigo().trim().equals("06")) {

			// otro sin régimen laboral
			

			gd_form_defense_local.setModel(new ListModelList(listMovement));
			gd_form_defense_local.setRowRenderer(new MovimientoModeloItemRendererLocal(this, getParametros(),
					getUserBean(), getFor_codigo(), getReg_codigo(), getGra_codigo(), getCod_sede()));

		} else if (getReg_codigo().trim().equals("07")) {

			gd_form_service_locators.setModel(new ListModelList(listMovement));
			gd_form_service_locators.setRowRenderer(new MovimientoModeloItemRendererService(this, getParametros(),
					getUserBean(), getFor_codigo(), getReg_codigo(), getGra_codigo(), getCod_sede()));

		}

	}

	public void onDoubleClicked(Event event) throws Exception {

		vna = null;

		if ((getReg_codigo().trim().equals("06") || getReg_codigo().trim().equals("05")
				|| getReg_codigo().trim().equals("07")) && getGra_codigo().trim().equals("01")

		) {

			HashMap map = new HashMap();
			map.put("parameter", getParametros());
			map.put("user", getUserBean());
			map.put("for_code", getFor_codigo());
			map.put("reg_code", getReg_codigo());
			map.put("gra_code", getGra_codigo());
			map.put("cod_sede", getCod_sede());
			map.put("infoCtrl", this);

			if (vna == null || vna.equals(null)) {

				vna = (Window) Executions.createComponents("/apps/form/addOther.zul", null, map);
				vna.doModal();

			} else {

				vna.onClose();
			}

		}

	}

	/**
	 * métodos públicos
	 * 
	 * @param degreeBean
	 * @param employmentBean
	 */

	public void doAddRow(MgradoBean degreeBean, MpuestoBean employmentBean) {

		int state = getMovimientoDao().doMovimientoInsert(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
				degreeBean.getGra_codigo(), employmentBean.getPue_codigo(), getCod_sede());

		if (state > 0) {

			doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
					getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
					getGra_codigo(), getCod_sede());

		}

	}

	public void doDeleteRow(MgradoBean degreeBean, MpuestoBean employmentBean) {

		int state = getMovimientoDao().doMovimientoDelete(getParametros().getAnio(), getParametros().getMes(),
				getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
				degreeBean.getGra_codigo(), employmentBean.getPue_codigo(), getCod_sede());

		if (state > 0) {

			doMovimientoList(getParametros().getAnio(), getParametros().getMes(),
					getUserBean().getDirectorioBean().getDir_pliego(), getFor_codigo(), getReg_codigo(),
					getGra_codigo(), getCod_sede());

		}

	}

	/***
	 * GETTER SETTER
	 * 
	 * @return
	 */

	public List<MovimientoBean> getListMovimiento_ls() {
		return listMovimiento_ls;
	}

	public void setListMovimiento_ls(List<MovimientoBean> listMovimiento_ls) {
		this.listMovimiento_ls = listMovimiento_ls;
	}

	public Parametros getParametros() {
		if (parametros == null) {
			parametros = new Parametros();
			setPanelBean(panelBean);

		}
		return parametros;
	}

	public void setParametros(Parametros parametros) {
		this.parametros = parametros;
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

	public MovimientoBean getMovimientoBean() {
		return movimientoBean;
	}

	public void setMovimientoBean(MovimientoBean movimientoBean) {
		this.movimientoBean = movimientoBean;
	}

	public FormatoBean getFormatoBean() {
		return formatoBean;
	}

	public void setFormatoBean(FormatoBean formatoBean) {
		this.formatoBean = formatoBean;
	}

	public UserBean getUserBean() {
		return userBean;
	}

	public void setUserBean(UserBean userBean) {
		this.userBean = userBean;
	}

	public UsuDirBean getUsuDirBean() {
		return usuDirBean;
	}

	public void setUsuDirBean(UsuDirBean usuDirBean) {
		this.usuDirBean = usuDirBean;
	}

	public String getReg_codigo() {
		return reg_codigo;
	}

	public void setReg_codigo(String reg_codigo) {
		this.reg_codigo = reg_codigo;
	}

	public PanelDao getPanelDao() {

		if (panelDao == null) {
			panelDao = new PanelDao();
			setPanelBean(panelBean);
		}

		return panelDao;
	}

	public void setPanelDao(PanelDao panelDao) {
		this.panelDao = panelDao;
	}

	public PanelBean getPanelBean() {
		return panelBean;
	}

	public void setPanelBean(PanelBean panelBean) {
		this.panelBean = panelBean;
	}

	public DirectorioBean getDirectorioBean() {
		return directorioBean;
	}

	public void setDirectorioBean(DirectorioBean directorioBean) {
		this.directorioBean = directorioBean;
	}

	public String getFor_codigo() {
		return for_codigo;
	}

	public void setFor_codigo(String for_codigo) {
		this.for_codigo = for_codigo;
	}

	public String getGra_codigo() {
		return gra_codigo;
	}

	public void setGra_codigo(String gra_codigo) {
		this.gra_codigo = gra_codigo;
	}

	public List<MovimientoBean> getListMovimiento_rp() {
		return listMovimiento_rp;
	}

	public void setListMovimiento_rp(List<MovimientoBean> listMovimiento_rp) {
		this.listMovimiento_rp = listMovimiento_rp;
	}

	public List<MovimientoBean> getListMovimiento_rpd() {
		return listMovimiento_rpd;
	}

	public void setListMovimiento_rpd(List<MovimientoBean> listMovimiento_rpd) {
		this.listMovimiento_rpd = listMovimiento_rpd;
	}

	public List<MovimientoBean> getListMovimiento_re() {
		return listMovimiento_re;
	}

	public void setListMovimiento_re(List<MovimientoBean> listMovimiento_re) {
		this.listMovimiento_re = listMovimiento_re;
	}

	public List<MovimientoBean> getListMovimiento_fa() {
		return listMovimiento_fa;
	}

	public void setListMovimiento_fa(List<MovimientoBean> listMovimiento_fa) {
		this.listMovimiento_fa = listMovimiento_fa;
	}

	public List<MovimientoBean> getListMovimiento_ca() {
		return listMovimiento_ca;
	}

	public void setListMovimiento_ca(List<MovimientoBean> listMovimiento_ca) {
		this.listMovimiento_ca = listMovimiento_ca;
	}

	public List<MovimientoBean> getListMovimiento_lc() {
		return listMovimiento_lc;
	}

	public void setListMovimiento_lc(List<MovimientoBean> listMovimiento_lc) {
		this.listMovimiento_lc = listMovimiento_lc;
	}

	public String getCod_sede() {
		return cod_sede;
	}

	public void setCod_sede(String cod_sede) {
		this.cod_sede = cod_sede;
	}

}
