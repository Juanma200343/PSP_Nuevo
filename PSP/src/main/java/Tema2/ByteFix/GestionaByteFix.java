package ByteFix;

import java.util.ArrayList;

public class GestionaByteFix {
    public static void main(String[] args) {
        int totalClientes = 20;
        Local taller = new Local(totalClientes);

        Tecnicos t1Junior = new Tecnicos("Técnico Junior", taller, 3000);
        Tecnicos t2Senior = new Tecnicos("Técnico Senior", taller, 1500);

        Thread hiloJunior = new Thread(t1Junior);
        Thread hiloSenior = new Thread(t2Senior);

        hiloJunior.start();
        hiloSenior.start();

        ArrayList<Thread> hilosClientes = new ArrayList<Thread>();
        for (int i = 1; i <= totalClientes; i++) {
            String nombreCliente = "cliente" + i;
            Incidencia incidencia = new Incidencia(nombreCliente, "Pantalla rota");
            Cliente cliente = new Cliente(nombreCliente, taller, incidencia);

            Thread hiloCliente = new Thread(cliente);
            hilosClientes.add(hiloCliente);
            hiloCliente.start();
        }

        try {
            for (int i = 0; i < hilosClientes.size(); i++) {
                hilosClientes.get(i).join();
            }
            hiloJunior.join();
            hiloSenior.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("El técnico junior ha reparado: " + t1Junior.getIncidenciasResueltas()
                + " y el técnico senior ha reparado: " + t2Senior.getIncidenciasResueltas());
    }
}