package vetor;

import java.util.Scanner;

public class numeros_pares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, qtdpares ;
        System.out.println("Quantos numeros voce vai digitar: ");
        n = sc.nextInt();
        int[] vetor = new int[n];
        for (int i = 0; i <n ; i++) {
            System.out.println("Digite um numero: ");
            vetor[i] = sc.nextInt();

        }
        System.out.println("\nNumeros PARES: ");
        qtdpares = 0;
        for (int i = 0; i <n ; i++) {
            if (vetor[i] % 2 ==0){
                System.out.printf("%d",vetor[i]);
                qtdpares++;

            }
        }
        System.out.printf("Quantidades de Pares = %d\n",qtdpares);
        sc.close();
    }
}
