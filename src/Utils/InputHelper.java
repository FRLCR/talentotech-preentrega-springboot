package Utils;

import java.util.Scanner;

public class InputHelper {
    public static Scanner scanner = new Scanner(System.in);

    public static String stringInput(String legend){
        try {
            System.out.print(legend);
            return scanner.nextLine();
        } catch(Exception e){
            System.out.println("Ocurrió un error inesperado");
            return "";
        }
    }

    public static double doubleInput(String legend){
        while (true) {
            try {
                System.out.print(legend);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número válido. ");
            }
        }
    }

    public static int intInput(String legend) {
        System.out.print(legend);
        String number = scanner.nextLine();
        boolean isEntero = isEntero(number);
        while (!isEntero){
            System.out.print("El numero ingresado no es entero. Ingreselo nuevamente: ");
            number = scanner.nextLine();
            isEntero = isEntero(number);
            }
        return Integer.parseInt(number);
    }

    public static boolean isEntero(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
