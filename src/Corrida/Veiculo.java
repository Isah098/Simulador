package Corrida;
import java.util.Random;
public class Veiculo {
	
	private	String nome;
	private	int velocidade;
	private	int distancia;
	private char simbolo;
	private Random random;  
	
	
	
	public Veiculo(String nome) {
		this.nome= nome;
		this.velocidade = 0;
		this.distancia = 0;
		this.random = new Random();
		
	}
	
	public void correr() {
	    this.velocidade = random.nextInt(3) + 1;
	    this.distancia += this.velocidade;
	}




	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public int getVelocidade() {
		return velocidade;
	}



	public void setVelocidade(int velocidade) {
		this.velocidade = velocidade;
	}
	
	
	 public void mostrar() {
	        for (int i = 0; i < distancia; i++) {
	            System.out.print(" ");
	        }
	        System.out.println("#");
	    }

	public int getDistancia() {
		return distancia;
	}
	
	

	
}

