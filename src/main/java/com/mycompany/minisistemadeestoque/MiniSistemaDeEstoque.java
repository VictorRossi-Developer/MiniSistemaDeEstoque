/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.minisistemadeestoque;

/**
 *
 * @author Victor
 */
import java.util.Scanner;
import java.text.DecimalFormat;

public class MiniSistemaDeEstoque {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        String[][] matriz = new String[3][4];

        for (int i = 0; i < 3; i++) {
            System.out.print("Produto: ");
            matriz[i][0] = scanner.nextLine();

            System.out.print("Quantidade: ");
            matriz[i][1] = scanner.nextLine();

            System.out.print("Preço: ");
            matriz[i][2] = scanner.nextLine();

            double qtd = Double.parseDouble(matriz[i][1]);
            double preco = Double.parseDouble(matriz[i][2]);
            double total = qtd * preco;

            matriz[i][3] = df.format(total);
        }

        System.out.println("\nProduto\t\tQuantidade\tPreço\tValor Total");
        for (int i = 0; i < 3; i++) {
            System.out.println(
                    matriz[i][0] + "\t\t"
                    + matriz[i][1] + "\t\t"
                    + matriz[i][2] + "\t"
                    + matriz[i][3]
            );
        }

        scanner.close();
    }
}
