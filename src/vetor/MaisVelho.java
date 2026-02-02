package vetor;

import java.util.Locale;
import java.util.Scanner;

public class MaisVelho {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas serão digitadas? ");
        int n = sc.nextInt();
        sc.nextLine(); // limpa o buffer

        String[] nomes = new String[n];
        int[] idades = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("Dados da %dª pessoa:%n", i + 1);

            System.out.print("Nome: ");
            nomes[i] = sc.nextLine();

            System.out.print("Idade: ");
            idades[i] = sc.nextInt();
            sc.nextLine(); // limpa o buffer
        }

        int maiorIdade = idades[0];
        int posicaoMaior = 0;

        for (int i = 1; i < n; i++) {
            if (idades[i] > maiorIdade) {
                maiorIdade = idades[i];
                posicaoMaior = i;
            }
        }

        System.out.println("PESSOA MAIS VELHA: " + nomes[posicaoMaior]);

        sc.close();
    }
}
