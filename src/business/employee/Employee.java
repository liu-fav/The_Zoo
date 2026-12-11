/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.employee;

/**
 *
 * @author Tyrone Redmond II
 */
public class Employee {
    
    private String name;
    private String email;
    private int age;    
    private final int id;
    private static int count = 1;
    
    public Employee() {
        id = count;
        count++;
    }
    
    public int getId() {
        return id;
    }  
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email= email;
    }
    
    public String getEmail() {
        return email;
    }
    
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return name;
    }
    
}
