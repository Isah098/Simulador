package Corrida;

public class Corrida {
    private Veiculo veiculo1;
    private Veiculo veiculo2;
    private int distancia;

    public Corrida(Veiculo veiculo1, Veiculo veiculo2, int distanciaMaxima) {
        this.veiculo1 = veiculo1;
        this.veiculo2 = veiculo2;
        this.distancia = distanciaMaxima;
    }

    public void iniciarCorrida() throws InterruptedException {
        System.out.println("===Iniciando a corrida!=== \n");

        while (veiculo1.getDistancia() < distancia && veiculo2.getDistancia() < distancia) {
            veiculo1.correr();
            veiculo2.correr();
            mostrarPista();
            Thread.sleep(300); 
        }
        mostrarResultado(); 
    }
    private void mostrarPista() {
        veiculo1.mostrar();
        veiculo2.mostrar();
        System.out.println("-".repeat(distancia));
    }
    private void mostrarResultado() {
        System.out.println("\n===== Resultado final =====");
        if (veiculo1.getDistancia() > veiculo2.getDistancia()) {
            System.out.println(veiculo1.getNome() + " venceu a corrida!");
        } else if (veiculo2.getDistancia() > veiculo1.getDistancia()) {
            System.out.println(veiculo2.getNome() + " venceu a corrida!");
        } else {
            System.out.println("Empate!");
        }
    }
}
