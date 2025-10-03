public class Lista_encadeada {
    static class No{
        int valor;
        No proximo;

        No (int valor){
            this.valor = valor;
        }
    }

    private No inicio;
    private No fim;

    public Lista_encadeada(){
        this.inicio = null;
        this.fim = null;
    }

    public void inserirNoFim(int valor){
        No novo = new No(valor);

        if (inicio == null){
            inicio = fim = novo;
        } else {
            this.fim.proximo = novo;
            this.fim = novo;
        }
    }
}
