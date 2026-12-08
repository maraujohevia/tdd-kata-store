package org.kata.store.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.kata.store.domain.Order;
import org.kata.store.domain.OrderStatus;
import org.kata.store.repository.OrderRepository;
import org.kata.store.repository.UserRepository;

/*
 * Tests unitarios de OrderService con Mockito.
 *
 * UserRepository y OrderRepository son dependencias: se sustituyen por dobles de prueba.
 *
 * Ideas de tests:
 *   - shouldCreateOrderInDraftForExistingUser      -> stub del usuario existente + verify del save
 *   - shouldRejectOrderForUnknownUser              -> stub: existe = false + assertThrows
 *   - shouldNotSaveOrderWhenUserDoesNotExist       -> verify(orderRepository, never()).save(any())
 *   - shouldRejectOrderWithInvalidPrice
 *   - shouldAdvanceOrderToNextStatus
 *   - shouldRejectInvalidStatusTransition
 *
 * Recuerda la diferencia:
 *   - Stub: la dependencia devuelve un valor fijo y compruebas el resultado (estado).
 *   - Mock: compruebas con verify que el servicio llamó a la dependencia (comportamiento).
 */
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    
    @Mock
    private UserRepository userRepository;

    @Mock 
    private OrderRepository orderRepository;

    @Test
    void shouldCreateOrderForExistingUser(){
        //Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(userRepository.existsById(1)).thenReturn(true);

        //Act
        orderService.createOrder(200, 1, 10.0);

        //Assert
        verify(orderRepository).save(any());
    }


    @Test
    void shouldRejectOrderForUnknownUser(){
        //Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(userRepository.existsById(1)).thenReturn(false);
        
        //Act + Assert
        assertThrows(IllegalArgumentException.class, ()->orderService.createOrder(200, 1, 10.0));
    }

    @Test
    void shouldExplainUnknownUser(){
         //Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(userRepository.existsById(1)).thenReturn(false);
        
        //Act
        Exception exception = assertThrows(IllegalArgumentException.class, ()->orderService.createOrder(200, 1, 10.0));

        //Assert
        assertEquals("Create order: User with id "+ 1 +" does not exist", exception.getMessage());
    }

    @Test
    void shouldNotSaveOrderWhenUserDoesNotExist(){
        //Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(userRepository.existsById(1)).thenReturn(false);

        //Act
        assertThrows(IllegalArgumentException.class, ()->orderService.createOrder(200, 1, 10.0));

        //Assert
        verify(orderRepository, never()).save(any());

    }       

    @Test
    void shouldRejectOrderWithInvalidPrice(){
        //Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(userRepository.existsById(1)).thenReturn(true);
        
        //Act + Assert
        assertThrows(IllegalArgumentException.class, ()->orderService.createOrder(200, 1, 0.0));
    }

    @Test
    void shouldAdvanceOrderToNextStatus(){
        //Arrange
        Order order = new Order(200, 1, 10.0);
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(orderRepository.findById(200)).thenReturn(order);

        //Act
        orderService.advanceOrderStatus(200);

        //Assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
    }

    @Test 
    void shouldSaveOrderAfterAdvancingStatus(){
        //Arrange
        Order order = new Order(200, 1, 10.0);
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(orderRepository.findById(200)).thenReturn(order);

        //Act
        orderService.advanceOrderStatus(200);

        //Assert
        verify(orderRepository).save(order);
    }

    @Test
    void shouldRejectInvalidStatusTransition(){
        //Arrange
        Order order = new Order(200, 1, 10.0);
        order.advanceStatus();
        order.advanceStatus();
        order.advanceStatus();   // It is now in delivered
        OrderService orderService = new OrderService(userRepository, orderRepository);
        when(orderRepository.findById(200)).thenReturn(order);

        //Act + Assert
        assertThrows(IllegalStateException.class, () -> orderService.advanceOrderStatus(200));
    }

}
