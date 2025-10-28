package Corrida;

public class app {

	public static void main(String[] args) throws InterruptedException {
		
		 Veiculo carro1 = new Carro1("Carro 1");
	     Veiculo carro2 = new Carro1("Carro 2");

	     Corrida corrida = new Corrida(carro1, carro2, 50);
	     corrida.iniciarCorrida();
	    
		
		
		

	}

}
