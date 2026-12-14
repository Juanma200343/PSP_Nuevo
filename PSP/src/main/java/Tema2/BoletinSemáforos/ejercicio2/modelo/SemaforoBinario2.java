package Tema2.BoletinSemáforos.ejercicio2.modelo;

public class SemaforoBinario2 {
	
private boolean estaLibre;
	
	public SemaforoBinario2() {
		estaLibre = true;
	}
	
	public synchronized void adquirir() throws InterruptedException {
		while (!estaLibre) {
			wait();
		}
		estaLibre = false;
	}
	public synchronized void liberar() {
		estaLibre = true;
		notifyAll(); 
	}

}
