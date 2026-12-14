package Tema2.ExamenPruebaHilos.modelo;


public class Mecanico implements Runnable{
	
	



	@Override
	public void run() {
		
		try {
			Thread.currentThread().sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Thread.currentThread().interrupt();

		}
		// TODO Auto-generated method stub
		
	}

}
