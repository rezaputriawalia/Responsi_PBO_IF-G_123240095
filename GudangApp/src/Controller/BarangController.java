/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import javax.swing.JOptionPane;
import Model.Barang.DAOBarang;
import Model.Barang.ModelBarang;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class BarangController {
    DAOBarang dao = new DAOBarang() {
        @Override
        public List<ModelBarang> getAll() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public List<ModelBarang> search(String keyword) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public void delete(int id) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public void update(ModelBarang barang) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    };
    
    public boolean tambahBarang(String namaBarang, String kategori, int stok, String status){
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
        ModelBarang barang = new ModelBarang();
        barang.setNamaBarang(namaBarang);
        barang.setKategori(kategori);
        barang.setStok(stok);
        dao.update(barang);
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
        ModelBarang barang = new ModelBarang();
        barang.setId(id);
        barang.setNamaBarang(namaBarang);
        barang.setKategori(kategori);
        barang.setStok(stok);
        dao.update(barang);
        return true;
    }
}
