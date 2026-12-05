/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.network;

import business.enterprise.EnterpriseDirectory;

/**
 *Represents a network within the zoo ecosystem.
 *Each network contains an EnterpriseDirectory that manages the enterprises
 *TODO: Register the three concrete enterprises once they are developed
 * 
 * @author Tyrone Redmond II
 */
public class Network {
    private String name;
    private final int networkID;
    private static int counter = 1;
    private EnterpriseDirectory enterpriseDirectory;
    public Network(String name) {
        this.name = name;
        enterpriseDirectory = new EnterpriseDirectory();
        networkID = counter;
        counter++;
    }
    
    public int getNetworkID() {
        return networkID;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public EnterpriseDirectory getEnterpriseDirectory() {
        return enterpriseDirectory;
    }
    
    @Override
    public String toString() {
        return name;
    }
    
}
