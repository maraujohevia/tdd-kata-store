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
        assertThrows(IllegalArgumentException.class, () -> new User(1, "", "Perez") );
    }

    @Test
    void shouldRejectBlankName(){
        //Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new User(1, " ", "Perez") );
    }

    @Test
    void shouldExplainNameCannotBeEmpty(){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, "", "Perez") );
        assertEquals("User creation: Name field cannot be empty", exception.getMessage());
    }

    @Test
    void shouldExplainNameCannotBeBlank(){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, " ", "Perez") );
        assertEquals("User creation: Name field cannot be blank", exception.getMessage());
    }


    @Test
    void shouldRejectNullName(){
        //Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new User(1, null, "Perez") );
    }

    @Test
    void shouldExplainNameCannotBeNull(){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, null, "Perez") );
        assertEquals("User creation: Name field cannot be NULL", exception.getMessage());
    }

    @Test
    void shouldRejectEmptySurname(){
        //Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", "") );
    }

    @Test
    void shouldRejectBlankSurname(){
        //Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", " ") );
    }

    @Test
    void shouldExplainSurnameCannotBeEmpty(){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", "") );
        assertEquals("User creation: Surname field cannot be empty", exception.getMessage());
    }

    @Test
    void shouldExplainSurnameCannotBeBlank(){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", " ") );
        assertEquals("User creation: Surname field cannot be blank", exception.getMessage());
    }

    @Test
    void shouldRejectNullSurname(){
        //Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", null) );
    }

    @Test
    void shouldExplainSurnameCannotBeNull(){
        //Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new User(1, "Pepe", null) );
        assertEquals("User creation: Surname field cannot be NULL", exception.getMessage());
    }


}