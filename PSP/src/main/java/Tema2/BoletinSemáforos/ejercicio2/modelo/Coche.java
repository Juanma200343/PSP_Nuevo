package Tema2.BoletinSemáforos.ejercicio2.modelo;

import java.util.concurrent.Semaphore;

public class Coche implements Runnable {
	
	private Semaphore semaforo;
	private String nombreHilo;
	
	public Coche(Semaphore semaforo,String nombreHilo) {
		super();
		this.semaforo = semaforo;
		this.nombreHilo = nombreHilo;
	}

	public void puedeRepostar(String nombreHilo) {
		System.out.println(nombreHilo + " puede repostar");
		try {
			Thread.currentThread().sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
		System.out.println(nombreHilo + " ha terminado de repostar");
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			semaforo.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Thread.currentThread().interrupt();
		}
		this.puedeRepostar(this.nombreHilo);
		semaforo.release();
	}
		
}


