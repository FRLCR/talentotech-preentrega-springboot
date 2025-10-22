package Models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static Utils.InputHelper.*;

public class Shop {

    private String name;
    private List<Product> productList;
    private List<Order> orderList;

    public Shop(String name){
        this.name = name;
        this.productList = new ArrayList<>();
        this.orderList = new ArrayList<>();
    }

    public void createOrder(){
        String input = "";
        Map<Product, Integer> carrito = new HashMap<>();
        while (!input.toUpperCase().equals("SALIR")) {

            if (carrito.size() > 0){
                double totalCarrito = 0;
                System.out.println();
                System.out.println("===== CARRITO ======");
                for (Map.Entry<Product, Integer> entry : carrito.entrySet()) {
                    Product product = entry.getKey();   // la clave
                    int cantidad = entry.getValue();    // el valor
                    double subTotal = product.getPrice()*cantidad;
                    totalCarrito += subTotal;
                    System.out.println(product.getName() + " | Cantidad: " + cantidad + " | SUB-TOTAL: " + subTotal);
                }
                System.out.println("PRECIO TOTAL: " + totalCarrito);
                System.out.println("=======================");
                System.out.println();
            }
             input = stringInput("Ingrese ID o nombre del producto que desea agregar (tipee SALIR para terminar): ");
            Object id = isEntero(input) ? Integer.parseInt(input) : input;
            Product product = null;

            if (id instanceof Integer) {
                product = findProduct((Integer) id);
            } else {
                product = findProduct((String) id);
            }

            if (product != null){
                int stock = intInput("Ingrese cuantas unidades quiere: ");
                 if(product.hasStock(stock)){
                     carrito.put(product, stock);
                     product.substractStock(stock);
                 } else {
                     System.out.println("El producto no tiene stock suficiente.");
                 }

            } else {
                System.out.println("Producto inexistente");
            }
        }

        if (carrito.size() > 0){
            this.orderList.add(new Order(carrito));
            System.out.println("Pedido creado correctamente.");
        } else {
            System.out.println("No ha ingresado ningun producto, el pedido no se creará.");
        }
    }

    public void addProduct(Product product){
        this.productList.add(product);
        System.out.println("Producto agregado correctamente");
    }

    public void deleteProduct(int id){
        Product product = this.findProduct(id);
        if (product != null){
            this.productList.remove(product);
            System.out.println("Producto eliminado correctamente.");
        }
    }

    public void listProducts(){
        for (Product p : this.productList){
            p.printMainData();
        }
    }

    public void listOrders(){
        System.out.println("Listado de productos");
        for (Order order : this.orderList){
            order.printData();
        }
    }

    public void updateProduct(Object identificador){
        Product product = null;

        if (identificador instanceof Integer){
         product = this.findProduct((Integer) identificador);
        } else if(identificador instanceof String){
            product = this.findProduct((String) identificador);
        }

        if (product != null){
            System.out.println("=========== Modificar Producto ===========");
            System.out.println();
            System.out.println("Detalle del producto");
            product.printMainData();

            this.updateName(product);
            this.updatePrice(product);
            this.updateStock(product);
        }
    }

    private void updateName(Product product){
        int updateName = intInput("Desea cambiar el nombre? 1. Si | 2. No");
        while (updateName != 1 && updateName != 2) {
            System.out.println("Ingrese una opción válida (1 o 2).");
            updateName = intInput("¿Desea cambiar el nombre? 1. Sí | 2. No");
        }

        if (updateName == 1){
            String newName = stringInput("Ingrese el nuevo nombre: ");
            product.updateName(newName);
        }
    }

    private void updatePrice(Product product){
        int updatePrice = intInput("Desea cambiar el precio? 1. Si | 2. No");
        while (updatePrice != 1 && updatePrice != 2) {
            System.out.println("Ingrese una opción válida (1 o 2).");
            updatePrice = intInput("¿Desea cambiar el precio? 1. Sí | 2. No");
        }

        if (updatePrice == 1){
            double newPrice = doubleInput("Ingrese el nuevo precio: ");
            product.updatePrice(newPrice);
        }
    }

    private void updateStock(Product product){
        int updateStock = intInput("Desea cambiar el Stock? 1. Si | 2. No");
        while (updateStock != 1 && updateStock != 2) {
            System.out.println("Ingrese una opción válida (1 o 2).");
            updateStock = intInput("¿Desea cambiar el Stock? 1. Sí | 2. No");
        }
        if (updateStock == 1){
            int newStock = intInput("Ingrese el nuevo Stock: ");
            product.updateStock(newStock);
        }
    }

    public boolean productExists(Object id){
        boolean exists = false;

        if (id instanceof Integer){
            exists = this.findProduct((Integer) id) != null;
        } else if (id instanceof String){
            exists = this.findProduct( (String) id) != null;
        }
        return exists;
    }

    private Product findProduct(int idSearch){
        int i = 0;
        Product product = null;
        while (i < this.productList.size() && product == null){
            if (this.productList.get(i).sameId(idSearch)){
                product = this.productList.get(i);
            }
            i++;
        }
        return product;
    }

    private Product findProduct(String productName){
        int i = 0;
        Product product = null;
        while (i < this.productList.size() && product == null){
            if (this.productList.get(i).sameName(productName)){
                product = this.productList.get(i);
            }
            i++;
        }
        return product;
    }

}
