/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.employee;

import java.util.ArrayList;

/**
 *
 * @author Tyrone Redmond II
 */
public class EmployeeDirectory {
    
    private ArrayList<Employee> employeeList;
    
    public EmployeeDirectory() {
        employeeList = new ArrayList<>();
    }
    
    public ArrayList<Employee> getEmployeeList() {
        return employeeList;
    }
    //Create Employee
    public Employee createEmployee(String name, String email, int age) {
        Employee employee = new Employee();
        
        employee.setName(name);
        employee.setEmail(email);
        employee.setAge(age);
        employeeList.add(employee);
        return employee;
    }
    //Read
    public Employee findEmployee(int id) {
        
        for (Employee employee : employeeList) {
            
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
    //Update
    public boolean updateEmployee(int id, String name, String email, int age) {
        Employee employee = findEmployee(id);
        
        if (employee == null) {
            return false;
        }
        employee.setName(name);
        employee.setEmail(email);
        employee.setAge(age);
        return true;        
    }
    
    //Delete
    public boolean deleteEmployee(int id) {        
        Employee employee = findEmployee(id);
        
        if (employee == null) {
            return false;
        }
        
        employeeList.remove(employee);
        return true;
    }
    
    
}
