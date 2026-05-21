/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class EmployeeTable extends AbstractTableModel {
    private List<Employee> listEmployees;
    private final String[]col = {"ID", "Nama", "Divisi", "Target", "Disiplin", "Inovasi", "Nilai Akhir", "Status"};
    
    public EmployeeTable(List<Employee> listEmployees) {
        this.listEmployees = listEmployees;
    }

    @Override
    public int getRowCount() {
        return listEmployees.size();
    }

    @Override
    public int getColumnCount() {
        return col.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Employee employee = listEmployees.get(rowIndex);
        switch (columnIndex) {
            case 0: return employee.getId();
            case 1: return employee.getNama();
            case 2: return employee.getDivisi();
            case 3: return employee.getTarget();
            case 4: return employee.getDisiplin();
            case 5: return employee.getInovasi();
            case 6: return employee.getNilai();
            case 7: return employee.getStatus();
            default: return null;
        }
    }
    
    @Override
    public String getColumnName(int column) {
        return col[column];
    }
    
    
}
