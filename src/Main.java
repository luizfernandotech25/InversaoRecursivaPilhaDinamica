
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        StackDinamica pilha = new StackDinamica();

        int opcao;
        int valor;

        do {

            System.out.println("\n===== PILHA DINAMICA =====");
            System.out.println("1 - Empilhar elemento");
            System.out.println("2 - Desempilhar elemento");
            System.out.println("3 - Consultar topo");
            System.out.println("4 - Exibir pilha");
            System.out.println("5 - Inverter pilha");
            System.out.println("6 - Encerrar programa");
            System.out.print("Escolha uma opcao: ");

            if (!entrada.hasNextInt()) {
                System.out.println("Opcao invalida! Digite um numero.");
                entrada.nextLine();
                opcao = 0;
                continue;
            }

            opcao = entrada.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o numero para empilhar: ");

                    if (entrada.hasNextInt()) {
                        valor = entrada.nextInt();
                        pilha.push(valor);
                        System.out.println("Elemento " + valor + " empilhado com sucesso.");
                    } else {
                        System.out.println("Valor invalido! Digite um numero inteiro.");
                        entrada.nextLine();
                    }
                    break;

                case 2:
                    if (pilha.isEmpty()) {
                        System.out.println("Pilha vazia! Nao ha elementos para remover.");
                    } else {
                        valor = pilha.pop();
                        System.out.println("Elemento removido: " + valor);
                    }
                    break;

                case 3:
                    if (pilha.isEmpty()) {
                        System.out.println("Pilha vazia! Nao ha elemento no topo.");
                    } else {
                        System.out.println("Elemento no topo: " + pilha.top());
                    }
                    break;

                case 4:
                    pilha.imprimir();
                    break;

                case 5:
                    if (pilha.isEmpty()) {
                        System.out.println("A pilha esta vazia. Nada para inverter.");
                    } else {
                        pilha.inverter();
                        System.out.println("Pilha invertida com sucesso!");
                        pilha.imprimir();
                    }
                    break;

                case 6:
                    System.out.println("Encerrando o programa...");
                    pilha.liberar();
                    break;

                default:
                    System.out.println("Opcao invalida! Escolha uma opcao de 1 a 6.");
            }

        } while (opcao != 6);

        entrada.close();

        System.out.println("Programa encerrado.");
    }
}
