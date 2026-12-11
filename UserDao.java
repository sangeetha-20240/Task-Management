package com.Daointerface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Model.Task;
import com.Model.User;
import com.utily.connection.Dbconnection;


public class UserDao implements DaoInterface{
	Dbconnection db=new Dbconnection();
	Connection con=null;
	String status="fail";
	User u=new User();
	
	@Override
	public String registeruser(User u) {
		try {
			
			con=db.getconnection();
			PreparedStatement ps=con.prepareStatement("insert into user(name,email,password,role) values(?,?,?,?)");
			ps.setString(1, u.getName());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getPassword());
			ps.setString(4, u.getRole());
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println("register suceesfully data inserted");
				System.out.println("request from register page");
				status="sucess";
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public String loginuser(String email,String password) {
try {
			
			con=db.getconnection();
			PreparedStatement ps=con.prepareStatement("select * from user where email=? and password=?");
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				System.out.println("result found");
				System.out.println("request from login page");
				status="success";
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override

	    public boolean addTask(Task task) {
		  

	        boolean status = false;

	        try {
	            con = db.getconnection();

	            String sql = "INSERT INTO task "
	                       + "(task_name, task_description, story_point, assign_to) "
	                       + "VALUES (?, ?, ?, ?)";

	            PreparedStatement ps = con.prepareStatement(sql);
	            
	            ps.setString(1, task.getTask_name());
	            ps.setString(2,task.getTask_description());
	            ps.setInt(3, task.getStory_point());
	            ps.setString(4, task.getAssign_to());

	            int result = ps.executeUpdate();

	            if (result > 0) {
	            	System.out.println("task inserted sucessfully");
	                status = true;
	            }

	            ps.close();
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    

	        return status;
	    
	
	}

	@Override
	public List<Task> getAllTasks() {
		
		 List<Task> list = new ArrayList<>();


	        try {
	            con = db.getconnection();


	            PreparedStatement ps = con.prepareStatement("select * from task");
	           

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                Task task = new Task();

	                task.setTask_id(rs.getInt("task_id"));
	                task.setTask_name(rs.getString("task_name"));
	                task.setTask_description(rs.getString("task_description"));
	                task.setStory_point(rs.getInt("story_point"));
	                task.setAssign_to(rs.getString("assign_to"));

	                list.add(task);
	            }

	           

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
		
	}

	@Override
	public String UpdateTaskbyid(Task uptask) {
		
		try {
			con=db.getconnection();
			
			PreparedStatement ps=con.prepareStatement("update task set task_name=?,task_description=?,story_point=?,assign_to=? where task_id=? ");
			ps.setString(1, uptask.getTask_name());
			ps.setString(2, uptask.getTask_description());
			ps.setInt(3, uptask.getStory_point());
			ps.setString(4, uptask.getAssign_to());
			ps.setInt(5, uptask.getTask_id());
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println("task updated successfully");
				status="success";
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
		
		return status;
	}

	public Task FindTaskById(int taskid) {
		
		
		Task task = null;
		try {
			con=db.getconnection();
			String sql = "select * from task where task_id=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, taskid);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				task=new Task();
				
				task.setTask_id(rs.getInt("task_id"));
               
               task.setTask_name(rs.getString("task_name"));
               task.setTask_description(rs.getString("task_description"));
               task.setStory_point(rs.getInt("story_point"));
              task.setAssign_to(rs.getString("assign_to"));
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		return task;
	}

	@Override
	public String DeleteTaskByid(int id) {
		try {
			con=db.getconnection();
			String sql="delete from task where task_id=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, id);
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println("deleted successfully");
				status="success";
			}
			else {
				System.out.println("can't be deleted by id ");
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		
		
		
		return status;
		
	}

}
