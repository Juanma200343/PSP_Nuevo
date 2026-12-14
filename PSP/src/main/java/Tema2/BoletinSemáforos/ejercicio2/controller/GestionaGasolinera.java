package Tema2.BoletinSemáforos.ejercicio2.controller;

import java.util.concurrent.Semaphore;


import Tema2.BoletinSemáforos.ejercicio2.modelo.Coche;

public class GestionaGasolinera {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Semaphore semaforo = new Semaphore(3);
		Coche c = new Coche(semaforo,"Coche 1");
		Coche c2 = new Coche(semaforo,"Coche 2");
		Coche c3 = new Coche(semaforo,"Coche 3");
		Coche c4 = new Coche(semaforo,"Coche 4");
		Coche c5 = new Coche(semaforo,"Coche 5");

		Thread h1 = new Thread(c);
		h1.start();
		
		Thread h2 = new Thread(c2);
		h2.start();
		
		Thread h3 = new Thread(c3);
		h3.start();
		
		Thread h4 = new Thread(c4);
		h4.start();
		
		Thread h5 = new Thread(c5);
		h5.start();
	}

}
