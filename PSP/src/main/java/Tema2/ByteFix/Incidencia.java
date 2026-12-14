package ByteFix;

public class Incidencia {
    private String cliente;
    private String descripcion;
    private String tecnico;
    private boolean resuelta;

    public Incidencia(String cliente, String descripcion) {
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.resuelta = false;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTecnico() {
        return tecnico;
    }

    public void setTecnico(String tecnico) {
        this.tecnico = tecnico;
    }

    public boolean isResuelta() {
        return resuelta;
    }

    public void setResuelta(boolean resuelta) {
        this.resuelta = resuelta;
    }
}