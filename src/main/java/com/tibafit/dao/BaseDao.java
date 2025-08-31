package com.tibafit.dao;

import java.lang.reflect.Field;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.tibafit.util.JDBCUtil;

public class BaseDao {

	// 通用查詢方法，返回單個值（如 count(*) 或單欄位）
	public <T> T baseQueryObject(Class<T> clazz, String sql, Object... args) {
		T result = null;
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = JDBCUtil.getConnection();
			ps = conn.prepareStatement(sql);

			for (int i = 0; i < args.length; i++) {
				ps.setObject(i + 1, args[i]);
			}

			rs = ps.executeQuery();
			if (rs.next()) {
				result = (T) rs.getObject(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				if (conn != null)
					JDBCUtil.returnConnection();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}

	// 通用查詢方法，返回對象列表
	public <T> List<T> baseQuery(Class<T> clazz, String sql, Object... args) {
		List<T> list = new ArrayList<>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = JDBCUtil.getConnection();
			ps = conn.prepareStatement(sql);

			for (int i = 0; i < args.length; i++) {
				ps.setObject(i + 1, args[i]);
			}

			rs = ps.executeQuery();
			ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();

			while (rs.next()) {
				T obj = clazz.getDeclaredConstructor().newInstance();
				for (int i = 1; i <= columnCount; i++) {
					String columnName = metaData.getColumnLabel(i);
					Object value = rs.getObject(i);

					// 處理 LocalDateTime -> Timestamp
					if (value instanceof LocalDateTime) {
						value = Timestamp.valueOf((LocalDateTime) value);
					}

					Field field = clazz.getDeclaredField(columnName);
					field.setAccessible(true);
					field.set(obj, value);
				}
				list.add(obj);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				if (conn != null)
					JDBCUtil.returnConnection();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return list;
	}

	// 通用增刪改方法
	public int baseUpdate(String sql, Object... args) {
		int rows = 0;
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = JDBCUtil.getConnection();
			ps = conn.prepareStatement(sql);

			for (int i = 0; i < args.length; i++) {
				ps.setObject(i + 1, args[i]);
			}

			rows = ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				if (conn != null)
					JDBCUtil.returnConnection();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return rows;
	}
}
