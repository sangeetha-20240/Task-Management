package com.Model;

public class Task {
	private int task_id;
	private String task_name;
	private String task_description;
	private int story_point;
	private String assign_to;
	
	
	public int getTask_id() {
		return task_id;
	}
	public void setTask_id(int task_id) {
		this.task_id = task_id;
	}
	public String getTask_name() {
		return task_name;
	}
	public void setTask_name(String task_name) {
		this.task_name = task_name;
	}
	public String getTask_description() {
		return task_description;
	}
	public void setTask_description(String task_description) {
		this.task_description = task_description;
	}
	public int getStory_point() {
		return story_point;
	}
	public void setStory_point(int story_point) {
		this.story_point = story_point;
	}
	public String getAssign_to() {
		return assign_to;
	}
	public void setAssign_to(String assign_to) {
		this.assign_to = assign_to;
	}
	public Task() {
		
	
	}


	public Task(String task_name, String task_description, int story_point, String assign_to) {
	
		this.task_id = task_id;
		this.task_name = task_name;
		this.task_description = task_description;
		this.story_point = story_point;
		this.assign_to = assign_to;
	}
	@Override
	public String toString() {
		return "Task [task_id=" + task_id + ", task_name=" + task_name + ", task_description=" + task_description
				+ ", story_point=" + story_point + ", assign_to=" + assign_to + "]";
	}
	
	
}
