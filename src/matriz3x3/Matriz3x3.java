/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz3x3;

import java.lang.reflect.Array;

/**
 *
 * @author hscha
 */
public class Matriz3x3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Criando uma matriz
        int matriz[][] = new int [3][3];
        int somaD = 0;
        
        //Loop que desenha a matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = (int)(Math.random() * 10); //ATRIBUI NUMEROS ALEATORIOS NA MATRIZ
                System.out.print("[" + matriz[i][j] +"]");
            }
            System.out.println(""); //Espaço em branco para pular para próxima linha da matriz
        }
        //Loop que faz a soma na diagonal da esquerda para a direita
        for (int k = 0; k < matriz.length; k++) {
            somaD += matriz[k][k];
        }
        System.out.println("Soma diagonal: " + somaD);
    }
    
}
