//package com.Daointerface;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.util.ArrayList;
//import java.util.List;
//
//
//
//public class TaskDao {
//
//    private Connection con;
//
//    public boolean addTask(TaskModel task) {
//
//        boolean status = false;
//
//        try {
//
//           
//
//            con = db.getconnection();
//
//            String sql = "INSERT INTO task "
//                       + "(taskname, description, storypoint, assignto) "
//                       + "VALUES (?, ?, ?, ?)";
//
//            PreparedStatement ps = con.prepareStatement(sql);
//
//            ps.setString(1, task.getTaskname());
//            ps.setString(2, task.getDescription());
//            ps.setInt(3, task.getStorypoint());
//            ps.setString(4, task.getAssignto());
//
//            int result = ps.executeUpdate();
//
//            if (result > 0) {
//                status = true;
//            }
//
//            ps.close();
//            con.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return status;
//    }
//
//
//    public List<TaskModel> getAllTasks() {
//
//        List<TaskModel> list = new ArrayList<>();
//
//        try {
//
//            DB db = new DB();
//
//            con = db.getconnection();
//
//            String sql = "SELECT * FROM task ORDER BY id DESC";
//
//            PreparedStatement ps = con.prepareStatement(sql);
//
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//
//                TaskModel task = new TaskModel();
//
//                task.setId(rs.getInt("id"));
//                task.setTaskname(rs.getString("taskname"));
//                task.setDescription(rs.getString("description"));
//                task.setStorypoint(rs.getInt("storypoint"));
//                task.setAssignto(rs.getString("assignto"));
//
//                list.add(task);
//            }
//
//            rs.close();
//            ps.close();
//            con.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return list;
//    }
//}
