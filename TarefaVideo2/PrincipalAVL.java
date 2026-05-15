import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

public class PrincipalAVL {
    public static void main(String[] args) {
        ArvoreAVL arvore = new ArvoreAVL();
        Random random = new Random();
        ArrayList<Integer> numerosInseridos = new ArrayList<>();

        System.out.println("--- 1. SORTEANDO E INSERINDO 100 NÚMEROS (-500 a 500) ---");
        while (numerosInseridos.size() < 100) {
            // Gera número entre -500 e 500
            int num = random.nextInt(1001) - 500; 
            
            if (!numerosInseridos.contains(num)) {
                numerosInseridos.add(num);
                arvore.inserir(num);
            }
        }
        System.out.println("100 números inseridos com sucesso!\n");

        System.out.println("--- 2. VERIFICANDO A ÁRVORE ---");
        boolean ehAVL = arvore.verificarSeEhAVL(arvore.raiz);
        System.out.println("A estrutura gerada CONTINUA sendo uma árvore AVL? " + (ehAVL ? "SIM!" : "NÃO!"));

        System.out.println("\n--- 3. IMPRIMINDO NÓS E FATORES DE BALANCEAMENTO ---");
        arvore.imprimirInOrdem(arvore.raiz);

        System.out.println("\n--- 4. REMOVENDO 20 NÚMEROS ALEATÓRIOS ---");
        Collections.shuffle(numerosInseridos); // Embaralha para escolher aleatórios
        System.out.print("Removidos: ");
        for (int i = 0; i < 20; i++) {
            int alvo = numerosInseridos.get(i);
            System.out.print(alvo + " ");
            arvore.remover(alvo);
        }
        System.out.println("\n\n20 números removidos com sucesso!\n");

        System.out.println("--- 5. VERIFICANDO A ÁRVORE NOVAMENTE ---");
        boolean ehAVLAposRemocao = arvore.verificarSeEhAVL(arvore.raiz);
        System.out.println("A estrutura resultante CONTINUA sendo uma árvore AVL? " + (ehAVLAposRemocao ? "SIM!" : "NÃO!"));

        System.out.println("\n--- 6. IMPRIMINDO NÓS E FATORES RESTANTES ---");
        arvore.imprimirInOrdem(arvore.raiz);
    }
}