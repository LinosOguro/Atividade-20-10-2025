package model.estrutura;

import java.lang.Exception;
import model.estrutura.No;

public class SegundaChance {
    private No<String> inicio = null;
    private No<String> ultimo = null;
    
    public void acessar(String valor) throws IllegalArgumentException {
        if (this.inicio == null){
            throw new IllegalArgumentException("Lista vazia");
        }
        
        No<String> buffer = this.inicio;
        
        do{
            if (buffer.getValor() == valor){
                buffer.referenciar(true);
                System.out.println("Endereço: " + buffer.getValor() + " acessado!");
                break;
            }
            buffer = buffer.getProximo();
        } while (buffer != null);
        
        if (buffer == null)
            throw new IllegalArgumentException("Não foi possível localizar o endereço " + valor);
    }
    
    public void enqueue(String valor){
        No<String> novo = new No<>(valor);
        if (this.inicio == null){
            this.inicio = novo;
        } else {
            this.ultimo.setProximo(novo);
        }
        this.ultimo = novo;
        novo.referenciar(true);
        System.out.println("Endereço adicionado: " + novo.getValor());
    }
    
    public void dequeue() throws IllegalArgumentException {
        if (this.inicio == null){
            throw new IllegalArgumentException("Fila vazia.");
        }
        
        No<String> primeiro = this.inicio;
        this.inicio = primeiro.getProximo();
        
        if (primeiro.getBitR() == true){
            this.ultimo.setProximo(primeiro);
            this.ultimo = primeiro;
            primeiro.referenciar(false);
            primeiro.setProximo(null);
            System.out.println(">>>" + primeiro.getValor() + " foi movido para o final da fila.");
        } else {
            primeiro.setProximo(null);
            System.out.println(">>> No removido: " + primeiro.getValor());
            primeiro.setValor(null);
        }
    }
}
