package model.estrutura;

public class No<String> {
    private String valor;
    private boolean BitR;
    private No<String> proximo;
    
    public No(String valor){
        this.proximo = proximo;
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;

    }
    public No<String> getProximo() {
        return proximo;
    }

    public void setProximo(No<String> proximo) {
        this.proximo = proximo;
    }
    
    public boolean getBitR(){
        return this.BitR;
    }
    
    public void referenciar(boolean BitR){
        this.BitR = BitR;
    }
}
