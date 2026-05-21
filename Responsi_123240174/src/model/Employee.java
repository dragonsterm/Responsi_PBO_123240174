package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class Employee {

    public static String getName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    private int id;
    private String nama;
    private String divisi;
    private double target;
    private double disiplin;
    private double inovasi;
    private double nilai;
    private String status;

    public Employee(String nama, String divisi, float target, float disiplin, float inovasi, float nilai, String status) {
        this.nama = nama;
        this.divisi = divisi;
        this.target = target;
        this.disiplin = disiplin;
        this.inovasi = inovasi;
        this.nilai = (target/5 + disiplin/2 + inovasi/3);
        this.status = status;
    }

    public Employee() {
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public double getTarget() {
        return target;
    }

    public void setTarget(double target) {
        this.target = target;
    }

    public double getDisiplin() {
        return disiplin;
    }

    public void setDisiplin(double disiplin) {
        this.disiplin = disiplin;
    }

    public double getInovasi() {
        return inovasi;
    }

    public void setInovasi(double inovasi) {
        this.inovasi = inovasi;
    }

    public double getNilai() {
        return nilai;
    }

    public void setNilai(double nilai) {
        this.nilai = nilai;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    private void identifyStatus(String status, float nilai) {
        if (this.nilai >= 80.0 && this.status == "Divisi teknik" ) {
                this.status = "PROMOSI";
        }
        if (this.nilai >= 85.0 && this.status == "Divisi pemasaran") {
            this.status = "PROMOSI";
        } else {
            this.status = "TETAP";
        }
    }
    
    private void calculateNilai() {
        this.nilai = (this.target/2 + this.disiplin/3 +this.inovasi/5);
    }
    
    
}
