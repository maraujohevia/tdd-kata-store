package org.kata.store.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    void shouldRejectEmptyName(){
        //Act and Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new User(1, "", "Perez") );
    }
}


        