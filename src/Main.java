import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static int[] originalArray;
    private static int[] workingArray;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Metrics metrics = new Metrics();
        Sorter sorter = new Sorter(metrics);

        int size = 10;
        String disposition = "Aleatório";
        generateData(size, disposition);

        while (true) {
            System.out.println("\n======= TRABALHO DE ESTRUTURA DE DADOS =======");
            System.out.println("Configuração Atual: Tamanho = " + size + " | Disposição = " + disposition);
            System.out.println("1. Escolher quantidade de valores (10, 100, 1000, 10000)");
            System.out.println("2. Escolher disposição inicial dos valores (Descendente / Aleatório)");
            System.out.println("3. Visualizar vetor (Antes da Ordenação)");
            System.out.println("4. Executar Algoritmo de Ordenação");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int option = scanner.nextInt();

            if (option == 0) {
                System.out.println("Encerrando programa...");
                break;
            }

            switch (option) {
                case 1:
                    System.out.print("Escolha o tamanho (10, 100, 1000, 10000): ");
                    int tempSize = scanner.nextInt();
                    if (tempSize == 10 || tempSize == 100 || tempSize == 1000 || tempSize == 10000) {
                        size = tempSize;
                        generateData(size, disposition);
                    } else {
                        System.out.println("Tamanho inválido!");
                    }
                    break;

                case 2:
                    System.out.println("1. Descendente (Decrescente)");
                    System.out.println("2. Aleatório");
                    System.out.print("Escolha a disposição: ");
                    int dispOpt = scanner.nextInt();
                    if (dispOpt == 1) {
                        disposition = "Descendente";
                    } else if (dispOpt == 2) {
                        disposition = "Aleatório";
                    } else {
                        System.out.println("Opção inválida!");
                    }
                    generateData(size, disposition);
                    break;

                case 3:
                    System.out.println("Vetor original (Antes de ordenar):");
                    printArray(originalArray);
                    break;

                case 4:
                    resetWorkingArray();
                    
                    System.out.println("\nEscolha o algoritmo:");
                    System.out.println("1. Insertion Sort (Grupo 1)");
                    System.out.println("2. Quick Sort (Grupo 2)");
                    System.out.println("3. Counting Sort (Grupo 3)");
                    System.out.print("Opção: ");
                    int algOpt = scanner.nextInt();

                    switch (algOpt) {
                        case 1:
                            sorter.insertionSort(workingArray);
                            break;
                        case 2:
                            sorter.quickSort(workingArray);
                            break;
                        case 3:
                            sorter.countingSort(workingArray);
                            break;
                        default:
                            System.out.println("Algoritmo inválido.");
                            continue;
                    }

                    System.out.println("\nVetor Ordenado:");
                    printArray(workingArray);
                    metrics.print();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }

    private static void generateData(int size, String disposition) {
        originalArray = new int[size];
        Random rand = new Random();

        if (disposition.equalsIgnoreCase("Descendente")) {
            for (int i = 0; i < size; i++) {
                originalArray[i] = size - i;
            }
        } else {
            for (int i = 0; i < size; i++) {
                originalArray[i] = rand.nextInt(size * 10);
            }
        }
        resetWorkingArray();
    }

    private static void resetWorkingArray() {
        workingArray = Arrays.copyOf(originalArray, originalArray.length);
    }

    private static void printArray(int[] arr) {
        if (arr.length > 100) {
            System.out.println("[" + arr[0] + ", " + arr[1] + ", ..., " + arr[arr.length - 1] + "] (Exibindo apenas limites devido ao tamanho de " + arr.length + ")");
        } else {
            System.out.println(Arrays.toString(arr));
        }
    }
}