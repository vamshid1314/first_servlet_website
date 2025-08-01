package test.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import test.config.DatabaseConfig;
import test.entity.User;

public class UsersModel {
	public List<User> listUsers() throws ClassNotFoundException {
		List<User> listUsers = new ArrayList<User>();

		Connection connect = null;
		Statement stmt = null;
		ResultSet rs = null;

		String query = "SELECT * FROM users";

		try {
			connect = DatabaseConfig.getConnection();
			stmt = connect.createStatement();

			rs = stmt.executeQuery(query);

			while (rs.next()) {
				listUsers.add(new User(rs.getInt("User_id"), rs.getString("userName"), rs.getString("email")));

			}

		} catch (SQLException e) {
			e.printStackTrace(); // ✅ useful debug output
		} finally {
			// ✅ Always close resources
			try {
				if (rs != null)
					rs.close();
			} catch (SQLException e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (SQLException e) {
			}
			try {
				if (connect != null)
					connect.close();
			} catch (SQLException e) {
			}
		}

		return listUsers;
	}
	
	
	public void addUser(User newUser) {
		Connection connect = null;
		PreparedStatement statement = null;
		
		try {
			connect = DatabaseConfig.getConnection();
			String userName = newUser.getUserName();
			String email = newUser.getEmail();
			String query = "insert into users(userName,email) values (?,?)";
			
			statement = connect.prepareStatement(query);
			statement.setString(1, userName);
			statement.setString(2, email);
			
			statement.execute();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void updateUser(User newUser) {
		Connection connect = null;
		PreparedStatement statement = null;
		
		try {
			connect = DatabaseConfig.getConnection();
			int userId = newUser.getUser_id();
			String userName = newUser.getUserName();
			String email = newUser.getEmail();
			String query = "update users set userName = ? , email = ? where user_id = ?";
			
			statement = connect.prepareStatement(query);
			statement.setString(1, userName);
			statement.setString(2, email);
			statement.setInt(3, userId);
			
			statement.execute();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public void deleteUser(int userId) {
		Connection connect = null;
		PreparedStatement statement = null;
		
		try {
			connect = DatabaseConfig.getConnection();
			String query = "delete from users where user_id = ?";
			statement = connect.prepareStatement(query);
			statement.setInt(1, userId);
			statement.execute();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
