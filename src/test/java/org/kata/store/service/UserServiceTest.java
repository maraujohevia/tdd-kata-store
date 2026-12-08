package org.kata.store.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/*
 * Tests unitarios de UserService con Mockito.
 *
 * El UserRepository es una dependencia: aquí se sustituye por un mock, nunca por la implementación real.
 *
 * Ideas de tests:
 *   - shouldSaveNewUser                      -> verify(userRepository).save(...)
 *   - shouldRejectUserWithDuplicatedId       -> stub: when(...).thenReturn(true) + assertThrows
 *   - shouldNotSaveUserWithDuplicatedId      -> verify(userRepository, never()).save(any())
 *
 * Pista: puedes crear los mocks con mock(UserRepository.class) o con
 * @ExtendWith(MockitoExtension.class) y @Mock.
 */

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock 
    private UserRepository userRepository;

    @Test
    void shouldSaveNewUser(){
        //Arrange
        UserService userService = new UserService(userRepository);
        User user = new User(1, "Juan", "Alvarez");

        //Act
        userService.saveNewUser(user);

        //Assert
        verify(userRepository).save(user);
    }

    @Test
    void shouldRejectUserWithDuplicatedId(){
         //Arrange
        UserService userService = new UserService(userRepository);
        User user = new User(1, "Juan", "Alvarez");
        when(userRepository.existsById(1)).thenReturn(true);

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () -> userService.saveNewUser(user));
    }

    @Test
    void shouldExplainRejectionDueToDuplicatedId(){
         //Arrange
        UserService userService = new UserService(userRepository);
        User user = new User(1, "Juan", "Alvarez");
        when(userRepository.existsById(1)).thenReturn(true);

        //Act
        Exception exception = assertThrows(IllegalArgumentException.class, () -> userService.saveNewUser(user));

        //Assert
        assertEquals("Save user: A user with id " + user.getId() +" already exists", exception.getMessage());
    }

}
