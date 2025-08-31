package com.tibafit.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Vector;

public class JDBCUtil {
	private static Vector<Connection> freeConnections;
	private static Hashtable<Thread, Connection> boundConnections;

	private static String driverName;
	private static String jdbcURL;
	private static String username;
	private static String password;
	private static int maxConnections;

	// 類加載時自動讀取 properties 並初始化連線池
	static {
		loadProperties("jdbc.properties");
		try {
			initPool();
		} catch (SQLException e) {
			throw new RuntimeException("初始化連線池失敗", e);
		}
	}

	// 讀取 jdbc.properties
	public static void loadProperties(String fileName) {
		try (InputStream is = JDBCUtil.class.getClassLoader().getResourceAsStream(fileName)) {
			if (is == null)
				throw new RuntimeException("找不到 " + fileName);

			Properties props = new Properties();
			props.load(is);

			driverName = props.getProperty("driverClassName");
			jdbcURL = props.getProperty("url");
			username = props.getProperty("username");
			password = props.getProperty("password");
			maxConnections = Integer.parseInt(props.getProperty("initialSize", "5"));

		} catch (Exception e) {
			throw new RuntimeException("讀取 properties 失敗", e);
		}
	}

	// 初始化連線池
	public static void initPool() throws SQLException {
		try {
			Class.forName(driverName);
			freeConnections = new Vector<>();
			boundConnections = new Hashtable<>();
			for (int i = 0; i < maxConnections; i++) {
				freeConnections.add(DriverManager.getConnection(jdbcURL, username, password));
			}
			System.out.println("連線池初始化完成，連線數：" + freeConnections.size());
		} catch (Exception e) {
			throw new SQLException("初始化連線池失敗", e);
		}
	}

	// 取得連線
	public static synchronized Connection getConnection() throws SQLException {
	    if (freeConnections == null) throw new SQLException("連線池尚未初始化");
	    if (boundConnections.get(Thread.currentThread()) != null)
	        throw new SQLException("同一執行緒不能重複取得連線");

	    while (freeConnections.isEmpty()) {
	        try { 
	            JDBCUtil.class.wait(); // 對類物件作 wait
	        } catch (InterruptedException e) { 
	            throw new SQLException(e); 
	        }
	    }

	    Connection conn = freeConnections.remove(0);
	    boundConnections.put(Thread.currentThread(), conn);
	    return conn;
	}

	// 釋放連線
	public static synchronized void returnConnection() throws SQLException {
	    Connection conn = boundConnections.remove(Thread.currentThread());
	    if (conn == null) throw new SQLException("該執行緒沒有持有連線");

	    freeConnections.add(conn);
	    JDBCUtil.class.notify(); // 對類物件作 notify
	}


	// 關閉連線池
	public static synchronized void shutdownPool() throws SQLException {
		if (boundConnections != null) {
			for (Connection conn : boundConnections.values())
				conn.close();
			boundConnections.clear();
			boundConnections = null;
		}
		if (freeConnections != null) {
			for (Connection conn : freeConnections)
				conn.close();
			freeConnections.clear();
			freeConnections = null;
		}
		System.out.println("連線池已關閉");
	}
}
