package biblioteca.pilhainteiros;

public class Pilha {
	
	private No topo;
	private int tamanho;
	
	public Pilha() {
		topo = null;
		tamanho = 0;
	}
	
	public boolean isEmpty() {
		return topo == null;
	}
	
	public int size() {
		return tamanho;
	}
	
	public void push (int valor) {
		No novoNo = new No();
		novoNo.dado = valor;
		novoNo.proximo = topo;
		topo = novoNo;
		tamanho ++;
	}
	
	public int pop () throws Exception {
		if (isEmpty()) {
			throw new Exception("Pilha Vazia");
		}
		int valor = topo.dado;
		topo = topo.proximo;
		tamanho--;
		return valor;
	}
	
	public int top() throws Exception {
		if (isEmpty()) {
			throw new Exception ("Pilha Vazia");
		}
		return topo.dado;
	}
	
	public int max() throws Exception {
	    if (isEmpty()) {
	        throw new Exception("Pilha vazia! Não há valor máximo.");
	    }

	    //PILHA AUX
	    Pilha aux = new Pilha();
	    int maior = Integer.MIN_VALUE; 

	    // DESEMPILHA A ORIGINAL PARA ENCONTRAR O NÚMERO MAIOR
	    while (!this.isEmpty()) {
	        int valorAtual = this.pop();
	        
	        if (valorAtual > maior) {
	            maior = valorAtual;
	        }
	        
	        //GUARDA O VALOR
	        aux.push(valorAtual);
	    }

	    //EMPILHA NOVAMENTE
	    while (!aux.isEmpty()) {
	        this.push(aux.pop());
	    }

	    return maior;
	}
}