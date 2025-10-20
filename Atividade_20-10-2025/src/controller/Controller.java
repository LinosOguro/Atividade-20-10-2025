package controller;

import model.estrutura.No;
import model.estrutura.SegundaChance;

public class Controller {
    public Controller(){
        super();
    }
    
    public void teste() throws Exception {
        SegundaChance fila = new SegundaChance();
        
        fila.enqueue("Endereco 01");
		fila.enqueue("Endereco 02");
		fila.enqueue("Endereco 03");
		fila.enqueue("Endereco 04");
		
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		fila.acessar("Endereco 02");
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		fila.acessar("Endereco 04");
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
    }
}
