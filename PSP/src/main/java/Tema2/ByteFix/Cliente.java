package ByteFix;

public class Cliente implements Runnable {
    private String nombre;
    private Local local;
    private Incidencia incidencia;

    public Cliente(String nombre, Local local, Incidencia incidencia) {
        this.nombre = nombre;
        this.local = local;
        this.incidencia = incidencia;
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

    public Incidencia getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(Incidencia incidencia) {
        this.incidencia = incidencia;
    }

    @Override
    public void run() {
        local.anadeIncidencias(this.incidencia);
    }
}
