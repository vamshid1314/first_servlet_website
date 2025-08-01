package test.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import test.entity.User;
import test.model.UsersModel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/site")
public class Site extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public Site() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String page = request.getParameter("page").toLowerCase();
		switch (page) {
		case "listusers":
			listUsers(request, response);
			break;

		case "addusers":
			addUser(request, response);
			break;

		case "updateusers":
			updateUser(request, response);
			break;
			
		case "deleteusers":
			new UsersModel().deleteUser(Integer.parseInt(request.getParameter("user_id")));
			listUsers(request, response);
			break;


		default:
			request.setAttribute("title", "Error Page");
			request.getRequestDispatcher("error.jsp").forward(request, response);
			break;
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String form = request.getParameter("form").toLowerCase();
		switch (form) {
		case "adduseroperation":
			User user = new User(request.getParameter("userName"), request.getParameter("email"));
			new UsersModel().addUser(user);
			listUsers(request, response);
			break;
			
		case "updateuseroperation":
			User updatedUser = new User(Integer.parseInt(request.getParameter("user_id")), request.getParameter("userName"), request.getParameter("email"));
			new UsersModel().updateUser(updatedUser);
			listUsers(request, response);
			break;
			
		default:
			request.setAttribute("title", "Error Page");
			request.getRequestDispatcher("error.jsp").forward(request, response);
			break;
		}
		
	}

	protected void listUsers(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<User> users = new ArrayList<>();
		try {
			users = new UsersModel().listUsers();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		request.setAttribute("listusers", users);
		request.setAttribute("title", "List Users");
		request.getRequestDispatcher("listUsers.jsp").forward(request, response);
	}

	protected void addUser(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("title", "Add User");
		request.getRequestDispatcher("addUser.jsp").forward(request, response);
	}
	
	protected void updateUser(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("title", "Update User");
		request.getRequestDispatcher("updateUser.jsp").forward(request, response);
	}
}
