import java.util.Scanner;

import static java.lang.Integer.MAX_VALUE;
import static java.lang.Integer.MIN_VALUE;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero, soma = 0;
        float qnt = 0;
        float media;
        int maior = MIN_VALUE;
        int menor = MAX_VALUE;
        int qntPar = 0,par,somaPar=0,mediaPar = 0;
        float qntImpar = 0;
        float porcentagemImpar = 0;


         do{
            System.out.println("Entre com um numero inteiro aleatorio: ");
            numero = scanner.nextInt();
            if(numero != 0) {
                soma += numero;
                qnt++;
            if(numero > maior) {
                maior = numero;
            }
            if(numero < menor && numero!=0) {
                menor = numero;
            }
            if(numero % 2 == 0 && numero!=0) {
                qntPar++;
                par = numero;
                somaPar += par;
                mediaPar = somaPar/qntPar;
            }
            if(numero % 2 == 1) {
                qntImpar++;
            }
            porcentagemImpar = (qntImpar/qnt) * 100;
            }
        }
        while (numero != 0);
        media = soma/qnt;
        System.out.println("Soma dos números: "+soma);
        System.out.println("Quantidade de números digitados: " + qnt);
        System.out.printf("Média dos numeros: %.2f ", media);
        System.out.println("\nMaior número: " + maior);
        System.out.println("Menor número: " + menor);
        System.out.println("Média dos números pares: " + mediaPar);
        System.out.println("Porcentagem de impares digitados: " + String.format("%.2f", porcentagemImpar)+"%");

        //Não considerei o "0" como um número digitado para as contas e resultados,
        // considerei como um "botão de saida"
    }
}