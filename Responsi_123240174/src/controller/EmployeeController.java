/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.EmployeeDAO;
import model.Employee;
import model.EmployeeTable;
import View.Karyawan.ViewData;
import javax.swing.JOptionPane;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import model.EmployeeTable;

/**
 *
 * @author Lab Informatika
 */
public class EmployeeController {
    private ViewData view;
    private EmployeeDAO dao;
    
    private List<Employee> currentEmployeesList;
    private int selectedId = -1;

    public EmployeeController(ViewData view) {
        this.view = view;
        this.dao = new EmployeeDAO();
        this.initController();
    }
    
    private void initController() {
        loadTable();
        
        view.table.addMouseListener(new MouseAdapter() {
          @Override
          public void mouseClicked(MouseEvent e){
           int row = view.table.getSelectedRow();
           if (row != -1) {
               selectedId = currentEmployeesList.get(row).getId();
               view.tfId.setText(String.valueOf(currentEmployeesList.get(row).getId()));
               view.tfNama.setText(currentEmployeesList.get(row).getNama());
               view.tfTarget.setText(String.valueOf(currentEmployeesList.get(row).getTarget()));
               view.tfDisiplin.setText(String.valueOf(currentEmployeesList.get(row).getDisiplin()));
               view.tfInovasi.setText(String.valueOf(currentEmployeesList.get(row).getInovasi()));    
           }
          }
        });
    }
    
    public void loadTable() {
        currentEmployeesList = dao.getAll();
        EmployeeTable employeeTable = new EmployeeTable(currentEmployeesList);
        view.table.setModel(employeeTable);
    }
    
    public void insertData() {
     
    }
    
    public void updateData() {
        
    }
    
}
