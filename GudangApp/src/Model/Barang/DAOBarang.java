/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Barang;

import Model.Connector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class DAOBarang implements InterfaceDAOBarang{
    Connection conn;
    public DAOBarang(){
        conn = Connector.Connect();
    }
    
    @Override
    public void insert(ModelBarang barang){
        try {
            String query = "INSERT INTO barang " + "(nama, kategori, stok) " + "VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, barang.getNamaBarang());
            stmt.setString(2, barang.getKategori());
            stmt.setInt(3, barang.getStok());
            stmt.executeUpdate();
            System.out.println("Insert Berhasil!");
        } catch (Exception e) {
            System.out.println("Insert gagal: " + e.getMessage());
        }
    }
}
