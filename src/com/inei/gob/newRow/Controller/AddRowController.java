package com.inei.gob.newRow.Controller;
import java.util.ArrayList;
import java.util.List;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Window;
import com.inei.gob.defense.controller.FormDefenseController;
import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.MgradoBean;
import com.inei.gob.model.MpuestoBean;
import com.inei.gob.model.Parametros;
import com.inei.gob.model.UserBean;
import com.inei.gob.model.dao.MgradoDao;
import com.inei.gob.model.dao.MpuestoDao;

public class AddRowController extends GenericForwardComposer {

	private String state;
	
	private FormDefenseController infoCtrl;

	// private Button bt_add_row;
	private Window wn_addRow = null;

	private Button btn_assing_employment;
	private Button btn_to_assing_employment;

	/*
	 * 
	 * clase grado
	 */
	
	private Listbox lb_degree;
	private MgradoDao mDegreeDao = null;
	private MgradoBean mDegreeBean = null;
	private List<MgradoBean> listDegreeBean = null;

	/*
	 * 
	 * clase puesto - disponible
	 */

	private Listbox lb_employment;
	private MpuestoDao mEmploymentDao;
	private MpuestoBean mEmploymentBean;
	private List<MpuestoBean> listEmployment;
	private ListModelList lm_employment;

	private String reg_codigo;
	private String  gra_codigo;

	private DirectorioBean directorioBean;
	private Parametros parametros;
	private UserBean userBean;
	private   String  cod_sede;
	private   String   for_codigo;

	/*
	 * puesto asignado
	 */

	public String getFor_codigo() {
		return for_codigo;
	}

	public void setFor_codigo(String for_codigo) {
		this.for_codigo = for_codigo;
	}

	public String getCod_sede() {
		return cod_sede;
	}

	public void setCod_sede(String cod_sede) {
		this.cod_sede = cod_sede;
	}

	private List<MpuestoBean> listAssignEmployment = null;
	private Listbox lb_assign_employment;
	private ListModelList lm_assign;

	public AddRowController() {
		if (Sessions.getCurrent().getAttribute("session") == null)
			Executions.sendRedirect("/index.zul");
	}

	public void onCreate$wn_addRow() {

		
		  
		 
		
		
		setUserBean(null);
		setUserBean((UserBean) Sessions.getCurrent().getAttribute("session"));

		if (arg.containsKey("state")) {

			setState((String) arg.get("addRow"));
			
			setCod_sede((String) arg.get("cod_sede"));
			setFor_codigo((String) arg.get("for_codigo"));
			setParametros((Parametros) arg.get("parameters"));
			setReg_codigo((String) arg.get("reg_codigo"));
			setGra_codigo((String) arg.get("gra_codigo"));
			
			infoCtrl = (FormDefenseController) arg.get("infoCtrl");
            doListDegree(getReg_codigo().trim() ,  getGra_codigo().trim()  );
			
			

		}

		
		
		                                  
		lb_degree.setDisabled(false);
		lb_employment.setDisabled(false);

	}

	public void onClick$btn_assing_employment() {


		
		
		switch (lb_degree.getSelectedIndex()) {
		case 0:
		case -1:

			Messagebox.show("Seleccione un grado", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

			break;
		default:

			switch (lb_employment.getSelectedIndex()) {
			case -1:

				Messagebox.show("Seleccione un puesto disponible", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				break;
			default:

                getmDegreeBean().setGra_codigo(((MgradoBean) lb_degree.getSelectedItem().getAttribute("data")).getGra_codigo());
                setLm_employment((ListModelList) lb_employment.getModel());
    			setmEmploymentBean((MpuestoBean) getLm_employment().get(lb_employment.getSelectedIndex()));
    			
    			
    			// grado , puesto
    			infoCtrl.doAddRow(getmDegreeBean(), getmEmploymentBean());

    			if (getLm_employment().indexOf(getmEmploymentBean()) == -1) {
    			} else {
    				getLm_employment().remove(getLm_employment().indexOf(getmEmploymentBean()));
    			}
    			
                
    			doAssignedEmployment(getReg_codigo(), getmDegreeBean().getGra_codigo(),
						getUserBean().getDirectorioBean().getDir_pliego(), getParametros().getAnio(),
						getParametros().getMes() , getCod_sede());
   		
                
				break;
			}
			break;
		}

	}
	
	
	
	
	
	
	
	

	public void onClick$btn_to_assing_employment() {

		switch (lb_degree.getSelectedIndex()) {
		case 0:
		case -1:

			Messagebox.show("Seleccione un grado", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

			break;
		default:

			switch (lb_assign_employment.getSelectedIndex()) {
			case -1:

				Messagebox.show("Seleccione un puesto asignado", "Aviso", Messagebox.OK, Messagebox.EXCLAMATION);

				break;
			default:

				getmDegreeBean().setGra_codigo(((MgradoBean) lb_degree.getSelectedItem().getAttribute("data")).getGra_codigo());

				setLm_assign((ListModelList) lb_assign_employment.getModel());

				setmEmploymentBean((MpuestoBean) getLm_assign().get(lb_assign_employment.getSelectedIndex()));
				// grado , puesto
				infoCtrl.doDeleteRow(getmDegreeBean(), getmEmploymentBean());

				if (getLm_assign().indexOf(getmEmploymentBean()) == -1) {
				} else {
					getLm_assign().remove(getLm_assign().indexOf(getmEmploymentBean()));
				}

				doListEmployment(getReg_codigo(), getmDegreeBean().getGra_codigo(),
						getUserBean().getDirectorioBean().getDir_pliego(), getParametros().getAnio(),
						getParametros().getMes() , getCod_sede());

				break;
			}
			break;
		}

	}

	/*
	 * metodos de la clase m grado (1°) grado = degree
	 */
	private void doListDegree(String reg_code  , String gra_codigo) {

		setListDegreeBean(getmDegreeDao().doListDegree(reg_code , gra_codigo));
		lb_degree.setModel(new ListModelList(getListDegreeBean()));
		lb_degree.setItemRenderer(new degreeItemRenderer());

		doDegreeSelect("");

	}
	
	
	private void doDegreeSelect(String gra_code) {

		for (int i = 0; i < getListDegreeBean().size(); i++) {
			setmDegreeBean((MgradoBean) getListDegreeBean().get(i));
			if (getmDegreeBean().getGra_codigo().compareTo(gra_code.trim().equals("") ? "00" : gra_code) == 0) {
				lb_degree.setSelectedIndex(i);
				break;
			}
		}

	}

	public void onSelect$lb_degree() {

		switch (lb_degree.getSelectedIndex()) {
		case 0:
		case -1:

			lb_assign_employment.getItems().clear();
			lb_employment.getItems().clear();

			break;
		default:
			
			
			getmDegreeBean().setGra_codigo(((MgradoBean) lb_degree.getSelectedItem().getAttribute("data")).getGra_codigo());

			doListEmployment(getReg_codigo(), getmDegreeBean().getGra_codigo(),
					getUserBean().getDirectorioBean().getDir_pliego(), getParametros().getAnio(),
					getParametros().getMes() , getCod_sede());
			
			
			doAssignedEmployment(getReg_codigo(), getmDegreeBean().getGra_codigo(),
					getUserBean().getDirectorioBean().getDir_pliego(), getParametros().getAnio(),
					getParametros().getMes() , getCod_sede());
			
			
			break;
		}

	}

	/*
	 * métodos de la clase m puesto (2°) puesto=employment
	 */

	private void doListEmployment(String reg_code, String gra_code, String dir_sequence, String mov_year,
			String mov_month , String cod_sede) {

		setListEmployment(null);

		
		setListEmployment(getmEmploymentDao().doListEmployment(reg_code, gra_code, dir_sequence, mov_year, mov_month ,cod_sede));
        modelEmployment(getListEmployment());
		
	}
	
	
	  private  void  modelEmployment( List<MpuestoBean> listEmployment ){
		  
		  lb_employment.setModel(new ListModelList(listEmployment));
		  lb_employment.setItemRenderer(new employmentItemRenderer());
		  
	  }
	
	

	/*
	 * puesto asignado
	 * 
	 */


	
	private void doAssignedEmployment(String reg_code, String gra_code, String dir_sequence, String mov_year,
			String mov_month  ,  String  cod_sede) {

		setListAssignEmployment(null);
       setListAssignEmployment(getmEmploymentDao().doListAssignEmployment(reg_code, gra_code, dir_sequence, mov_year, mov_month , cod_sede));
       
        addListEmployment( getListAssignEmployment());
	}
	
	private   void addListEmployment(  List<MpuestoBean> listAssignEmployment  ){
		
		    lb_assign_employment.setModel(new ListModelList(listAssignEmployment));
			lb_assign_employment.setItemRenderer(new assignEmploymentItemRenderer());

		
	}
	

	/**
	 * 
	 * getter setter
	 * 
	 * @return
	 */

	public List<MpuestoBean> getListEmployment() {
		return listEmployment;
	}

	public void setListEmployment(List<MpuestoBean> listEmployment) {
		this.listEmployment = listEmployment;
	}

	public MpuestoBean getmEmploymentBean() {
		return mEmploymentBean;
	}

	public void setmEmploymentBean(MpuestoBean mEmploymentBean) {
		this.mEmploymentBean = mEmploymentBean;
	}

	public MpuestoDao getmEmploymentDao() {
		if (mEmploymentDao == null) {
			mEmploymentDao = new MpuestoDao();
			setmEmploymentDao(mEmploymentDao);

		}

		return mEmploymentDao;
	}

	public void setmEmploymentDao(MpuestoDao mEmploymentDao) {
		this.mEmploymentDao = mEmploymentDao;
	}

	public MgradoDao getmDegreeDao() {
		if (mDegreeDao == null) {
			mDegreeDao = new MgradoDao();
			setmDegreeDao(mDegreeDao);
		}
		return mDegreeDao;
	}

	public void setmDegreeDao(MgradoDao mDegreeDao) {
		this.mDegreeDao = mDegreeDao;
	}

	public MgradoBean getmDegreeBean() {
		return mDegreeBean;
	}

	public void setmDegreeBean(MgradoBean mDegreeBean) {
		this.mDegreeBean = mDegreeBean;
	}

	public List<MgradoBean> getListDegreeBean() {
		return listDegreeBean;
	}

	public void setListDegreeBean(List<MgradoBean> listDegreeBean) {
		this.listDegreeBean = listDegreeBean;
	}

	public List<MpuestoBean> getListAssignEmployment() {
		return listAssignEmployment;
	}

	public void setListAssignEmployment(List<MpuestoBean> listAssignEmployment) {
		this.listAssignEmployment = listAssignEmployment;
	}

	public String getReg_codigo() {
		return reg_codigo;
	}

	public void setReg_codigo(String reg_codigo) {
		this.reg_codigo = reg_codigo;
	}

	public DirectorioBean getDirectorioBean() {
		return directorioBean;
	}

	public void setDirectorioBean(DirectorioBean directorioBean) {
		this.directorioBean = directorioBean;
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

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public UserBean getUserBean() {
		if (userBean == null) {
			userBean = new UserBean();
		}
		return userBean;
	}

	public void setUserBean(UserBean userBean) {
		this.userBean = userBean;
	}

	public ListModelList getLm_employment() {
		return lm_employment;
	}

	public void setLm_employment(ListModelList lm_employment) {
		this.lm_employment = lm_employment;
	}

	public ListModelList getLm_assign() {
		return lm_assign;
	}

	public void setLm_assign(ListModelList lm_assign) {
		this.lm_assign = lm_assign;
	}

	
	public String getGra_codigo() {
		return gra_codigo;
	}

	public void setGra_codigo(String gra_codigo) {
		this.gra_codigo = gra_codigo;
	}
	
}
