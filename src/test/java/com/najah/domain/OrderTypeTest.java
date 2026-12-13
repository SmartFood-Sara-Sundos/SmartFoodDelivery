package com.najah.domain;

import com.najah.service.DateTimeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class OrderTypeTest {

    private List<OrderItem> createItems() {
        MenuItem pizza = new MenuItem("M1", "Pizza", 8.0, true);
        return Arrays.asList(new OrderItem(pizza, 3));
    }

    @Test
    public void testStandardOrder_normal(){
        User customer = new User("Sondos","123","Customer");
        Restaurant restuarant = new Restaurant("R1","PizzaTime",true,null,8.0,Arrays.asList("Nablus"));
        StandardOrder standardOrder = new StandardOrder("SO-01",customer,restuarant,createItems(),"Nablus");
        assertEquals(24.0,standardOrder.getTotalAmount(),"Standard order should not have extra fees");
        assertEquals(0.0,standardOrder.getAdditionalFee());
    }

    @Test
    public void testExpressOrder(){
        User customer = new User("Sondos","123","Customer");
        Restaurant restuarant = new Restaurant("R1","PizzaTime",true,null,8.0,Arrays.asList("Nablus"));
        ExpressOrder expressOrder = new ExpressOrder("EO-01",customer,restuarant,createItems(),"Nablus",6.0);
        assertEquals(6.0,expressOrder.getAdditionalFee());
        assertEquals(30.0,expressOrder.getTotalAmount(),"Express order total should include additional fee");
    }

    @Test
    public void testScheduledOrder_Success(){
        User customer = new User("Sondos","123","Customer");
        Restaurant restuarant = new Restaurant("R1","PizzaTime",true,null,8.0,Arrays.asList("Nablus"));
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        ScheduledOrder scheduledOrder = new ScheduledOrder("SCHO-01",customer,restuarant,createItems(),"Nablus",futureTime);
        assertNotNull(scheduledOrder);
        assertEquals(futureTime,scheduledOrder.getScheduledTime());
    }

    @Test
    public void testScheduledOrder_ThrowsException(){
        List<OrderItem> items = createItems();
        User customer = new User("Sondos","123","Customer");
        Restaurant restuarant = new Restaurant("R1","PizzaTime",true,null,8.0,Arrays.asList("Nablus"));
        LocalDateTime pastTime = LocalDateTime.now().minusHours(5);
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            new ScheduledOrder("SCHO-01",customer,restuarant,items,"Nablus",pastTime);
        });
        assertTrue(e.getMessage().contains("future delivery time"));
    }

    @Test
    public void testScheduledOrder_WithMockedDateTimeService_Success() {
        DateTimeService mockDateTimeService = Mockito.mock(DateTimeService.class);
        LocalDateTime fixedNow = LocalDateTime.of(2026, 5, 1, 12, 0);
        Mockito.when(mockDateTimeService.getCurrentDateTime()).thenReturn(fixedNow);

        User customer = new User("Sondos", "123", "Customer");
        Restaurant restaurant = new Restaurant("R1", "PizzaTime", true, null, 8.0, Arrays.asList("Nablus"));
        LocalDateTime futureTime = fixedNow.plusHours(2);

        ScheduledOrder scheduledOrder = new ScheduledOrder("SCHO-02", customer, restaurant, createItems(), "Nablus", futureTime, mockDateTimeService);

        assertNotNull(scheduledOrder);
        assertEquals(futureTime, scheduledOrder.getScheduledTime());
        Mockito.verify(mockDateTimeService, Mockito.times(1)).getCurrentDateTime();
    }

    @Test
    public void testScheduledOrder_WithMockedDateTimeService_PastTimeThrowsException() {
        DateTimeService mockDateTimeService = Mockito.mock(DateTimeService.class);
        LocalDateTime fixedNow = LocalDateTime.of(2026, 5, 1, 12, 0);
        Mockito.when(mockDateTimeService.getCurrentDateTime()).thenReturn(fixedNow);

        User customer = new User("Sondos", "123", "Customer");
        Restaurant restaurant = new Restaurant("R1", "PizzaTime", true, null, 8.0, Arrays.asList("Nablus"));
        LocalDateTime pastTime = fixedNow.minusMinutes(30);

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            new ScheduledOrder("SCHO-03", customer, restaurant, createItems(), "Nablus", pastTime, mockDateTimeService);
        });

        assertTrue(e.getMessage().contains("future delivery time"));
        Mockito.verify(mockDateTimeService, Mockito.times(1)).getCurrentDateTime();
    }
}