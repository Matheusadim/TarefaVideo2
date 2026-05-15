public class ArvoreAVL {
    NoAVL raiz;

    // Retorna a altura do nó
    private int altura(NoAVL no) {
        if (no == null) return 0;
        return no.altura;
    }

    // Calcula o Fator de Balanceamento (Esquerda - Direita)
    private int fatorBalanceamento(NoAVL no) {
        if (no == null) return 0;
        return altura(no.esquerda) - altura(no.direita);
    }

    // Atualiza a altura do nó baseado nos filhos
    private void atualizarAltura(NoAVL no) {
        no.altura = Math.max(altura(no.esquerda), altura(no.direita)) + 1;
    }

    // Rotação Simples à Direita
    private NoAVL rotacaoDireita(NoAVL y) {
        NoAVL x = y.esquerda;
        NoAVL T2 = x.direita;

        x.direita = y;
        y.esquerda = T2;

        atualizarAltura(y);
        atualizarAltura(x);

        return x;
    }

    // Rotação Simples à Esquerda
    private NoAVL rotacaoEsquerda(NoAVL x) {
        NoAVL y = x.direita;
        NoAVL T2 = y.esquerda;

        y.esquerda = x;
        x.direita = T2;

        atualizarAltura(x);
        atualizarAltura(y);

        return y;
    }

    // Método de Inserção
    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private NoAVL inserirRecursivo(NoAVL no, int valor) {
        // 1. Inserção normal de BST
        if (no == null) return new NoAVL(valor);

        if (valor < no.valor) {
            no.esquerda = inserirRecursivo(no.esquerda, valor);
        } else if (valor > no.valor) {
            no.direita = inserirRecursivo(no.direita, valor);
        } else {
            return no; // Valores duplicados não são permitidos
        }

        // 2. Atualiza a altura
        atualizarAltura(no);

        // 3. Verifica o balanceamento
        int balanceamento = fatorBalanceamento(no);

        // Casos de Desbalanceamento
        // Esquerda-Esquerda (LL)
        if (balanceamento > 1 && valor < no.esquerda.valor)
            return rotacaoDireita(no);

        // Direita-Direita (RR)
        if (balanceamento < -1 && valor > no.direita.valor)
            return rotacaoEsquerda(no);

        // Esquerda-Direita (LR)
        if (balanceamento > 1 && valor > no.esquerda.valor) {
            no.esquerda = rotacaoEsquerda(no.esquerda);
            return rotacaoDireita(no);
        }

        // Direita-Esquerda (RL)
        if (balanceamento < -1 && valor < no.direita.valor) {
            no.direita = rotacaoDireita(no.direita);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    // Método de Remoção
    public void remover(int valor) {
        raiz = removerRecursivo(raiz, valor);
    }

    private NoAVL removerRecursivo(NoAVL no, int valor) {
        // 1. Remoção padrão de BST
        if (no == null) return no;

        if (valor < no.valor) {
            no.esquerda = removerRecursivo(no.esquerda, valor);
        } else if (valor > no.valor) {
            no.direita = removerRecursivo(no.direita, valor);
        } else {
            // Nó com um ou nenhum filho
            if ((no.esquerda == null) || (no.direita == null)) {
                NoAVL temp = null;
                if (temp == no.esquerda) temp = no.direita;
                else temp = no.esquerda;

                if (temp == null) {
                    no = null;
                } else {
                    no = temp;
                }
            } else {
                // Nó com dois filhos: pega o sucessor (menor da direita)
                NoAVL temp = minimoValorNo(no.direita);
                no.valor = temp.valor;
                no.direita = removerRecursivo(no.direita, temp.valor);
            }
        }

        if (no == null) return no;

        // 2. Atualiza a altura
        atualizarAltura(no);

        // 3. Verifica o balanceamento
        int balanceamento = fatorBalanceamento(no);

        // LL
        if (balanceamento > 1 && fatorBalanceamento(no.esquerda) >= 0)
            return rotacaoDireita(no);

        // LR
        if (balanceamento > 1 && fatorBalanceamento(no.esquerda) < 0) {
            no.esquerda = rotacaoEsquerda(no.esquerda);
            return rotacaoDireita(no);
        }

        // RR
        if (balanceamento < -1 && fatorBalanceamento(no.direita) <= 0)
            return rotacaoEsquerda(no);

        // RL
        if (balanceamento < -1 && fatorBalanceamento(no.direita) > 0) {
            no.direita = rotacaoDireita(no.direita);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    private NoAVL minimoValorNo(NoAVL no) {
        NoAVL atual = no;
        while (atual.esquerda != null) atual = atual.esquerda;
        return atual;
    }

    // Verifica se a árvore atende aos critérios AVL (Fator entre -1 e 1)
    public boolean verificarSeEhAVL(NoAVL no) {
        if (no == null) return true;
        
        int fb = fatorBalanceamento(no);
        if (Math.abs(fb) > 1) return false;
        
        return verificarSeEhAVL(no.esquerda) && verificarSeEhAVL(no.direita);
    }

    // Imprime em Ordem mostrando Valor e Fator de Balanceamento
    public void imprimirInOrdem(NoAVL no) {
        if (no != null) {
            imprimirInOrdem(no.esquerda);
            System.out.printf("Valor: %4d | Fator de Balanceamento: %2d\n", no.valor, fatorBalanceamento(no));
            imprimirInOrdem(no.direita);
        }
    }
}