/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio14;

import javax.swing.JOptionPane;

/**
 *
 * @author Luiz
 */
public class Exercicio14 {

    public static void main(String[] args) {
       int an, aa, id;
       
       an = Integer.parseInt(JOptionPane.showInputDialog("Digite o Ano de Nascimento: "));
       aa = Integer.parseInt(JOptionPane.showInputDialog("Digite o Ano Atual: "));
       
       if (an < aa){
        id = aa - an;
           JOptionPane.showMessageDialog(null, id);
       }
    }
}
