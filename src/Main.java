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
