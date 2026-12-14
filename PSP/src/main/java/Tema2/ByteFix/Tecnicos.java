package ByteFix;

public class Tecnicos implements Runnable {
    private String nombre;
    private Local local;
    private int tiempo;
    private int incidenciasResueltas;

    public Tecnicos(String nombre, Local local, int tiempo) {
        this.nombre = nombre;
        this.local = local;
        this.tiempo = tiempo;
        this.incidenciasResueltas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public int getIncidenciasResueltas() {
        return incidenciasResueltas;
    }

    public void setIncidenciasResueltas(int incidenciasResueltas) {
        this.incidenciasResueltas = incidenciasResueltas;
    }

    @Override
    public void run() {
        try {
            while (local.quedanIncidencias()) {
                Incidencia inc = local.cogerIncidencia(this.nombre);

                if (inc != null) {
                    Thread.sleep(this.tiempo);
                    local.marcarComoResuelta(inc, this.nombre);
                    this.incidenciasResueltas++;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}