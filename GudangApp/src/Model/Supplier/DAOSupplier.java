/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Supplier;

import Model.Barang.ModelBarang;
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
public abstract class DAOSupplier implements InterfaceDAOSupllier {
    Connection conn;
    public DAOSupplier(){
        conn = Connector.Connect();
    }
    
    @Override
    public void insert(ModelSupplier supplier){
        try {
            String query = "INSERT INTO supplier " + "(nama, kontak, alamat) " + "VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, supplier.getNamaSupplier());
            stmt.setString(2, supplier.getKontak());
            stmt.setString(3, supplier.getAlamat());
            stmt.executeUpdate();
            System.out.println("Insert Berhasil!");
        } catch (Exception e) {
            System.out.println("Insert gagal: " + e.getMessage());
        }
    }
}
