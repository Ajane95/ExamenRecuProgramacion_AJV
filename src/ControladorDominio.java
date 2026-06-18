public class ControladorDominio extends NodoServidor{
    private int usuariosActivos;

    public ControladorDominio(String hostname, int ramAsignadaGB, int usuariosActivos) {
        super(hostname, ramAsignadaGB);
        this.usuariosActivos = usuariosActivos;
    }


    @Override
    public double procesamientoMaquina() {
        double sumaRam = this.ramAsignadaGB * 2;
        double sumaUsuarios = this.usuariosActivos * 0.5;
        return sumaRam + sumaUsuarios;
    }

    @Override
    public String rolEspecifico() {
        return "Usuarios activos: " + this.usuariosActivos;
    }
}
