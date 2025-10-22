import Models.Product;
import Models.Shop;

import java.util.Scanner;

import static Utils.InputHelper.*;
import static Utils.InputHelper.scanner;

public class Main {
    static Shop shop = new Shop("Mi almacén");
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option;

        do {
            System.out.println("======== MENÚ PRINCIPAL ========");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Listar Productos");
            System.out.println("3. Buscar/Actualizar Producto");
            System.out.println("4. Eliminar Producto");
            System.out.println("5. Crear Pedido");
            System.out.println("6. Listar Pedidos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            // Validar entrada
            while (!scanner.hasNextInt()) {
                System.out.print("Por favor, ingrese un número válido: ");
                scanner.next();
            }
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.println("=========== Agregar producto al almacen ===========");
                    Product p = createProduct();
                    if (p != null){
                        shop.addProduct(p);
                    }
                    System.out.println("Presione ENTER para continuar...");
                    scanner.nextLine();
                    break;
                case 2:
                    System.out.println("=========== Listado de Productos ===========");
                    shop.listProducts();
                    System.out.println("============================================");
                    System.out.println("Presione ENTER para continuar...");
                    System.out.println();
                    scanner.nextLine();
                    break;
                case 3:
                    System.out.println("=========== Actualizacion de Productos ===========.");
                    String input = stringInput("Ingrese ID o nombre del producto: ");
                    Object id = isEntero(input) ? Integer.parseInt(input) : input;
                    if (shop.productExists(id)){
                        int editOption = 0;
                        while (editOption != 2){
                            System.out.println("El producto fue encontrado. ¿Desea actualizar el producto?");
                            System.out.println("1. Si");
                            System.out.println("2. No (Salir)");
                            editOption = intInput("Seleccione una opción: ");

                            if (editOption == 1){
                                shop.updateProduct(id);
                                System.out.println("Producto modificado correctamente");
                                editOption = 2;
                            }
                        }
                    } else {
                        System.out.println("Producto inexistente");
                    }
                    System.out.println("Presione ENTER para continuar...");
                    System.out.println();
                    scanner.nextLine();
                    break;
                case 4:
                    System.out.println("=========== Eliminar Producto ===========");
                    int idDelete = intInput("Ingrese id del producto que quiere eliminar: ");

                    if (shop.productExists(idDelete)){
                        shop.deleteProduct(idDelete);
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    System.out.println("Presione ENTER para continuar...");
                    System.out.println();
                    scanner.nextLine();
                    break;
                case 5:
                    System.out.println("=========== Crear Pedido ===========");
                    shop.createOrder();
                    System.out.println("Presione ENTER para continuar...");
                    System.out.println();
                    scanner.nextLine();

                    break;
                case 6:
                    System.out.println("=========== Lista de pedidos ===========.");
                    shop.listOrders();
                    System.out.println("Presione ENTER para continuar...");
                    System.out.println();
                    scanner.nextLine();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

            System.out.println();

        } while (option != 0);

        scanner.close();
    }

    static Product createProduct(){
        Product producto = null;
        try{
            String productName = stringInput("Ingrese el nombre del producto: ");
            int stock = intInput("Ingrese el stock del producto: ");
            double price = doubleInput("Ingrese el precio del producto: ");
            producto = new Product(productName, price, stock);
        } catch (Exception e){
            System.out.println(e.getMessage() + " Intentelo nuevamente.");
        }
        return producto;
    }
}