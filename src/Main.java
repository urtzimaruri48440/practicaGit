import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void mostrarMenu() throws Exception{
        System.out.println("\nMenú:");
        System.out.println("a) Solicitar una cadena de caracteres.");
        System.out.println("b) Visualizar el carácter de la posición x de una cadena.");
        System.out.println("c) Convertir la cadena de caracteres en un número entero.");
        System.out.println("d) Convertir la cadena de caracteres en una fecha.");
        System.out.println("e) Finalizar.");
        System.out.print("Elige una opción: ");
    }
    public static String solicitarCadena (Scanner scanner){
        System.out.print("Introduce una cadena de caracteres: ");
        return scanner.nextLine();
    }
    public static void visualizarCaracteres (Scanner scanner, String cadena) {

        if (cadena.isEmpty()) {
            System.out.println("Primero debe ingresar una cadena (opción a).");
            return;
        }

        System.out.println("Ingrese la posicion de la cadena ");
        try {
            int x = Integer.parseInt(scanner.nextLine());
            System.out.println("El caracter en la posicion " + x + "es " + cadena.charAt(x));
        } catch (NumberFormatException e) {
            System.out.println("El caracter no es valido");
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("El caracter esta fuera del rango de la cadena ");
        }

    }
    public static void convertirAEntero (String cadena) {
        if (cadena.isEmpty()) {
            System.out.println("Ingrese primero una cadena");
            return;
        }
        try{
            int numero = Integer.parseInt(cadena);
            System.out.println("La cadena convertida a numero es " + numero);
        } catch (NumberFormatException e) {
            System.out.println("La cadena no se puede convertir a numero entero");
        }



    }
    public static void convertirAFecha(String cadena) {
        if (cadena.isEmpty()) {
            System.out.println("Primero debe ingresar una cadena (opción a).");
            return;
        }

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            LocalDate fecha = LocalDate.parse(cadena, formato);
            System.out.println("La cadena convertida a fecha es: " + fecha);
        } catch (DateTimeParseException e) {
            System.out.println("Formato de fecha inválido, use el formato dd/MM/yyyy.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char opcion;
        try {
            do {
                mostrarMenu();
                opcion = sc.nextLine().toLowerCase().charAt(0);

                switch (opcion) {
                    case 'a':
                        solicitarCadena(sc);
                        break;
                    case 'b':
                        visualizarCaracteres();
                        break;
                    case 'c':
                        convertirAEntero();
                        break;
                    case 'd':
                        convertirAFecha();
                        break;
                    case 'e':
                        System.out.println("Programa finalizado");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } while (opcion != 'e');
        } catch (Exception e) {}

        sc.close();










    }}


