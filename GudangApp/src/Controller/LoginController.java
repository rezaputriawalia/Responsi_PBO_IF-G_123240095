/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author Lab Informatika
 */
public class LoginController {
    public boolean validateLogin(String username, String password){
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return username.equals("admin") && password.equals("admin123");
    }
    
    public String getErrorMessage(String username, String password){
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            return "Field tidak boleh kosong!";
        }
        return "Username atau Password Salah!";
    }
}
