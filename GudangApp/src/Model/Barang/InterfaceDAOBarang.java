/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Barang;

import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public interface InterfaceDAOBarang {
    public void insert(ModelBarang barang);
    public List<ModelBarang>getAll();
    public List<ModelBarang>search(String keyword);
    public void delete(int id);
    public void update(ModelBarang barang);
}
