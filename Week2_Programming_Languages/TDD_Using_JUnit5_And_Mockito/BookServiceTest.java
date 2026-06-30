package com.fse.mockito;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    public void testCalculateDiscountedPrice() {
        // Arrange - Exercise 1: Mocking and Stubbing behavior
        String isbn = "1234-ABCD";
        when(bookRepository.getPrice(isbn)).thenReturn(1000);

        // Act
        int finalPrice = bookService.calculateDiscountedPrice(isbn, 10);

        // Assert
        assertEquals(900, finalPrice);

        // Exercise 2: Verifying Interactions
        verify(bookRepository, times(1)).getPrice(isbn);
    }
}