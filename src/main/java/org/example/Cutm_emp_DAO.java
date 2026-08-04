package org.example;

import java.sql.*;
import java.util.*;

public class Cutm_emp_DAO {

    Connection con;

    public Cutm_emp_DAO() throws Exception {
        con = DBConnection.getConnection();
    }

    public void addEmployee(Cutm_emp e) throws Exception {

        String sql = "INSERT INTO employee VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, e.getEmpId());
        ps.setString(2, e.getName());
        ps.setString(3, e.getDepartment());
        ps.setDouble(4, e.getSalary());
        ps.setString(5, e.getContact());

        ps.executeUpdate();

        System.out.println("Employee Added Successfully.");
    }


    public void updateEmployee(Cutm_emp e) throws Exception {

        String sql = "UPDATE employee SET name=?, department=?, salary=?, contact=? WHERE emp_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, e.getName());
        ps.setString(2, e.getDepartment());
        ps.setDouble(3, e.getSalary());
        ps.setString(4, e.getContact());
        ps.setInt(5, e.getEmpId());

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Employee Updated Successfully.");
        else
            System.out.println("Employee Not Found.");
    }


    public void displayEmployees() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM employee");

        while (rs.next()) {

            System.out.println("-----------------------------------");
            System.out.println("Employee ID : " + rs.getInt("emp_id"));
            System.out.println("Name        : " + rs.getString("name"));
            System.out.println("Department  : " + rs.getString("department"));
            System.out.println("Salary      : " + rs.getDouble("salary"));
            System.out.println("Contact No. : " + rs.getString("contact_no"));
        }
    }
    public void batchInsert(List<Cutm_emp> list) throws Exception {

        String sql = "INSERT INTO employee VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        for (Cutm_emp e : list) {

            ps.setInt(1, e.getEmpId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getContact());

            ps.addBatch();
        }

        ps.executeBatch();

        System.out.println("Batch Insert Completed Successfully.");
    }

    public void transactionUpdate(int id, String dept, double salary)
            throws Exception {

        try {

            con.setAutoCommit(false);

            String sql = "UPDATE employee SET department=?, salary=? WHERE emp_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dept);
            ps.setDouble(2, salary);
            ps.setInt(3, id);

            ps.executeUpdate();

            con.commit();

            System.out.println("Transaction Successful.");

        } catch (Exception e) {

            con.rollback();

            System.out.println("Transaction Failed.");
        } finally {

            con.setAutoCommit(true);
        }
    }
}