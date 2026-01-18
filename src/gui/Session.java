/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author ACER
 */

public class Session {
    private static int userId;
    private static String username;

    public static void setUser(int id, String uname) {
        userId = id;
        username = uname;
    }

    public static int getUserId() {
        return userId;
    }

    public static String getUsername() {
        return username;
    }
    
    public static void logout() {
        userId = -1;
        username = null;
    }
    
}