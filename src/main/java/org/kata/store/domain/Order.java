package org.kata.store.domain;


/*
 * TODO: Pedido de la tienda.
 *
 * Datos: id de pedido, id de usuario, estado (OrderStatus) y precio.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - Un pedido nuevo empieza en estado DRAFT.
 *   - El precio tiene que ser mayor que 0.
 *   - Cambia de estado siguiendo el flujo descrito en OrderStatus.
 *
 * Pista: para el precio, piensa en los casos límite (0, negativo, decimales).
 * Un @ParameterizedTest te ahorra repetir tests casi iguales.
 */
public class Order {
    private int id;
    private int userId;
    private double price;
    private OrderStatus status;

    public Order (int id, int userId, double price){
        if(price <= 0.0){
            throw new IllegalArgumentException("Order creation: Price must be greater than 0, but " + price + " was provided.");
        }
        this.id = id;
        this.userId = userId;
        this.price = price;
        this.status = OrderStatus.DRAFT;
    }

    public int getId(){
        return id;
    }

    public int getUserId(){
        return userId;
    }

    public double getPrice(){
        return price;
    }

    public OrderStatus getStatus(){
        return status;
    }

    public void advanceStatus(){
       status = status.next();
    }

}
