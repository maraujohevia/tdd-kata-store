package org.kata.store.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;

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

    private UserService userService;
    private User user;

    @BeforeEach
    void createServiceAndUser(){
        //Arrange
        userService = new UserService(userRepository);
        user = new User(1, "Juan", "Alvarez");
    }

    @Test
    void shouldSaveNewUser(){
        //Act
        userService.saveNewUser(user);

        //Assert
        verify(userRepository).save(user);
    }

    @Test
    void shouldRejectUserWithDuplicatedId(){
        //Arrange
        when(userRepository.existsById(1)).thenReturn(true);

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () -> userService.saveNewUser(user));
    }

    @Test
    void shouldExplainRejectionDueToDuplicatedId(){
        //Arrange
        when(userRepository.existsById(1)).thenReturn(true);

        //Act
        Exception exception = assertThrows(IllegalArgumentException.class, () -> userService.saveNewUser(user));

        //Assert
        assertEquals("Save user: A user with id " + user.getId() +" already exists", exception.getMessage());
    }

    @Test
    void shouldNotSaveUserWithDuplicatedId(){
        //Arrange
        when(userRepository.existsById(1)).thenReturn(true);

        //Act
        assertThrows(IllegalArgumentException.class, () -> userService.saveNewUser(user));

        //Assert
        verify(userRepository, never()).save(any());
    }

}
