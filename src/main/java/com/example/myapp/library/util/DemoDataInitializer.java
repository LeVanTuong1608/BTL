package com.example.myapp.library.util;

import com.example.myapp.library.model.Author;
import com.example.myapp.library.model.Book;
import com.example.myapp.library.model.Category;
import com.example.myapp.library.model.Publisher;
import com.example.myapp.library.model.Reader;
import com.example.myapp.library.service.AuthorService;
import com.example.myapp.library.service.CategoryService;
import com.example.myapp.library.service.LibraryService;
import com.example.myapp.library.service.PublisherService;
import com.example.myapp.library.service.ReaderService;

public class DemoDataInitializer {
    public static void initialize() {
        try {
            CategoryService categoryService = new CategoryService();
            AuthorService authorService = new AuthorService();
            PublisherService publisherService = new PublisherService();
            LibraryService libraryService = new LibraryService();
            ReaderService readerService = new ReaderService();

            if (categoryService.getAllCategories().isEmpty()) {
                Category category = new Category();
                category.setName("Khoa học");
                category.setDescription("Sách khoa học");
                categoryService.addCategory(category);
            }

            if (authorService.getAllAuthors().isEmpty()) {
                Author author = new Author();
                author.setName("Nguyễn Văn A");
                author.setNationality("Việt Nam");
                authorService.addAuthor(author);
            }

            if (publisherService.getAllPublishers().isEmpty()) {
                Publisher publisher = new Publisher();
                publisher.setName("NXB Giáo dục");
                publisher.setAddress("Hà Nội");
                publisher.setPhone("0123456789");
                publisherService.addPublisher(publisher);
            }

            if (libraryService.getAllBooks().isEmpty()) {
                Book book = new Book();
                book.setCode("BK001");
                book.setTitle("Java cho người mới bắt đầu");
                book.setQuantity(5);
                book.setPrice(120000);
                libraryService.addBook(book);
            }

            if (readerService.getAllReaders().isEmpty()) {
                Reader reader = new Reader();
                reader.setCode("RD001");
                reader.setName("Trần Thị B");
                reader.setEmail("tranb@example.com");
                reader.setPhone("0987654321");
                readerService.addReader(reader);
            }
        } catch (Exception ignored) {
        }
    }
}
