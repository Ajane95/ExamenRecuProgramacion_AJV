import java.util.ArrayList;

public class Gestor {
    public static final int RAM_MAXIMA_CLUSTER = 512;

    private ArrayList<NodoServidor> listaNodoServidor;

    public Gestor() {
        this.listaNodoServidor = new ArrayList<>();
    }

    public void desplegar(NodoServidor n) throws CapacidadExcedidaException{
        double sumaRams = n.getRamAsignadaGB();

        for(NodoServidor nodo: listaNodoServidor){
            sumaRams += nodo.getRamAsignadaGB();
        }
        if(sumaRams > RAM_MAXIMA_CLUSTER){
            throw new CapacidadExcedidaException("Este nodo sobrepasa la RAM total disponible en el clúster");
        }
        listaNodoServidor.add(n);
    }

    public void apagar(String hostname){
        boolean borradoExitoso = listaNodoServidor.removeIf(n -> n.getHostname().equalsIgnoreCase(hostname));
        if(!borradoExitoso){
            throw new ServidorApagadoException("Servidor apagado");
        }
    }

    public void dashboardTelemetria(){
        double sumaRams = 0;
        for(NodoServidor nodo: listaNodoServidor){
            sumaRams += nodo.getRamAsignadaGB();
            double sumaCarga = nodo.procesamientoMaquina();
            System.out.println("Hostname:  " + nodo.getHostname() + " | Detalle de rol o usuarios activos: " + nodo.rolEspecifico() + " | Carga de procesamiento: " + sumaCarga);
        }
        System.out.println("RAM consumida actualmente en el clúster: " + sumaRams + "GB");
    }
}
