/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication43;

import java.util.Scanner;

/**
 *
 * @author hp
 */
public class JavaApplication43 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        String s1 = "listen";
        String s2 = "silent";
        if(s1.length()!=s2.length()){
            System.out.println("not anagram");
            return;
        } 
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        int count =0;
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++){
                if(arr1[i]==arr2[j]){
                    count++;
                    arr2[j]='#';
                    break;
                }
            }
        }if(count==arr1.length){
            System.out.println("Anagram");
        }else{
            System.out.println("Not Anagram");
        }
            
        }
     
    }
    

