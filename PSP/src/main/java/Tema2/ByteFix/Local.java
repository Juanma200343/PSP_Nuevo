package ByteFix;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Local {
    private Semaphore semaphore;
    private ArrayList<Incidencia> incidencias;
    private int totalClientes;
    private int totalResueltas;

    public Local(int totalClientes) {
        this.semaphore = new Semaphore(5);
        this.incidencias = new ArrayList<Incidencia>();
        this.totalClientes = totalClientes;
        this.totalResueltas = 0;
    }

    public void anadeIncidencias(Incidencia incidencia) {
        try {
            semaphore.acquire();
            System.out.println("El cliente " + incidencia.getCliente() + " ha entrado al local");

            registrarYEsperar(incidencia);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println("Cliente " + incidencia.getCliente() + " sale del local (plaza libre)");
            semaphore.release();
        }
    }

    private synchronized void registrarYEsperar(Incidencia incidencia) throws InterruptedException {
        this.incidencias.add(incidencia);
        System.out.println("Cliente " + incidencia.getCliente() + ", incidencia enviada y esperando");
        notifyAll();

        while (!incidencia.isResuelta()) {
            wait();
        }
    }

    public synchronized Incidencia cogerIncidencia(String nombreTecnico) throws InterruptedException {
        Incidencia elegida = null;

        while (this.incidencias.isEmpty() && this.totalResueltas < this.totalClientes) {
            System.out.println(nombreTecnico + ", no hay incidencias (esperando...)");
            wait();
        }

        if (!this.incidencias.isEmpty()) {
            elegida = this.incidencias.remove(0);
            System.out.println(nombreTecnico + " ha recogido la incidencia de " + elegida.getCliente());
        }

        return elegida;
    }

    public synchronized void marcarComoResuelta(Incidencia incidencia, String nombreTecnico) {
        incidencia.setTecnico(nombreTecnico);
        incidencia.setResuelta(true);
        this.totalResueltas++;
        System.out.println(nombreTecnico + " ha resuelto la incidencia de " + incidencia.getCliente()
                + " (" + this.totalResueltas + "/" + this.totalClientes + ")");
        notifyAll();
    }

    public synchronized boolean quedanIncidencias() {
        boolean quedan = (this.totalResueltas < this.totalClientes);
        return quedan;
    }
}