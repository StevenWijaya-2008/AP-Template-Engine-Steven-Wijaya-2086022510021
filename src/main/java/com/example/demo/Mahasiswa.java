package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Mahasiswa {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)

    private Integer id;
    private String nama;
    private String nim;
    private String status;

    public Integer getId() { return id; }   
    public void setId(Integer id) { this.id = id; }   

    public String getNama() { return nama; }   
    public void setNama(String nama) { this.nama = nama; }   

    public String getNim() { return nim; }   
    public void setNim(String nim) { this.nim = nim; }   

    public String getStatus() { return status; }   
    public void setStatus(String status) { this.status = status; }   
}