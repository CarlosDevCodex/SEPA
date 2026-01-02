package com.inei.gob.model.dao;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;



import org.zkoss.util.media.AMedia;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zul.Filedownload;
import org.zkoss.zul.Iframe;

import com.inei.gob.model.FormatoBean;
import com.inei.gob.model.MformatoBean;
import com.inei.gob.model.MgradoBean;
import com.inei.gob.model.MovimientoBean;
import com.inei.gob.model.MpuestoBean;
import com.inei.gob.model.MregimenBean;
import com.inei.gob.model.util.DbConecction;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRResultSetDataSource;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

public class MovimientoDao extends DbConecction {

	public List<MovimientoBean> doMovimientoList(
	String mov_anio, 
	String mov_mes, 
	String dir_secuencia, 
	String for_codigo, 
	String reg_codigo, 
	String gra_codigo,
	String cod_sede
	) {
		
		
		System.out.println("mov_anio => " + mov_anio);
		System.out.println("mov_mes => " + mov_mes);
		System.out.println("dir_secuencia => " + dir_secuencia);
		System.out.println("for_codigo => " + for_codigo);
		System.out.println("reg_codigo => " + reg_codigo);
		System.out.println("gra_codigo => " +gra_codigo);
		System.out.println("cod_sede => " + cod_sede);
		
		
		CallableStatement cs = null;
		ResultSet rs = null;
		List<MovimientoBean> listMovimiento = null;

		FormatoBean formatoBean = null;
		MregimenBean mregimenBean = null;
		MgradoBean mgradoBean = null;
		MpuestoBean mpuestoBean = null;
		MovimientoBean movimientoBean = null;

		try {

			listMovimiento = new ArrayList<MovimientoBean>();

			cs = getConexion().prepareCall("{call PA_MOVIMIENTO_LISTAR(?,?,?,?,?,?,?)}");
			cs.setString(1, mov_anio);
			cs.setString(2, mov_mes);
			cs.setString(3, dir_secuencia);
			cs.setString(4, for_codigo);
			cs.setString(5, reg_codigo);
			cs.setString(6, gra_codigo);
			cs.setString(7,cod_sede);
			

			rs = cs.executeQuery();

			while (rs.next()) {

				formatoBean = new FormatoBean();
				mregimenBean = new MregimenBean();
				mgradoBean = new MgradoBean();
				mpuestoBean = new MpuestoBean();
				movimientoBean = new MovimientoBean();

				formatoBean.setFor_codigo(rs.getString(1));
				formatoBean.setFor_nombre(rs.getString(2));

				mregimenBean.setFormatoBean(formatoBean);

				mregimenBean.setReg_codigo(rs.getString(3));
				mregimenBean.setReg_nombre(rs.getString(4));

				mgradoBean.setMregimenBean(mregimenBean);

				mgradoBean.setGra_codigo(rs.getString(5));
				mgradoBean.setGra_nombre(rs.getString(6));

				mpuestoBean.setMgradoBean(mgradoBean);

				mpuestoBean.setPue_codigo(rs.getString(7));
				mpuestoBean.setPue_nombre(rs.getString(8));

				movimientoBean.setMpuestoBean(mpuestoBean);

				movimientoBean.setMov_nombrado(rs.getString(9));
				movimientoBean.setMov_contratado(rs.getString(10));
				movimientoBean.setMov_otr_pob(rs.getString(11));
				movimientoBean.setMov_remu_imp(rs.getString(12));
				movimientoBean.setMov_car_soc(rs.getString(13));
				movimientoBean.setMov_ing_no_di(rs.getString(14));
				movimientoBean.setMov_aeta(rs.getString(15));
				movimientoBean.setMov_cafae(rs.getString(16));
				movimientoBean.setMov_otr_inc(rs.getString(17));
				movimientoBean.setCod_sede(rs.getString(18));
				movimientoBean.setMov_personal(rs.getString(19));
				movimientoBean.setMov_aguinaldo(rs.getString(20));
				movimientoBean.setMov_grati(rs.getString(21));
				movimientoBean.setMov_observacion(rs.getString(22));
				listMovimiento.add(movimientoBean);

			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {
			try {

				rs.close();
				cs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return listMovimiento;
	}

	/**
	 * INSERTAR MOVIMIENTO
	 */

	public int doMovimientoInsert(String mov_anio, String mov_mes, String dir_secuencia, String for_codigo,
			String reg_codigo, String gra_codigo, String pue_codigo,  String  cod_sede

	) {

		CallableStatement cs = null;

		int state = 0;
		try {

			cs = getConexion().prepareCall("{call PA_MOVIMIENTO_INSERT(?,?,?,?,?,?,?,?)}");
			cs.setString(1, mov_anio);
			cs.setString(2, mov_mes);
			cs.setString(3, dir_secuencia);
			cs.setString(4, for_codigo);
			cs.setString(5, reg_codigo);
			cs.setString(6, gra_codigo);
			cs.setString(7, pue_codigo);
			cs.setString(8, cod_sede);
			state = cs.executeUpdate();

		} catch (Exception e) {

			e.printStackTrace();

		} finally {
			try {
				cs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return state;
	}

	/**
	 * ACTUALIZAR MOVIMIENTO
	 */

	public int doMovimientoUpdate(

	String mov_anio, 
	String mov_mes, 
	String dir_secuencia, 
	String for_codigo, 
	String reg_codigo, 
	String gra_codigo,
	String pue_codigo, 
	String mov_nombrado, 
	String mov_contratado, 
	String mov_otr_pob, 
	String mov_remu_imp,
	String mov_car_soc, 
	String mov_ing_no_di, 
	String mov_aeta, 
	String mov_cafae, 
	String mov_otr_inc,
	String cod_sede,
	String mov_aguinaldo ,  
	String mov_grati      ,      
	String mov_observacion ,
	String  mov_personal
) {
		
		

  //TBL_ACTIVIDAD
	//bt_save_private
		//bt_save_specialRaces
		//bt_save_armedForce
		//bt_save_cas
		//bt_save_local
		CallableStatement cs = null;

		int state = 0;
		try {

			cs = getConexion().prepareCall("{call PA_MOVIMIENTO_UPDATE(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

			cs.setString(1, mov_anio);
			cs.setString(2, mov_mes);
			cs.setString(3, dir_secuencia);
			cs.setString(4, for_codigo);
			cs.setString(5, reg_codigo);
			cs.setString(6, gra_codigo);
			cs.setString(7, pue_codigo);
			cs.setString(8, mov_nombrado);
			cs.setString(9, mov_contratado);
			cs.setString(10, mov_otr_pob);
			cs.setString(11, mov_remu_imp);
			cs.setString(12, mov_car_soc);
			cs.setString(13, mov_ing_no_di);
			cs.setString(14, mov_aeta);
			cs.setString(15, mov_cafae);
			cs.setString(16, mov_otr_inc);
			cs.setString(17, cod_sede);	
			cs.setString(18, mov_aguinaldo);
			cs.setString(19, mov_grati);
			cs.setString(20, mov_observacion);
			cs.setString(21, mov_personal);
			state = cs.executeUpdate();
			

		} catch (Exception e) {

			e.printStackTrace();

		} finally {
			try {

				
				cs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return state;
	}

	/**
	 * INSERTAR MOVIMIENTO
	 */

	public int doMovimientoDelete(String mov_anio, String mov_mes, String dir_secuencia, String for_codigo,
			String reg_codigo, String gra_codigo, String pue_codigo , String cod_sede) {

		CallableStatement cs = null;

		int state = 0;
		try {

			cs = getConexion().prepareCall("{call PA_MOVIMIENTO_DELETE(?,?,?,?,?,?,?,?)}");
			cs.setString(1, mov_anio);
			cs.setString(2, mov_mes);
			cs.setString(3, dir_secuencia);
			cs.setString(4, for_codigo);
			cs.setString(5, reg_codigo);
			cs.setString(6, gra_codigo);
			cs.setString(7, pue_codigo);
			cs.setString(8, cod_sede);

			state = cs.executeUpdate();

		} catch (Exception e) {

			e.printStackTrace();

		} finally {
			try {

				 cs.close();
				cerrarConexion();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return state;
	}

	/**
	 * 
	 * REPORTE FORMA A
	 */

	public void doFormatA(

	String mov_anio, String mov_mes, String dir_secuencia, String for_codigo , String cod_sede, Iframe iframe, String pathReporte,
			String type) throws JRException, SQLException, InterruptedException {

		HashMap map = new HashMap();
		map.put("mov_anio", mov_anio);
		map.put("mov_mes", mov_mes);
		map.put("for_codigo", for_codigo);
		map.put("dir_secuencia", dir_secuencia);
		map.put("cod_sede", cod_sede);

		CallableStatement cs = null;
		ResultSet rs = null;
		InputStream mediais =null;
		AMedia amedia =null;
		try {

			cs = getConexion().prepareCall("{call PA_REPORTE_FORMA_A(?,?,?,?,?)}");
			cs.setString(1, mov_anio);
			cs.setString(2, mov_mes);
			cs.setString(3, for_codigo);
			cs.setString(4, dir_secuencia);
			cs.setString(5, cod_sede);
			rs = cs.executeQuery();

			JRDataSource dataSource = new JRResultSetDataSource(rs);

			File reportFile = new File(Executions.getCurrent().getDesktop().getWebApp().getRealPath(pathReporte));
			
			if (type.trim().equals("pdf")) {

				byte[] bytes = JasperRunManager.runReportToPdf(reportFile.getPath(), map, dataSource);

				  mediais = new ByteArrayInputStream(bytes);
				 amedia = new AMedia("Formato A", "pdf", "application/pdf", mediais);

			     iframe.setContent(amedia);
				
				
				
			} else if (type.trim().equals("xls")) {

				JasperPrint jasperPrint = JasperFillManager.fillReport(reportFile.getPath(), map, dataSource);
				String xlsFileName = "Formato A.xls";
				JRXlsExporter exporter = new JRXlsExporter();

				exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
				exporter.setParameter(JRExporterParameter.OUTPUT_FILE_NAME, xlsFileName);
				exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
				
				exporter.exportReport();
				File archivo = new File(xlsFileName);
				Filedownload.save(archivo, "XLS");

			}

		} catch (Exception ex) {
			throw new RuntimeException(ex);
		} finally {
			try {
				
				mediais.close();
				cs.close();
				cerrarConexion();

			} catch (Exception e) {
				System.out.println(e.getMessage());
			}

		}

	}

}
