import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        Gestor gestor = new Gestor();
        boolean salir = false;

        while(!salir){
            System.out.println("---MENÚ---");
            System.out.println("1. Desplegar Controlador de Dominio");
            System.out.println("2. Desplegar Servidor Virtual");
            System.out.println("3. Apagar Nodo");
            System.out.println("4. Ver Dashboard de Telemetría");
            System.out.println("5. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    System.out.println("Introduce el hostname: ");
                    String hostnameC = sc.nextLine();

                    System.out.println("Introduce la RAM requerida: ");
                    int ramC = sc.nextInt();

                    System.out.println("Introduce el número estimado de usuarios: ");
                    int numUsuariosC = sc.nextInt();
                    sc.nextLine();

                    try{
                        gestor.desplegar(new ControladorDominio(hostnameC,ramC,numUsuariosC));
                    }catch(CapacidadExcedidaException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Introduce el hostname: ");
                    String hostnameS = sc.nextLine();

                    System.out.println("Introduce la RAM requerida: ");
                    int ramS = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Introduce el tipo de sistema operativo: ");
                    String sistemaS = sc.nextLine();

                    try{
                        gestor.desplegar(new ServidorVirtual(hostnameS, ramS,sistemaS) );
                    }catch(CapacidadExcedidaException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Introduce el hostname: ");
                    String hostnameA = sc.nextLine();

                    try{
                        gestor.apagar(hostnameA);
                    }catch (ServidorApagadoException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    gestor.dashboardTelemetria();
                    break;
                case 5:
                    System.out.println("Desconectando...");
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
   }
}
