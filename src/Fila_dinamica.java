public class Fila_dinamica {
    static class No{
        int valor;
        No proximo;

        No (int valor){
            this.valor = valor;
        }
    }

    private No frente; //inicio
    private No tras; //fim
    private int tamanho;

    public int removerNo(){
        if (frente == null){
            throw new IllegalStateException("Fila vazia");
        } else {
            int valor = this.frente.valor;
            frente = this.frente.proximo;
            if (frente == null){
                tras = null;
            }
            return valor;

        }
    }
}
