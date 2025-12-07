/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Gabriel Torres
 */
public class Solution {
    
    public Solution() {
        
    }
    
    public boolean metodoCandido(int x, int k) {
        boolean primo = true;
        StringBuilder numeroStr = new StringBuilder();
        for (int i = 0; i < k; i++) {
            numeroStr.append(x);
        }
        long numUnido = Long.parseLong(numeroStr.toString());

        if (numUnido <= 1) return false;
        
        for(long i = 2; i<numUnido; i++) {
            if (numUnido%i == 0) {
                primo = false;
            }
        }
        
        return primo;
    }
    
  
    
    public boolean metodoOptimo(int x, int k) {
        if (x==1){
            return k == 2;
        } 
        
        if (k>1) {
            return false;
        } else {
            for(int i = 2; i*i<=x; i++) {
                if (x%i == 0) {
                    return false;
                }
            }
            return true;
        }
    }
    
  
}
