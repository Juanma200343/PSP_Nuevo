package Tema2.BoletinSemáforos.ejercicio1.controller;

import java.util.concurrent.Semaphore;


import Tema2.BoletinSemáforos.ejercicio1.modelo.Cuenta;
import Tema2.BoletinSemáforos.ejercicio1.modelo.HiloCuenta;
import Tema2.BoletinSemáforos.ejercicio1.modelo.HiloCuentaSemaforo;
import Tema2.BoletinSemáforos.ejercicio1.modelo.SemaforoBinario;

public class GestionaCuenta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cuenta cuenta = new Cuenta(1000);
		Cuenta cuenta2 = new Cuenta(3000);

		Semaphore semaforo = new Semaphore(2);
		//SemaforoBinario semaforo = new SemaforoBinario();
		
		HiloCuentaSemaforo c1 = new HiloCuentaSemaforo(semaforo, cuenta, "Cuenta 1");
		HiloCuentaSemaforo c2 = new HiloCuentaSemaforo(semaforo, cuenta, "Cuenta 2");

		Thread h1 = new Thread(c1);
		Thread h2 = new Thread(c2);

		h1.start();
		h2.start();

	
	}

}
