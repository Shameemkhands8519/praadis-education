/**
 * 
 */
package com.praadis.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author shameem
 *
 */
public class SQLiteDriverConnectionConfig {

	public static void connect() {
		Connection connection = null;
		try {
			connection = DriverManager.getConnection("jdbc:sqlite:praadis_desktop_database.sqlite");
			System.out.println("SQLLite Connect Successfully");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if(connection != null)
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
