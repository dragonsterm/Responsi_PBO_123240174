/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.ConnectorDB;
import model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class EmployeeDAO implements InterfaceDataAccess<Employee> {

    @Override
    public void insert(Employee employee) {
        String query = "INSERT INTO evaluasi (nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi, nilai_akhir, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        ConnectorDB connector = new ConnectorDB();
        try (Connection conn = connector.getConnection(); PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1,employee.getName());
            pst.setString(2, employee.getDivisi());
            pst.setDouble(3, employee.getTarget());
            pst.setDouble(5, employee.getDisiplin());
            pst.setDouble(6, employee.getInovasi());
            pst.setDouble(7, employee.getNilai());
            pst.setString(8, employee.getStatus());
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error Insert" + e.getMessage());
        }
    }

    @Override
    public void update(Employee employee) {
        String query = "UPDATE evaluasi SET nama = ?, divisi = ?, nilai_target = ?, nilai_disiplin = ? , nilai_inovasi = ?, nilai_akhir = ?, status = ? WHERE id = ?";
        ConnectorDB connector = new ConnectorDB();
        try (Connection conn = connector.getConnection(); PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1,employee.getName());
            pst.setString(2, employee.getDivisi());
            pst.setDouble(3, employee.getTarget());
            pst.setDouble(5, employee.getDisiplin());
            pst.setDouble(6, employee.getInovasi());
            pst.setDouble(7, employee.getNilai());
            pst.setString(8, employee.getStatus());
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error Update" + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String query = "DELETE FROM evaluasi WHERE id = ?";
        ConnectorDB connector = new ConnectorDB();
        try (Connection conn = connector.getConnection(); PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error Delete" + e.getMessage());
        }
    }

    @Override
    public List<Employee> getAll() {
        List<Employee> employeeList = new ArrayList<>();
        String query = "SELECT * FROM evaluasi";
        ConnectorDB connector = new ConnectorDB();
        try (Connection conn = connector.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setNama(rs.getString("nama"));
                employee.setDivisi(rs.getString("divisi"));
                employee.setTarget(rs.getInt("nilai_target"));
                employee.setDisiplin(rs.getInt("nilai_disiplin"));
                employee.setInovasi(rs.getInt("nilai_inovasi"));
                employee.setNilai(rs.getInt("nilai_akhir"));
                employee.setStatus(rs.getString("status"));
                employeeList.add(employee);
            }
        } catch (SQLException e) {
            System.out.println("Error List" + e.getMessage());
        }
        return employeeList;
    }
   
}
