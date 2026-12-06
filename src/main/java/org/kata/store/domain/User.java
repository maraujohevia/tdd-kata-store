package org.kata.store.domain;

/*
 * TODO: Usuario de la tienda.
 *
 * Datos: id, nombre y apellidos.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - El nombre y los apellidos son obligatorios: ni nulos ni vacíos.
 *   - Si no se cumple, se lanza una excepción con un mensaje claro.
 */
public class User {
    private int id;
    private String name;
    private String surname;

    public User(int id, String name, String surname){
        if (name == null){
            throw new IllegalArgumentException("User creation: Name field cannot be NULL");
        }
        if (name.isEmpty()){
            throw new IllegalArgumentException("User creation: Name field cannot be empty");
        }
        if (surname == null){
            throw new IllegalArgumentException("User creation: Surname field cannot be NULL");
        }
        if (surname.isEmpty()){
            throw new IllegalArgumentException("User creation: Surname field cannot be empty");
        }
        
        this.id = id;
        this.name = name;
        this.surname = surname;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getSurname(){
        return surname;
    }

}
