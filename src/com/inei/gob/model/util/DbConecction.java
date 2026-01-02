package com.inei.gob.model.util;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class DbConecction {

	private Connection conn = null;
	private DataSource ds;
		
	//"jdbc/siscip"
	/* +++++++++++++++++++++++++++ */
	/** CONSTRUCTOR DE CONEXIONDB **/
	/* +++++++++++++++++++++++++++ */
		
	public DbConecction() {

		try {
			
			// OBTENER LA NOMENCLATURA DE CONTEXTO DEL MEDIO AMBIENTE. //
			Context initCtx = new InitialContext();
			Context envCtx = (Context) initCtx.lookup("java:comp/env");	
			ds = (DataSource)envCtx.lookup("jdbc/sisipp");
				
		} catch (NamingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	// +++++++++++++++++++++++++++++++
	// +++ OBTENER LA CONEXION. +++ //
	// +++++++++++++++++++++++++++++++
	public Connection getConexion() throws SQLException {
		if (conn == null)
			conn = ds.getConnection();
	    return conn;
	}
	
	// +++++++++++++++++++++++++++++
	// +++ CERRAR LA CONEXION. ++ //
	// +++++++++++++++++++++++++++++
	public void cerrarConexion() throws SQLException{
		if (conn != null) {
			conn.close();
			conn = null;
	    }
	}
	
	
	
	
	
	
	
}
