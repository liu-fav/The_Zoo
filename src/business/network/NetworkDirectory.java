/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.network;

import java.util.ArrayList;

/**
 *
 * @author ladyd
 */
public class NetworkDirectory {
    private ArrayList<Network> networkList;
    public NetworkDirectory() {
        networkList = new ArrayList<>();
    }
    
    public ArrayList<Network> getNetworkList() {
        return networkList;
    }
    
    //Create Network
    public Network createNetwork(String name) {
        
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        
        Network network = new Network(name);
        networkList.add(network);
        return network;
    }
    
    //Find Network by ID
    public Network findNetwork(int networkID) {
        for (Network network : networkList) {
            
            if (network.getNetworkID() == networkID) {
                return network;
            }
        }
        return null;
    }
    
    //Update Network
    public boolean updateNetwork(int networkID, String name) {
        Network network = findNetwork(networkID);
        
        if (network == null || name == null || name.trim().isEmpty()) {
            return false;
        }
        
        network.setName(name);
        return true;
    }
    
    //Delete Network
    public boolean deleteNetwork(int networkID) {
        Network network = findNetwork(networkID);
        
        if(network == null) {
            return false;
        }
        
        networkList.remove(network);
        return true;
    }
    
}
