public class lista_duplamente {
    static class No {
        int valor;
        No proximo;
        No anterior;

        public No(int valor) {
            this.valor = valor;
        }
    }

    No inicio;
    No fim;


    public void inserirNo(int valor) {
        No novoNo = new No(valor);

        if(this.inicio == null) {
            this.inicio = fim = novoNo;
        } else {
            novoNo.anterior = fim;
            fim.proximo = novoNo;
            fim = novoNo;
        }
    }

    public void printAll() {
        if (this.inicio == null) {
            System.out.println("Lista vazia!");
        } else {
            No contador = inicio;
            while (contador != null) {
                System.out.println(contador.valor + "");
                contador = contador.proximo;
            }
        }
    }
}
