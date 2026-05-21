/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public interface InterfaceDataAccess<T> {
    void insert(T item);
    void update(T item);
    void delete(int id);
    List<T> getAll();
}
