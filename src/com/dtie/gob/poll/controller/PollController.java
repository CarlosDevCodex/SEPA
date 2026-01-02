package com.dtie.gob.poll.controller;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.zkoss.lang.Strings;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.Include;
import org.zkoss.zul.Label;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Toolbar;
import org.zkoss.zul.Window;
import com.inei.gob.model.CargoBean;
import com.inei.gob.model.DepartmentBean;
import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.DistrictBean;
import com.inei.gob.model.EntidadBean;
import com.inei.gob.model.FormatoBean;
import com.inei.gob.model.OficinaBean;
import com.inei.gob.model.OrgnismoBean;
import com.inei.gob.model.PanelBean;
import com.inei.gob.model.Parametros;
import com.inei.gob.model.ProvinceBean;
import com.inei.gob.model.SectorBean;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.UsuDirBean;
import com.inei.gob.model.dao.CargoDao;
import com.inei.gob.model.dao.DepartmentDao;
import com.inei.gob.model.dao.DireResp;
import com.inei.gob.model.dao.DirectorioDao;
import com.inei.gob.model.dao.DistrictDao;
import com.inei.gob.model.dao.EntidadDao;
import com.inei.gob.model.dao.FormatoDao;
import com.inei.gob.model.dao.OficinaDao;
import com.inei.gob.model.dao.OganismoDao;
import com.inei.gob.model.dao.PanelDao;
import com.inei.gob.model.dao.ProvinceDao;
import com.inei.gob.model.dao.SectorDao;
import com.inei.gob.model.dao.UsuDirDao;
import com.inei.gob.model.util.Fecha;

@SuppressWarnings("rawtypes")
public class PollController extends GenericForwardComposer implements Serializable {

	/*
	 * /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unused")
	private Window wdw_poll;
	private UserBean userBean;
	private Label lbl_year;
	private Label lbl_nameMonth;
	private Label lbl_day;
	private DepartmentDao departmentDao = null;
	private DepartmentBean departmentBean = null;
	private List<DepartmentBean> departamentList = null;
	private ProvinceBean provinceBean = null;
	private ProvinceDao provinceDao = null;
	private List<ProvinceBean> provinceList = null;
	private DistrictBean districtBean = null;
	private DistrictDao districtDao = null;
	private List<DistrictBean> districtList = null;
	private Listbox lb_department;
	private Listbox lb_province;
	private Listbox lb_district;
	private Listbox lb_organization;
	private Listbox lb_sec;
	private Textbox tb_pli;
	private Textbox tb_address;
	private Textbox tb_phone;
	private Textbox tb_email;
	private Textbox tx_name_responsible;
	private Textbox tx_phone_responsible;
	private Textbox tx_mail_responsible;
	private Textbox tb_date_responsible;

	/**
	 * 
	 * 
	 */

	private SectorDao sectorDao;
	private List<SectorBean> sectorList = null;
	private SectorBean sectorBean;

	/*
	 * Entidad
	 */

	private List<EntidadBean> entidadList;
	private EntidadDao entidadDao;
	private EntidadBean entidadBean;

	/*
	 * include
	 */

	private Include window_child;

	/*
	 * FORMATO
	 * 
	 */

	private FormatoDao formatoDao;
	private FormatoBean formatoBean;

	/**
	 * 
	 * 
	 */

	private Button bn_save;

	/**
	 * CARGO
	 */

	private Button bn_add_position;
	private Listbox lb_position;
	private CargoBean cargoBean;
	private CargoDao cargoDao;
	private List<CargoBean> cargoList;

	/**
	 * OFFICINA QUE PERTENCE
	 * 
	 */

	private Button bn_add_office;
	private Listbox lb_office;
	private OficinaDao oficinaDao;
	private OficinaBean oficinaBean;
	private List<OficinaBean> oficinaList;
	private DirectorioDao directorioDao;
	private DirectorioBean directorioBean;

	/**
	 * Permission
	 * 
	 */

	private PanelDao panelDao;
	private PanelBean panelBean;

	private boolean permission;

	/***/

	private Parametros parametros;

	/**
	 * usuDirDao
	 * 
	 */

	private UsuDirBean usuDirBean;
	private UsuDirDao usuDirDao;

	/*
	 * organizacion
	 * 
	 */

	private OrgnismoBean orgnismoBean;
	private OganismoDao oganismoDao;
	private List<OrgnismoBean> listOrganizationBean;

	/*
	 * toolbar
	 * 
	 */

	private Toolbar tl_menu_parameters;
	private Toolbar tl_menu_exit;

	/**
	 * 
	 * 
	 */

	private String state = "show";

	/**
	 * 
	 * estado TBL_DIR_RES
	 * 
	 */

	private Listbox lb_sede;
	/**/
	private DireResp direResp;

	public PollController() {

		if (Sessions.getCurrent().getAttribute("session") == null)
			Executions.sendRedirect("/index.zul");
	}

	public void onCreate$wdw_poll() {

		setUserBean(null);
		setUserBean((UserBean) Sessions.getCurrent().getAttribute("session"));

		HashMap map = new HashMap();
		if (getState().equals("show"))
			doShowParameters(map);

		doDepartmentList(); // departamento
		doOrganization(); 
		// organización

		/* datos del responsable */

		doPoditionList();
		doOfficeList();

		lb_sede.setSelectedIndex(0);

		doDisabled();

		/* datos del responsable */

		// doConstraint(tb_email);
		// doConstraint(tx_mail_responsible);

	}

	public void onSelect$lb_sede() {

		switch (lb_sede.getSelectedIndex()) {
		case -1:
		case -0:

			Messagebox.show("Seleccione la sede", "Aviso", Messagebox.OK, Messagebox.INFORMATION);
			window_child.setSrc(null);
			break;

		case 1:

			doShowForm();

			break;

		case 2:

			doShowForm();

			break;

		}

	}

	public void onClick$tl_menu_parameters() {

		setState("show_");

		HashMap map = new HashMap();
		map.put("dir_pliego", getDirectorioBean().getDir_organizacion());
		map.put("parameters", getParametros());

		window_child.setSrc(null);
		lb_sede.setSelectedIndex(0);

		doShowParameters(map);

	}

	private void doShowParameters(HashMap map) {

		doConstraintDisable(tx_mail_responsible);
		doConstraintDisable(tx_phone_responsible);
		doConstraintDisable(tx_mail_responsible);

		map.put("state", getState());
		map.put("infoCtrl", this);

		Window vna = (Window) Executions.createComponents("/apps/parameters.zul", null, map);
		vna.doModal();

	}

	public void doShowDirectory(Parametros parametros) {

		getParametros().setAnio(parametros.getAnio());
		getParametros().setMes(parametros.getMes());
		doShowDirectory(getUserBean().getDirectorioBean().getDir_pliego(), getParametros());

		int flag = getDireResp().doExistDirResp(parametros.getAnio(), parametros.getMes(),
				getUserBean().getDirectorioBean().getDir_pliego());
		if (flag > 0) {

			lb_sede.setDisabled(false);

		} else {

			lb_sede.setDisabled(true);
		}

	}

	private void doShowDirectory(String dir_pliego, Parametros parametros) {

		setDirectorioBean(getDirectorioDao().doShowDirectory(dir_pliego, parametros.getAnio(), parametros.getMes()));

		if (getDirectorioBean() != null) {

			if (getDirectorioBean().getDirResBean().getDir_res_dia() != null)
				lbl_day.setValue(getDirectorioBean().getDirResBean().getDir_res_dia());
			else
				lbl_day.setValue(new Fecha().getDay());

			lbl_year.setValue(parametros.getAnio());
			lbl_nameMonth.setValue(new Fecha().getNomMes(Integer.valueOf(parametros.getMes())));

			doOrganizationSelect(
					getDirectorioBean().getFormatoBean().getSectorBean().getOrgnismoBean().getOrg_codigo());

			tb_address.setValue(getDirectorioBean().getDir_direccion());

			doSectorList(getDirectorioBean().getFormatoBean().getSectorBean().getOrgnismoBean().getOrg_codigo());
			doSectorSelect(getDirectorioBean().getFormatoBean().getSectorBean().getSec_codigo());

			if (getDirectorioBean().getDir_telefono() != null)
				tb_phone.setValue(getDirectorioBean().getDir_telefono());

			if (getDirectorioBean().getDir_correo() != null)
				tb_email.setValue(getDirectorioBean().getDir_correo());

			if (getDirectorioBean().getDir_organizacion() != null)
				tb_pli.setValue(getDirectorioBean().getDir_organizacion());

			/*** seleccionar departamento ***/

			if (getDirectorioBean().getDistrictBean().getProvinceBean().getDepartmentBean().getDpto_codigo() != null)
				doDepartmentSelect(
						getDirectorioBean().getDistrictBean().getProvinceBean().getDepartmentBean().getDpto_codigo());
			else
				doDepartmentSelect("");

			/************ provincia **********************/
			if (getDirectorioBean().getDistrictBean().getProvinceBean().getDepartmentBean().getDpto_codigo() != null) {
				doProvinceList(
						getDirectorioBean().getDistrictBean().getProvinceBean().getDepartmentBean().getDpto_codigo());
				doProvinceSelect(getDirectorioBean().getDistrictBean().getProvinceBean().getProv_codigo());
			} else {

				doProvinceList("");
				doProvinceSelect("");
			}

			/********************** distrito ********************************/

			if (getDirectorioBean().getDistrictBean().getProvinceBean().getProv_codigo() != null) {
				doDistrictList(
						getDirectorioBean().getDistrictBean().getProvinceBean().getDepartmentBean().getDpto_codigo(),
						getDirectorioBean().getDistrictBean().getProvinceBean().getProv_codigo());
				doDistrictSelect(getDirectorioBean().getDistrictBean().getDist_codigo());

			} else {

				doDistrictList("", "");
				doDistrictSelect("");
			}

			tb_date_responsible
					.setValue(lbl_day.getValue().trim() + "/" + parametros.getMes() + "/" + parametros.getAnio());

			/************** RESPONSABLE ******************/

			if (getDirectorioBean().getDirResBean().getDir_res_nombre() != null)
				tx_name_responsible.setValue(getDirectorioBean().getDirResBean().getDir_res_nombre());
			else
				doNoEmpty(tx_name_responsible, "Ingrese el nombre del responsable.");

			if (getDirectorioBean().getDirResBean().getCargoBean().getCar_codigo() != null)
				doPoditionSelect(getDirectorioBean().getDirResBean().getCargoBean().getCar_codigo());
			else
				doPoditionSelect("");

			if (getDirectorioBean().getDirResBean().getOficinaBean().getOfi_codigo() != null)
				doOfficeSelect(getDirectorioBean().getDirResBean().getOficinaBean().getOfi_codigo());
			else
				doOfficeSelect("");

			if (getDirectorioBean().getDirResBean().getDir_res_telefono() != null)
				tx_phone_responsible.setValue(getDirectorioBean().getDirResBean().getDir_res_telefono());
			else
				doNoEmpty(tx_phone_responsible, "Ingrese el número teléfono.");

			if (getDirectorioBean().getDirResBean().getDir_res_correo() != null)
				tx_mail_responsible.setValue(getDirectorioBean().getDirResBean().getDir_res_correo());
			else
				doConstraint(tx_mail_responsible);

			/**************************************************/

			if (getDirectorioBean().getDirResBean().getDir_res_dia() != null) {

				switch (lb_sede.getSelectedIndex()) {
				case -1:
				case -0:

					window_child.setSrc(null);
					break;

				case 1:

					doShowForm();

					break;

				case 2:

					doShowForm();

					break;

				}

			} else {
				window_child.setSrc(null);
			}

		}

	}

	public void doShowForm() {

		window_child.setSrc(null);
		HashMap map = new HashMap();

		map.put("cod_sede", lb_sede.getSelectedItem().getValue().toString());
		map.put("for_codigo", getDirectorioBean().getFormatoBean().getFor_codigo());
		map.put("parametros", getParametros());
		map.put("infoCtrl", this);

		if (getDirectorioBean().getFormatoBean().getFor_codigo().trim().equals("007")) {

			
			
			window_child.setSrc("/apps/form/formDefense.zul");
			window_child.setDynamicProperty("data", map);

		} else if (getDirectorioBean().getFormatoBean().getFor_codigo().trim().equals("002")) {

			window_child.setSrc("/apps/form/formInside.zul");
			window_child.setDynamicProperty("data", map);

		} else if (getDirectorioBean().getFormatoBean().getFor_codigo().trim().equals("003")) {

			window_child.setSrc("/apps/form/formPowerAttorney.zul");
			window_child.setDynamicProperty("data", map);

		} else if (getDirectorioBean().getFormatoBean().getFor_codigo().trim().equals("004")) {

			window_child.setSrc("/apps/form/formExternalRelationShips.zul");
			window_child.setDynamicProperty("data", map);

		} else if (getDirectorioBean().getFormatoBean().getFor_codigo().trim().equals("005")) {

			 
			
			window_child.setSrc("/apps/form/formEducation.zul");
			window_child.setDynamicProperty("data", map);

		} else if (getDirectorioBean().getFormatoBean().getFor_codigo().trim().equals("006")) {

			window_child.setSrc("/apps/form/formHealth.zul");
			window_child.setDynamicProperty("data", map);

		}

	}

	private void doDirectoryInsert(

	String dir_pliego, String dir_organizacion, String dir_direccion, String dir_telefono, String dir_correo,
			String dep_codigo, String pro_codigo, String dis_codigo, String dir_res_anio, String dir_res_mes,
			String dir_res_nombre, String dir_res_telefono, String dir_res_correo, String ofi_codigo, String car_codigo

	) {

		String message = null;
		message = getDirectorioDao().doDirectorioInsertar(dir_pliego, dir_organizacion, dir_direccion, dir_telefono,
				dir_correo, dep_codigo, pro_codigo, dis_codigo, dir_res_anio, dir_res_mes, dir_res_nombre,
				dir_res_telefono, dir_res_correo, ofi_codigo, car_codigo);

		if (Strings.isBlank(message))
			Messagebox.show("Verifique haber ingresado todos los campos obligatorios (*)", "Aviso", Messagebox.OK,
					Messagebox.ERROR);
		else {
			Messagebox.show("Se ha grabado correctamente la entidad " + message, "Aviso", Messagebox.OK,
					Messagebox.INFORMATION);

			lb_sede.setDisabled(false);

		}

	}

	public void onClick$bn_save() {

		if (doValidateDirectory() && doValidateResponsible())
			doDirectoryInsert(getUserBean().getDirectorioBean().getDir_pliego(), tb_pli.getValue().trim(),
					tb_address.getValue().trim(), tb_phone.getValue().trim(), tb_email.getValue().trim(),
					((DepartmentBean) lb_department.getSelectedItem().getAttribute("data")).getDpto_codigo(),
					((ProvinceBean) lb_province.getSelectedItem().getAttribute("data")).getProv_codigo(),
					((DistrictBean) lb_district.getSelectedItem().getAttribute("data")).getDist_codigo(),
					getParametros().getAnio(), getParametros().getMes(), tx_name_responsible.getValue().trim(),
					tx_phone_responsible.getValue().trim(), tx_mail_responsible.getValue().trim(),
					getOficinaBean().getOfi_codigo(), getCargoBean().getCar_codigo());

	}

	/**
	 * OFICINA DEL RESPONSABLE
	 */

	public void doOfficeList() {

		setOficinaList(getOficinaDao().doOfficeList("1"));
		lb_office.setModel(new ListModelList(getOficinaList()));
		lb_office.setItemRenderer(new oficinaItemRendererList());
		doOfficeSelect("");

	}

	public void onSelect$lb_office() {

		setOficinaBean((OficinaBean) lb_office.getSelectedItem().getAttribute("data"));

	}

	private void doOfficeSelect(String ofi_codigo) {

		int i = 0;
		for (OficinaBean oficina : getOficinaList()) {
			setOficinaBean((OficinaBean) oficina);
			if (getOficinaBean().getOfi_codigo()
					.compareTo(ofi_codigo.trim().equals("") ? "000" : ofi_codigo.trim()) == 0) {
				lb_office.setSelectedIndex(i);
				break;
			}
			i++;
		}
	}

	/**
	 * CARGO DEL RESPONSABLE
	 */

	public void doPoditionList() {

		setCargoList(getCargoDao().doResponsibleAssignmentList("1"));
		lb_position.setModel(new ListModelList(getCargoList()));
		lb_position.setItemRenderer(new cargoItemRendererList());
		doPoditionSelect("");

	}

	public void onSelect$lb_position() {

		setCargoBean((CargoBean) lb_position.getSelectedItem().getAttribute("data"));

	}

	private void doPoditionSelect(String car_codigo) {

		int i = 0;
		for (CargoBean cargo : getCargoList()) {
			setCargoBean((CargoBean) cargo);
			if (getCargoBean().getCar_codigo()
					.compareTo(car_codigo.trim().equals("") ? "000" : car_codigo.trim()) == 0) {
				lb_position.setSelectedIndex(i);

				break;

			}

			i++;

		}

	}

	public void onClick$bn_add_position() {

		HashMap map = new HashMap();
		map.put("infoCtrl", this);

		Window win = null;

		if (win == null) {

			win = (Window) Executions.createComponents("/apps/form/responsibleAssignment.zul", null, map);
			win.doModal();
		}

	}

	public void onClick$bn_add_office() {

		HashMap map = new HashMap();
		map.put("infoCtrl", this);

		Window win = null;

		if (win == null) {

			win = (Window) Executions.createComponents("/apps/form/officework.zul", null, map);
			win.doModal();
		}

	}

	/*
	 * INICIO ORGANIZACIÓN -----------------------------------------
	 */

	private void doOrganization() {

		setListOrganizationBean(getOganismoDao().doOganizacionList("1"));
		lb_organization.setModel(new ListModelList(getListOrganizationBean()));
		lb_organization.setItemRenderer(new organizationItemRendererList());

	}

	private void doOrganizationSelect(String org_codigo) {
		int i = 0;
		for (OrgnismoBean organismo : getListOrganizationBean()) {
			if (organismo.getOrg_codigo().compareTo(org_codigo.trim().length() == 0 ? "000" : org_codigo) == 0) {
				lb_organization.setSelectedIndex(i);
				break;
			}
			i++;
		}
	}

	public void onSelect$lb_organization() {

		switch (lb_organization.getSelectedIndex()) {
		case -1:
		case 0:
			break;
		default:
			setOrgnismoBean((OrgnismoBean) lb_organization.getSelectedItem().getAttribute("data"));
			doSectorList(getOrgnismoBean().getOrg_codigo());

			doSectorSelect(""); // SELECCIONAR SECTOR
			break;
		}

	}

	/*
	 * ----------------------- FIN DE LA ORGANIZACIÓN
	 * --------------------------------------
	 */

	/******************* SECTOR ******************/

	public void onSelect$lb_sec() {

		switch (lb_sec.getSelectedIndex()) {
		case -1:
		case 0:

			break;
		default:

			setOrgnismoBean((OrgnismoBean) lb_organization.getSelectedItem().getAttribute("data"));
			setSectorBean((SectorBean) lb_sec.getSelectedItem().getAttribute("data"));
			break;
		}

	}

	private void doSectorList(String org_codigo) {

		sectorList = new ArrayList<SectorBean>();
		sectorList = getSectorDao().doSectortList(org_codigo);
		lb_sec.setModel(new ListModelList(sectorList));
		lb_sec.setItemRenderer(new SectorItemRenderer());

	}

	private void doSectorSelect(String index) {

		int i = 0;

		for (SectorBean sector : sectorList) {

			setSectorBean(sector);

			if (getSectorBean().getSec_codigo().compareTo(index.equals("") || index == null ? "000" : index) == 0) {
				lb_sec.setSelectedIndex(i);

				break;
			}

			i++;
		}
	}

	/*************** FIN DE SECTOR ****************/

	private boolean doValidateDirectory() {

		boolean state = false;

		/*
		 * tb_email.setConstraint(
		 * "/(.+@.+\\.[a-zA-Z]+)?/: Ingresar el Correo Electrónico.");
		 * 
		 * 
		 * if(tb_email.getValue().trim().length()<=6){
		 * 
		 * 
		 * Messagebox.show("Ingrese el correo electrónico", "Aviso",
		 * Messagebox.OK, Messagebox.EXCLAMATION); return false;
		 * 
		 * }
		 */

		if (tb_phone.getValue().trim().length() < 7) {

			Messagebox.show("Ingrese el número teléfono.", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
			return false;

		}

		switch (lb_department.getSelectedIndex()) {
		case -1:
		case 0:

			Messagebox.show("Seleccione el departamento", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

			state = false;

			break;

		default:

			switch (lb_province.getSelectedIndex()) {
			case -1:
			case 0:

				Messagebox.show("Seleccione la provincia", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				state = false;

				break;
			default:

				switch (lb_district.getSelectedIndex()) {
				case -1:
				case 0:

					Messagebox.show("Seleccione el distrito", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

					state = false;

					break;
				default:

					state = true;

					break;

				}

			}

		}
		return state;

	}

	private boolean doValidateResponsible() {

		boolean state = false;
		tx_mail_responsible.setConstraint("/(.+@.+\\.[a-zA-Z]+)?/: Ingresar el Correo Electrónico.");

		if (tx_phone_responsible.getValue().trim().length() < 7) {

			Messagebox.show("Ingrese el número teléfono.", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
			return false;

		}

		if (tx_mail_responsible.getValue().trim().length() <= 6) {

			Messagebox.show("Ingrese el correo eletrónico", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
			return false;
		}

		switch (lb_position.getSelectedIndex()) {
		case -1:
		case 0:

			Messagebox.show("Seleccione el cargo", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

			state = false;

			break;

		default:

			switch (lb_office.getSelectedIndex()) {
			case -1:
			case 0:

				Messagebox.show("Seleccione la oficina que pertence", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);
				state = false;
				break;
			default:
				state = true;
				break;

			}

		}

		return state;
	}

	@SuppressWarnings("unchecked")
	private void doDistrictList(String dpto_codigo, String prov_codigo) {

		districtList = new ArrayList<DistrictBean>();
		districtList = getDistrictDao().doDistrictList(dpto_codigo, prov_codigo);

		lb_district.setModel(new ListModelList(districtList));
		lb_district.setItemRenderer(new DistrictItemRenderer());

	}

	private void doDistrictSelect(String index) {

		int i = 0;

		for (DistrictBean distinct : districtList) {

			setDistrictBean(distinct);

			if (getDistrictBean().getDist_codigo().toString()
					.compareTo(index.equals("") || index == null ? "00" : index) == 0) {
				lb_district.setSelectedIndex(i);
				break;
			}

			i++;
		}
	}

	/**** provicia ***/

	public void onSelect$lb_province() {

		lb_district.getItems().clear();

		setProvinceBean(((ProvinceBean) lb_province.getSelectedItem().getAttribute("data")));
		doDistrictList(getProvinceBean().getDepartmentBean().getDpto_codigo(), getProvinceBean().getProv_codigo());
		doDistrictSelect("");
	}

	private void doProvinceList(String depart_codigo) {

		provinceList = new ArrayList<ProvinceBean>();
		provinceList = getProvinceDao().doProvinceList(depart_codigo);

		lb_province.setModel(new ListModelList(provinceList));
		lb_province.setItemRenderer(new ProvinceItemRenderer());

	}

	private void doProvinceSelect(String index) {

		int i = 0;

		for (ProvinceBean provin : provinceList) {

			setProvinceBean(provin);

			if (getProvinceBean().getProv_codigo().compareTo(index.equals("") || index == null ? "00" : index) == 0) {
				lb_province.setSelectedIndex(i);
				break;
			}

			i++;
		}
	}

	/************ find e provincia ************/

	public void onSelect$lb_department() {

		lb_province.setDisabled(false);
		lb_province.getItems().clear();
		lb_district.getItems().clear();

		setDepartmentBean(((DepartmentBean) lb_department.getSelectedItem().getAttribute("data")));
		doProvinceList(getDepartmentBean().getDpto_codigo());
		doProvinceSelect("");

		doDistrictList("", "");
		doDistrictSelect("");

	}

	/************ departamento *************************/

	private void doDepartmentList() {

		departamentList = new ArrayList<DepartmentBean>();
		departamentList = getDepartmentDao().doDepartmentList();

		lb_department.setModel(new ListModelList(departamentList));
		lb_department.setItemRenderer(new DepartmentItemRenderer());

		/*
		 * doProvinceSelect(""); doDistrictSelect("");
		 */

	}

	private void doDepartmentSelect(String index) {

		int i = 0;

		for (DepartmentBean depart : departamentList) {

			setDepartmentBean(depart);

			if (getDepartmentBean().getDpto_codigo().compareTo(index.equals("") || index == null ? "00" : index) == 0) {
				lb_department.setSelectedIndex(i);
				break;
			}

			i++;
		}
	}

	public void onClick$tl_menu_exit() {

		Sessions.getCurrent().removeAttribute("session");
		Executions.sendRedirect("/index.zul");

	}

	private void doDisabled() {

		lb_department.setDisabled(false);
		lb_province.setDisabled(false);
		lb_district.setDisabled(false);
		tb_address.setDisabled(false);
		tb_phone.setDisabled(false);
		tb_email.setDisabled(false);

		tx_mail_responsible.setDisabled(false);
		tx_name_responsible.setDisabled(false);
		tx_phone_responsible.setDisabled(false);
		lb_office.setDisabled(false);
		lb_position.setDisabled(false);
		bn_save.setDisabled(false);

	}

	/*
	 * 
	 * VALIDACIÓN
	 * 
	 */

	private void doConstraintDisable(Textbox textbox) {

		textbox.setConstraint("");

	}

	private void doConstraint(Textbox textbox) {

		textbox.setConstraint("");
		textbox.setValue("");
		textbox.setConstraint("/(.+@.+\\.[a-zA-Z]+)?/: Ingresar el Correo Electrónico.");
	}

	private void doNoEmpty(Textbox textbox, String msg) {

		textbox.setConstraint("");
		textbox.setValue("");
		textbox.setConstraint("no empty: " + msg);

	}

	/***
	 * 
	 * 
	 * GETTER AND SETTER
	 * 
	 * @return
	 */

	public EntidadBean getEntidadBean() {

		return entidadBean;
	}

	public void setEntidadBean(EntidadBean entidadBean) {
		this.entidadBean = entidadBean;
	}

	public EntidadDao getEntidadDao() {
		if (entidadDao == null) {
			entidadDao = new EntidadDao();
			setEntidadDao(entidadDao);
		}
		return entidadDao;
	}

	public void setEntidadDao(EntidadDao entidadDao) {
		this.entidadDao = entidadDao;
	}

	public SectorDao getSectorDao() {
		if (sectorDao == null) {

			sectorDao = new SectorDao();
			setSectorDao(sectorDao);
		}
		return sectorDao;
	}

	public void setSectorDao(SectorDao sectorDao) {
		this.sectorDao = sectorDao;
	}

	protected UserBean getUserBean() {
		if (userBean == null) {
			userBean = new UserBean();
			setUserBean(userBean);

		}

		return userBean;
	}

	protected void setUserBean(UserBean userBean) {
		this.userBean = userBean;
	}

	protected DepartmentBean getDepartmentBean() {
		if (departmentBean == null) {

			departmentBean = new DepartmentBean();
			setDepartmentBean(departmentBean);
		}
		return departmentBean;
	}

	protected void setDepartmentBean(DepartmentBean departmentBean) {
		this.departmentBean = departmentBean;
	}

	protected DepartmentDao getDepartmentDao() {
		if (departmentDao == null) {

			departmentDao = new DepartmentDao();
			setDepartmentDao(departmentDao);
		}

		return departmentDao;
	}

	protected void setDepartmentDao(DepartmentDao departmentDao) {
		this.departmentDao = departmentDao;
	}

	protected ProvinceBean getProvinceBean() {
		if (provinceBean == null) {
			provinceBean = new ProvinceBean();
			setProvinceBean(provinceBean);

		}
		return provinceBean;
	}

	protected void setProvinceBean(ProvinceBean provinceBean) {
		this.provinceBean = provinceBean;
	}

	protected ProvinceDao getProvinceDao() {
		if (provinceDao == null) {

			provinceDao = new ProvinceDao();
			setProvinceDao(provinceDao);
		}

		return provinceDao;
	}

	protected void setProvinceDao(ProvinceDao provinceDao) {
		this.provinceDao = provinceDao;
	}

	protected DistrictDao getDistrictDao() {

		if (districtDao == null) {

			districtDao = new DistrictDao();
			setDistrictDao(districtDao);

		}
		return districtDao;
	}

	protected void setDistrictDao(DistrictDao districtDao) {
		this.districtDao = districtDao;
	}

	protected DistrictBean getDistrictBean() {

		if (districtBean == null) {
			districtBean = new DistrictBean();

			setDistrictBean(districtBean);

		}

		return districtBean;
	}

	protected void setDistrictBean(DistrictBean districtBean) {
		this.districtBean = districtBean;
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

	public FormatoDao getFormatoDao() {

		if (formatoDao == null) {

			formatoDao = new FormatoDao();
			setFormatoDao(formatoDao);
		}

		return formatoDao;
	}

	public void setFormatoDao(FormatoDao formatoDao) {
		this.formatoDao = formatoDao;
	}

	public FormatoBean getFormatoBean() {
		return formatoBean;
	}

	public void setFormatoBean(FormatoBean formatoBean) {
		this.formatoBean = formatoBean;
	}

	public List<CargoBean> getCargoList() {
		return cargoList;
	}

	public void setCargoList(List<CargoBean> cargoList) {
		this.cargoList = cargoList;
	}

	public CargoDao getCargoDao() {
		if (cargoDao == null) {
			cargoDao = new CargoDao();
			setCargoDao(cargoDao);
		}
		return cargoDao;
	}

	public void setCargoDao(CargoDao cargoDao) {
		this.cargoDao = cargoDao;
	}

	public OficinaDao getOficinaDao() {
		if (oficinaDao == null) {
			oficinaDao = new OficinaDao();
			setOficinaDao(oficinaDao);
		}
		return oficinaDao;
	}

	public void setOficinaDao(OficinaDao oficinaDao) {
		this.oficinaDao = oficinaDao;
	}

	public OficinaBean getOficinaBean() {
		return oficinaBean;
	}

	public void setOficinaBean(OficinaBean oficinaBean) {
		this.oficinaBean = oficinaBean;
	}

	public List<OficinaBean> getOficinaList() {
		return oficinaList;
	}

	public void setOficinaList(List<OficinaBean> oficinaList) {
		this.oficinaList = oficinaList;
	}

	public DirectorioDao getDirectorioDao() {

		if (directorioDao == null) {
			directorioDao = new DirectorioDao();
			setDirectorioDao(directorioDao);
		}

		return directorioDao;
	}

	public void setDirectorioDao(DirectorioDao directorioDao) {
		this.directorioDao = directorioDao;
	}

	public DirectorioBean getDirectorioBean() {
		return directorioBean;
	}

	public void setDirectorioBean(DirectorioBean directorioBean) {
		this.directorioBean = directorioBean;
	}

	public CargoBean getCargoBean() {
		return cargoBean;
	}

	public void setCargoBean(CargoBean cargoBean) {
		this.cargoBean = cargoBean;
	}

	public PanelDao getPanelDao() {
		if (panelDao == null) {
			panelDao = new PanelDao();
			setPanelDao(panelDao);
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

	public boolean isPermission() {
		return permission;
	}

	public void setPermission(boolean permission) {
		this.permission = permission;
	}

	public Parametros getParametros() {
		if (parametros == null) {
			parametros = new Parametros();
			setParametros(parametros);
		}
		return parametros;
	}

	public void setParametros(Parametros parametros) {
		this.parametros = parametros;
	}

	public UsuDirBean getUsuDirBean() {
		return usuDirBean;
	}

	public void setUsuDirBean(UsuDirBean usuDirBean) {
		this.usuDirBean = usuDirBean;
	}

	public UsuDirDao getUsuDirDao() {

		if (usuDirDao == null) {

			usuDirDao = new UsuDirDao();
			setUsuDirDao(usuDirDao);

		}

		return usuDirDao;
	}

	public void setUsuDirDao(UsuDirDao usuDirDao) {
		this.usuDirDao = usuDirDao;
	}

	public OrgnismoBean getOrgnismoBean() {
		return orgnismoBean;
	}

	public void setOrgnismoBean(OrgnismoBean orgnismoBean) {
		this.orgnismoBean = orgnismoBean;
	}

	public OganismoDao getOganismoDao() {
		if (oganismoDao == null) {
			oganismoDao = new OganismoDao();
			setOficinaDao(oficinaDao);
		}
		return oganismoDao;
	}

	public void setOganismoDao(OganismoDao oganismoDao) {
		this.oganismoDao = oganismoDao;
	}

	public List<OrgnismoBean> getListOrganizationBean() {
		return listOrganizationBean;
	}

	public void setListOrganizationBean(List<OrgnismoBean> listOrganizationBean) {
		this.listOrganizationBean = listOrganizationBean;
	}

	public List<EntidadBean> getEntidadList() {
		return entidadList;
	}

	public void setEntidadList(List<EntidadBean> entidadList) {
		this.entidadList = entidadList;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public DireResp getDireResp() {
		if (direResp == null) {
			direResp = new DireResp();

		}
		return direResp;
	}

	public void setDireResp(DireResp direResp) {
		this.direResp = direResp;
	}

}
