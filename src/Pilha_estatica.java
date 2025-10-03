public class Pilha_estatica {
    private int topo;
    private int dados[];

    public String cheia() {
        if (this.topo == this.dados.length - 1) {
            return "A pilha está cheia";
        } else {
            return "A pilha está vazia";
        }
    }

    public void inserir (int valor){
        if (this.topo == dados.length - 1) {
            System.out.println("pilha cheia");
        } else {
            this.topo += 1;
            this.dados[topo] = valor;
            System.out.println("valor inserido");
        }
    }

    public int remover () {
        if (this.topo == -1){
            System.out.println("pilha vazia");
            return 0;
        } else {
            System.out.println("topo removido" + this.topo);
            this.topo -= 1;
            return topo + 1;
        }
    }
}
