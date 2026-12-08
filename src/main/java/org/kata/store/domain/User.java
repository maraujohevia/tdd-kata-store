package org.kata.store.domain;

/*
 * Usuario de la tienda.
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

    private static final String USER_CREATION_ERROR_PREFIX  = "User creation: ";

    public User(int id, String name, String surname){
        validateRequiredField(name, "Name");
        validateRequiredField(surname, "Surname");
        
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

    private static void validateRequiredField(String value, String fieldName){
        if(value == null){
            throw new IllegalArgumentException(USER_CREATION_ERROR_PREFIX + fieldName +" field cannot be NULL");
        }
        if(value.isEmpty()){
            throw new IllegalArgumentException(USER_CREATION_ERROR_PREFIX + fieldName + " field cannot be empty");
        }
        if(value.isBlank()){
            throw new IllegalArgumentException(USER_CREATION_ERROR_PREFIX  + fieldName + " field cannot be blank");
        }
    }

}

