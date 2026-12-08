/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.useraccount;

import business.employee.Employee;
import business.role.Role;
import java.util.ArrayList;

/**
 *
 * @author Tyrone Redmond II
 */
public class UserAccountDirectory {    
    private ArrayList<UserAccount> userAccountList;    
    public UserAccountDirectory() {
        userAccountList = new ArrayList<>();
    }
    
    public ArrayList<UserAccount> getUserAccountList() {
        return userAccountList;
    }
    
    //Create User Account
    public UserAccount createUserAccount(String username, String password, Employee employee, Role role) {
        
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()
                ||employee == null || role == null) {
            return null;
        }
        
        if (!checkIfUsernameIsUnique(username)) {
            return null;
        }
        
        UserAccount userAccount = new UserAccount();        
        userAccount.setUsername(username);
        userAccount.setPassword(password);
        userAccount.setEmployee(employee);
        userAccount.setRole(role);        
        userAccountList.add(userAccount);
        return userAccount;
    }
    
    //Read User Account
    public UserAccount findUserAccount(String username) {
        if (username == null) {
            return null;
        }
        for (UserAccount ua : userAccountList) {
            if (ua.getUsername() != null && ua.getUsername().equalsIgnoreCase(username)) {
                return ua;
            }
        }
        return null;
    }
    
    //Update User Account
    public boolean updateUserAccount(String username, String password, Role role) {
        
        UserAccount ua = findUserAccount(username);
        
        if (ua == null || password == null || password.isEmpty() || role == null) {
            return false;
        }
        
        ua.setPassword(password);
        ua.setRole(role);
        
        return true;
    }
    
    //Delete User Account
    public boolean deleteUserAccount(String username) {
        
        UserAccount ua = findUserAccount(username);
        
        if (ua == null) {
            return false;
        }
        
        userAccountList.remove(ua);
        
        return true;
    }
    
    //Authenticate User Account
    public UserAccount authenticateUser(String username,
            String password) {

        UserAccount ua = findUserAccount(username);

        if (ua != null && ua.getPassword().equals(password)) {
            return ua;
        }

        return null;
    }
    
    //Check Username Availlability
    public boolean checkIfUsernameIsUnique(String username) {
        
        return findUserAccount(username) == null; 
    }
}
    
