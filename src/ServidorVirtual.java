public class ServidorVirtual extends NodoServidor{
    private String tipoSistema;

    public ServidorVirtual(String hostname, int ramAsignadaGB, String tipoSistema) {
        super(hostname, ramAsignadaGB);
        this.tipoSistema = tipoSistema;
    }

    @Override
    public double procesamientoMaquina() {
        return this.ramAsignadaGB * 1.5;
    }

    @Override
    public String rolEspecifico() {
        return "Tipo de sistema utilizado: " + this.tipoSistema;
    }
}
