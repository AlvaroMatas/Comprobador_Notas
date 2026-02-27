import java.util.Scanner;

public class notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double[] notas = new double[20];
        int cantidad_notas = 0;

        while (true){
            System.out.println("----NOTAS----");
            System.out.println("1. Ingresar nota");
            System.out.println("2. Mostrar notas");
            System.out.println("3. Calcular media");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();

            if (opcion == 1){
                cantidad_notas = añadirNota(notas, cantidad_notas, sc);
            }else if (opcion == 2){
                verNotas(notas, cantidad_notas);
            }else if (opcion == 3){
                calcularMedia(notas, cantidad_notas);
            }else if (opcion == 4){
                System.out.println("Saliendo del programa.......");
                break;
            }
        }
    }

    public static int añadirNota(double[] notas, int cantidad_notas, Scanner sc){
        if (cantidad_notas > 20){
            System.out.println("No se pueden añadir más notas");
            return cantidad_notas;
        }else {
            System.out.print("Introduzca la nota: ");
            double nota = sc.nextDouble();
            if ((nota > 10) || (nota < 0)){
                System.out.println("La nota tiene que estar entre 0 y 10");
                return cantidad_notas;
            }else{
                notas[cantidad_notas] = nota;
                cantidad_notas++;
                return cantidad_notas;
            }
        }
    }

    public static void verNotas(double[] notas, int cantidad_notas){
        if (cantidad_notas == 0){
            System.out.println("No hay notas añadidas");
            return;
        }else{
            for (int i = 0; i < cantidad_notas; i++){
                System.out.println("Nota " + (i + 1) + ": " + notas[i]);
            }
        }
    }

    public static void calcularMedia(double[] notas, int cantidad_notas){
        if (cantidad_notas == 0){
            System.out.println("No hay notas");
            return;
        }else{
            double suma = 0;
            for (int i = 0; i < cantidad_notas; i++){
                suma += notas[i];
            }

            double media = suma/cantidad_notas;
            System.out.println("La media de notas es: " + media);
        }
    }


}
