package Models;

import java.util.HashMap;
import java.util.Map;

public class Order {
    private static int idCounter = 0;
    private int id;
    private Map<Product, Integer> carrito;

    public Order(Map<Product, Integer> carrito){
        this.id = idCounter++;
        this.carrito = new HashMap<>(carrito);
    }

    public double getPrice(){
        double total = 0;
        for (Map.Entry<Product, Integer> entry : this.carrito.entrySet()) {
            Product product = entry.getKey();
            int cantidad = entry.getValue();
            total += product.getPrice() * cantidad;
        }
        return total;
    }

    public void addProduct(Product product, int stock){
        if (this.carrito.containsKey(product)) {
            int cantidadExistente = this.carrito.get(product);
            this.carrito.put(product, cantidadExistente + stock);
        } else {
            this.carrito.put(product, stock);
        }
    }

    public void deleteProduct(int idProduct) {
        Product productoAEliminar = null;

        for (Product product : this.carrito.keySet()) {
            if (product.sameId(idProduct)) {
                productoAEliminar = product;
                break;
            }
        }

        if (productoAEliminar != null) {
            this.carrito.remove(productoAEliminar);
            System.out.println("Producto eliminado del carrito.");
        }
    }

    public void printData(){
        System.out.println("ID: " + this.id + " CANTIDAD DE PRODUCTOS: " + this.carrito.size() + " PRECIO: $" + this.getPrice());
    }
}
