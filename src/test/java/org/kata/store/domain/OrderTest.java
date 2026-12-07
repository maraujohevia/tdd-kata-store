package org.kata.store.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;



/*
 * TODO: Tests unitarios de Order y de su flujo de estados.
 *
 * Empieza aquí: es la parte sin dependencias, la más fácil para arrancar el ciclo Red -> Green -> Refactor.
 *
 * Ideas de tests (uno por comportamiento, de uno en uno):
 *   - shouldStartInDraftStatus
 *   - shouldMoveFromDraftToProcessed
 *   - shouldNotSkipFromDraftToDispatched
 *   - shouldNotChangeStatusWhenDelivered
 *   - shouldRejectPriceLowerOrEqualThanZero  (prueba con @ParameterizedTest y @ValueSource)
 *
 * Recuerda:
 *   - Patrón AAA: // Arrange, // Act, // Assert.
 *   - Haz un commit en rojo, otro en verde y otro tras refactorizar.
 */
class OrderTest {

    @Test
    void shouldCreateOrderWithIdUserIdAndPrice(){
        //Arrange
        Order order = new Order(20,1,10.0);

        //Act
        int id = order.getId();
        int userId = order.getUserId();
        double price = order.getPrice();

        //Assert
        assertEquals(20, id);
        assertEquals(1, userId);
        assertEquals(10.0, price);  
    }

    @Test
    void shouldStartInDraftStatus(){
        //Arrange
        Order order = new Order(20,1,10.0);

        //Act
        OrderStatus orderStatus = order.getStatus();
        
        //Assert
        assertEquals(OrderStatus.DRAFT, orderStatus);
    }

    @Test
    void shouldMoveFromDraftToProcessed(){
        //Arrange
        Order order = new Order(20,1,10.0);

        //Act
        order.advanceStatus();
        
        //Assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
    }

    @Test
    void shouldMoveFromProcessedToDispatched(){
        //Arrange
        Order order = new Order(20,1,10.0);
        order.advanceStatus(); //Move to Processed
        
        //Act
        order.advanceStatus(); //Move to Dispatched
        
        //Assert
        assertEquals(OrderStatus.DISPATCHED, order.getStatus());
    }

    @Test
    void shouldMoveFromDispatchedToDelivered(){
        //Arrange
        Order order = new Order(20,1,10.0);
        order.advanceStatus(); //Move to Processed
        order.advanceStatus(); //Move to Dispatched
        
        //Act
        order.advanceStatus(); //Move to Delivered
        
        //Assert
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
    }

    @Test 
    void shouldNotChangeStatusWhenDelivered(){
        //Arrange
         //  DRAFT -> PROCESSED -> DISPATCHED -> DELIVERED
        Order order = new Order(20,1,10.0);
        order.advanceStatus(); //Move to Processed
        order.advanceStatus(); //Move to Dispatched
        order.advanceStatus(); //Move to Delivered

        //Act + Assert
        assertThrows(IllegalStateException.class, ()->order.advanceStatus());
    }

    @ParameterizedTest(name = "{0} is not a valid price")
    @ValueSource(doubles = {0.0, -1.0, -0.5})
    void shouldRejectPriceLowerOrEqualThanZero(double price){
        //Act + Assert
        assertThrows(IllegalArgumentException.class, () -> new Order(20,1, price));
    }

    @ParameterizedTest(name = "{0} is not a valid price")
    @ValueSource(doubles = {0.0, -1.0, -0.5})
    void shouldExplainInvalidPrice(double price){
        //Act
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Order(20,1, price));
        //Assert
        assertEquals("Order creation: Price must be greater than 0, but " + price + " was provided.", exception.getMessage());        
    }

}
