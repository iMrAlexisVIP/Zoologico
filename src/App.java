import java.util.ArrayList;
import java.util.Scanner;

public class App {
    final static Scanner SC= new Scanner(System.in);
    public static void main(String[] args) throws Exception {
       
        ArrayList<Aves> listaAves = new ArrayList<>();

        
        Aves aguila = new Aves("Águila Real", "Carne", "Ovipera", true);
        Aves pinguino = new Aves("Pingüino Emperador", "Pescado", "Ovípara", false);
        Aves colibri = new Aves("Colibrí", "Néctar", "Ovípara", true);

        listaAves.add(aguila);
        listaAves.add(pinguino);
        listaAves.add(colibri);

        ArrayList<Reptiles> listaReptiles = new ArrayList<>();

        
        Reptiles cocodrilo = new Reptiles("Cocodrilo del Nilo", "Carnívoro", "Ovípara", "Ríos y Pantanos");
        Reptiles iguana = new Reptiles("Iguana Verde", "Herbívoro", "Ovípara", "Selva Tropical");
        Reptiles tortuga = new Reptiles("Tortuga Galápagos", "Omnívoro", "Ovípara", "Islas/Terrestre");

        
        listaReptiles.add(cocodrilo);
        listaReptiles.add(iguana);
        listaReptiles.add(tortuga);

        ArrayList<Mamiferos> listaMamiferos = new ArrayList<>();

        
        Mamiferos humano = new Mamiferos("Humano", "Omnívora", "Vivípara", "Urbano/Global", true);
        Mamiferos leon = new Mamiferos("León", "Carnívora", "Vivípara", "Sabana", false);
        Mamiferos canguro = new Mamiferos("Canguro Rojo", "Herbívora", "Vivípara", "Estepas/Desierto", true);

        
        listaMamiferos.add(humano);
        listaMamiferos.add(leon);
        listaMamiferos.add(canguro);

        ArrayList<Animal> zoologico= new ArrayList<>();
        zoologico.add(leon);
        zoologico.add(humano);
        zoologico.add(canguro);
        zoologico.add(aguila);
        zoologico.add(pinguino);
        zoologico.add(colibri);
        zoologico.add(cocodrilo);
        zoologico.add(iguana);
        zoologico.add(tortuga);

        //MENU
        boolean seguir = true;
        while (seguir) {
        System.out.println("╔═════════════════════════════════════════╗");
        System.out.println("║        Bienvenido al Dicionario         ║");
        System.out.println("╠═════════════════════════════════════════╣");
        System.out.println("║   [1] Ver Zoologivo.                    ║");
        System.out.println("║   [2] Ver Aves.                         ║");
        System.out.println("║   [3] Ver Reptiles.                     ║");
        System.out.println("║   [4] Ver Mamiferos.                    ║");
        System.out.println("║   [5] Por alimentacion.                 ║");
        System.out.println("║   [6] Por reproduccion.                 ║");
        System.out.println("║   [7] Salir.                            ║");
        System.out.println("╚═════════════════════════════════════════╝\n");
        int opcion = SC.nextInt();
        SC.nextLine();
        switch (opcion) {
            case 1:
                for (Animal a : zoologico) {
            System.out.println(a.toString());
            System.out.println();
        }
                break;
            case 2:
                System.out.println("LISTA AVES");
                for (Animal a : zoologico) {
                    if (a instanceof Aves){
                        System.out.println(a.toString());
                        System.out.println();
                }
                    }
            
                break;
            case 3:
                 System.out.println("LISTA REPTILES");
                for (Reptiles a : listaReptiles) {
            System.out.println(a.toString());
            System.out.println();
        }
                break;
        case 4:
             System.out.println("LISTA MAMIFEROS");
                for (Mamiferos a : listaMamiferos) {
            System.out.println(a.toString());
            System.out.println();
        }
                break;
        case 5:
            System.out.println("Introduce un tipo de alimentacion");
            String alim= SC.nextLine();
            int count=0;
            

                break;
        case 7: 
        seguir=false;
                break;
        
            default:
                break;
        }
        }

    }
}
