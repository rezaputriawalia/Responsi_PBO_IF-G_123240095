/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Supplier.DAOSupplier;
import Model.Supplier.ModelSupplier;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Lab Informatika
 */
public class SupplierController {
    DAOSupplier dao = new DAOSupplier() {
        @Override
        public List<ModelSupplier> getAll() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public List<ModelSupplier> search(String keyword) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public void delete(int id) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public void update(ModelSupplier supplier) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    };
    
    public boolean tambahSupplier(String namaSuppplier, String kontak, String alamat){
        if (namaSuppplier.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama supplier tidak boleh kosong!");
            return false;
        }
        if (kontak.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kontak tidak boleh kosong!");
            return false;
        }
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Alamat tidak boleh kosong!");
            return false;
        }
        ModelSupplier supplier = new ModelSupplier();
        supplier.setNamaSupplier(namaSuppplier);
        supplier.setKontak(kontak);
        supplier.setAlamat(alamat);
        dao.update(supplier);
        return true;
    }
    
    public void hapusBarang(int id){
        dao.delete(id);
    }
    
    public boolean updateBarang(int id, String namaBarang, String kategori, int stok, String status){
        if (namaBarang.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama barang tidak boleh kosong!");
            return false;
        }
        if (kategori.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kategori tidak boleh kosong!");
            return false;
        }
        if (stok < 0) {
            JOptionPane.showMessageDialog(null, "Stok tidak boleh negatif!");
            return false;
        }
        ModelSupplier supplier = new ModelSupplier();
        supplier.setId(id);
        supplier.setNamaSupplier(namaBarang);
        supplier.setKontak(kategori);
        dao.update(supplier);
        return true;
    }
}
