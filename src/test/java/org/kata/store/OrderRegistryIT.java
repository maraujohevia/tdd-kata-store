package org.kata.store;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.kata.store.domain.OrderStatus;
import org.kata.store.domain.User;
import org.kata.store.repository.InMemoryOrderRepository;
import org.kata.store.repository.InMemoryUserRepository;
import org.kata.store.repository.OrderRepository;
import org.kata.store.repository.UserRepository;
import org.kata.store.service.OrderService;
import org.kata.store.service.UserService;

/*
 * Prueba de integración (repositorio en memoria obligatorio, TestContainers opcional).
 *
 * A diferencia de los tests unitarios, aquí NO se usan mocks: se conectan las piezas reales
 * (servicios + repositorios) y se prueba un flujo completo. Por ejemplo:
 *
 *   dar de alta un usuario -> crear un pedido -> avanzarlo hasta DELIVERED -> comprobar su estado final
 *
 * Opciones:
 *   - Repositorios en memoria (lo mínimo).
 *   - Extra: repositorios con PostgreSQL probados con Testcontainers
 *     (@Testcontainers, @Container y PostgreSQLContainer; las dependencias ya están en el pom.xml).
 *
 * Las clases que terminan en IT las ejecuta maven-failsafe-plugin con `mvn verify`, no con `mvn test`.
 */
class OrderRegistryIT {

    @Test
    void shouldCreateOrderForExistingUser(){
        //Arrange
        UserRepository userRepository = new InMemoryUserRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();  
        UserService userService = new UserService(userRepository);
        OrderService orderService = new OrderService(userRepository, orderRepository);
        userService.saveNewUser(new User(1, "Pepe", "Perez"));

        //Act
        orderService.createOrder(200, 1, 10.0);

        //Assert
        assertNotNull(orderRepository.findById(200));
    }

    @Test
    void shouldRejectOrderForUnknownUser(){
        //Arrange
        UserRepository userRepository = new InMemoryUserRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();
        OrderService orderService = new OrderService(userRepository, orderRepository);

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () -> orderService.createOrder(200, 1, 10.0));
    }

    @Test
    void shouldNotSaveOrderWhenUserDoesNotExist(){
        //Arrange
        UserRepository userRepository = new InMemoryUserRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();  
        OrderService orderService = new OrderService(userRepository, orderRepository);

        //Act
        assertThrows(IllegalArgumentException.class, ()->orderService.createOrder(200, 1, 10.0));

        //Assert
        assertNull(orderRepository.findById(200));
    }
    
    @Test
    void shouldRejectOrderWithInvalidPrice(){
        //Arrange
        UserRepository userRepository = new InMemoryUserRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();  
        OrderService orderService = new OrderService(userRepository, orderRepository);
        UserService userService = new UserService(userRepository);
        userService.saveNewUser(new User(1, "Pepe", "Perez"));

        //Act
        assertThrows(IllegalArgumentException.class, ()->orderService.createOrder(200, 1, 0.0));

        //Assert
        assertNull(orderRepository.findById(200));
    }

    @Test
    void shouldAdvanceOrderToNextStatus(){
        //Arrange
        UserRepository userRepository = new InMemoryUserRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();  
        OrderService orderService = new OrderService(userRepository, orderRepository);
        UserService userService = new UserService(userRepository);
        userService.saveNewUser(new User(1, "Pepe", "Perez"));

        orderService.createOrder(200, 1, 10.0);

        //Act
        orderService.advanceOrderStatus(200);

        //Assert
        assertEquals(OrderStatus.PROCESSED, orderRepository.findById(200).getStatus());
    }

}
