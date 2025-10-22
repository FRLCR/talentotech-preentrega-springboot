package Models;

public class Product {
    private static int idCounter = 0;
    private int id;
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock){
        this.id = idCounter++;
        this.setName(name);
        this.setPrice(price);
        this.setStock(stock);
    }

    private void setName(String name){
        if (name.isBlank() || name.isEmpty()){
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        } else {
            this.name = name.toUpperCase();
        }
    }

    private void setPrice(double price){
        if (price <= 0){
            throw new IllegalArgumentException("El precio no puede ser menor o igual a 0");
        } else {
            this.price = price;
        }
    }

    private void setStock(int stock){
        if (stock < 0){
            throw new IllegalArgumentException("El stock no puede ser menor a 0");
        } else {
            this.stock = stock;
        }
    }

    public double getPrice(){
        return this.price;
    }

    public String getName(){
        return this.name;
    }

    public void updateName(String newName){
        this.setName(newName);
    }

    public void updatePrice(double newPrice){
        this.setPrice(newPrice);
    }

    public void updateStock(int newStock){
        this.setStock((newStock));
    }

    public void printMainData(){
        System.out.println("Id: " + this.id + " Nombre del producto: " + this.name + " Stock: " + this.stock + " precio de venta: $" + this.price);
    }

    public boolean sameId(int id){
        return this.id == id;
    }

    public boolean sameName(String name){
        return this.name.equals(name.toUpperCase());
    }

    public boolean hasStock(int stock){
        return this.stock >= stock;
    }

    public void substractStock (int stock){
        this.setStock(this.stock-stock);
    }
}