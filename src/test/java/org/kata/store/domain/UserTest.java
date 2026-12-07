package org.kata.store.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

/*
 * TODO: Tests unitarios de User.
 *
 * Ideas de tests:
 *   - shouldCreateUserWithIdNameAndSurname
 *   - shouldRejectEmptyName
 *   - shouldRejectNullSurname
 *
 * Pista: assertThrows(...) te devuelve la excepción, así puedes comprobar también su mensaje.
 */
class UserTest {
    @Test
    void shouldCreateUserWithIdNameAndSurname(){
        //Arrange
        User user = new User(1, "Pepe", "Perez");

        //Act
        int id = user.getId();
        String name = user.getName();
        String surname = user.getSurname();

        //Assert
        assertEquals(1, id);
        assertEquals("Pepe", name);
        assertEquals("Perez", surname);  
    }


    static Stream<Arguments> invalidFields(){
        return Stream.of(
            Arguments.of(null, "NULL"),
            Arguments.of("", "empty"),
            Arguments.of(" ", "blank")
        );
    }

    @ParameterizedTest
    @MethodSource("invalidFields")
    void shouldRejectInvalidName(String name){
        //Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new User(1, name, "Perez") );
    }


    @ParameterizedTest
    @MethodSource("invalidFields")
    void shouldExplainInvalidName(String name, String reason){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, name, "Perez") );
        assertEquals("User creation: Name field cannot be " + reason, exception.getMessage());
    }


    @ParameterizedTest 
    @MethodSource("invalidFields")
    void shouldRejectInvalidSurnames(String surname){
        //Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", surname) );
    }

    @ParameterizedTest
    @MethodSource("invalidFields")
    void shouldExplainInvalidSurname(String surname, String reason){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", surname) );
        assertEquals("User creation: Surname field cannot be " + reason, exception.getMessage());
    }


}