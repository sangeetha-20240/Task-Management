package com.Daointerface;

import java.util.List;

import com.Model.Task;
import com.Model.User;

public interface DaoInterface {
	public String registeruser(User u);
	public String loginuser(String email,String password);
	public boolean addTask(Task task);
	public List<Task> getAllTasks();
	public String UpdateTaskbyid(Task uptask);
	public Task FindTaskById(int taskid);
	public String DeleteTaskByid(int id);
	
	

}
