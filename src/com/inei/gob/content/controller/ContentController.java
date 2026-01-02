package com.inei.gob.content.controller;



import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Image;
import org.zkoss.zul.Include;
import org.zkoss.zul.Window;


public class ContentController extends GenericForwardComposer {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6371665158806555074L;

	private Include ventana_hijo;

	@SuppressWarnings("unused")
	private Window wdw_content;
	@SuppressWarnings("unused")
	private Image img_menu_1;
	@SuppressWarnings("unused")
	private Image img_menu_2;
	@SuppressWarnings("unused")
	private Image img_menu_3;
	@SuppressWarnings("unused")
	private Image img_menu_5;
	@SuppressWarnings("unused")
	private Image img_menu_4_1;
	@SuppressWarnings("unused")
	private Image img_menu_4_2;

	public void onCreate$wdw_content() {

		ventana_hijo.setSrc(null);
		ventana_hijo.setSrc("/apps/document/info.zul");

	}

	public void onClick$img_menu_1() {

		ventana_hijo.setSrc(null);
		ventana_hijo.setSrc("/apps/document/info.zul");

	}

	public void onClick$img_menu_2() {
		ventana_hijo.setSrc(null);
		ventana_hijo.setSrc("/apps/document/document_.zul");

	}

	public void onClick$img_menu_3() {

		ventana_hijo.setSrc(null);
		ventana_hijo.setSrc("/apps/document/form.zul");

	}

	public void onClick$img_menu_4() {

		ventana_hijo.setSrc(null);
		ventana_hijo.setSrc("/apps/document/contactenos.zul");

	}

	public void onClick$img_menu_4_2() {

		ventana_hijo.setSrc(null);
		ventana_hijo.setSrc("/apps/document/userManual.zul");

	}
	
	
	public void onClick$img_menu_4_1() {

		ventana_hijo.setSrc(null);
		ventana_hijo.setSrc("/apps/document/consulta.zul");
		
	}
	

	public void onClick$img_menu_5() {
		
		/*

	    Clients.evalJavaScript("window.open('http://localhost:8080/SEPA/apps/loginView.zul', 'Encuesta Mensual de Remuneración del Sector Público', 'menubar=yes,location=yes,resizable=yes,scrollbars=yes,status=yes');");
		
		*/
		
		
		Clients.evalJavaScript(
			    "window.open('/SEPA/apps/loginView.zul', " +
			    "'ENCUESTA ESPECIAL DE PRODUCTOS DE AGROEXPORTACIÓN', " +
			    "'menubar=yes,location=yes,resizable=yes,scrollbars=yes,status=yes');"
			);
		
	}

}
