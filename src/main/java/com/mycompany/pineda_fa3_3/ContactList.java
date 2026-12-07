// Erinn Aemery A. Pineda
// 10 - Electron
// Feb 3, 2026

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pineda_fa3_3;

/**
 *
 * @author erinn pineda
 */
import javax.swing.JOptionPane;
public class ContactList {
    public static void main (String[]args){
        //INITIALIZATIONS
        String sizeString;
        int size;

        try{
            //ARRAY SIZE INPUT
            sizeString = JOptionPane.showInputDialog(null, "Enter number of contacts to be stored: " , "Array size" , JOptionPane.INFORMATION_MESSAGE);
            size = Integer.parseInt(sizeString);
            
            int[][] contacts = new int[size][size];
            
            JOptionPane.showMessageDialog(null, "Array created successfully with size " + size, "Success", JOptionPane.INFORMATION_MESSAGE);
            
            //CONTACTS INPUT
            for (int i=0; i<size; i++){
                for (int j=0; j<2; j++){
                    contacts[i][j]= Integer.parseInt(JOptionPane.showInputDialog(null,"Enter contact for element [" + (i+1) + "]: ","Array Element Input", JOptionPane.QUESTION_MESSAGE));
                }
            }
            
            //CHECKING FOR DUPLICATE EMAILS
            for (int i=0; i<size; i++){
                for (int j=i+1; j<size; j++){
                    if(contacts[i] == contacts [j]) {
                        throw new DuplicateEmailsException("There should be no duplicate emails.");
                    }
                }
            }
            
            String message = "Array created." + "Successfully!" + "\n\nContact List: \n";
            
            //CONTACT LIST OUTPUT
            for (int i = 0 ; i < contacts.length; i++){
                message +="Contact " + i + ": " + contacts[i][i] + "\n";
            }
            
            JOptionPane.showMessageDialog(null, message, "Success", JOptionPane.INFORMATION_MESSAGE);
        }
        
        //EXCEPTIONS
        catch(NegativeArraySizeException |NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Array was not created.\nPlease enter a non-negative numeric value.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (DuplicateEmailsException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
