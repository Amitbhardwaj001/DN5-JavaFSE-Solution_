package com.fse.mockito;

public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public int calculateDiscountedPrice(String isbn, int discountPercentage) {
        int originalPrice = bookRepository.getPrice(isbn);
        return originalPrice - (originalPrice * discountPercentage / 100);
    }
}