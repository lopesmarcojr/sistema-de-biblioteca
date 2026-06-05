package model.dao;

import model.entities.Book;

import java.util.List;

public interface BookDao {

    void insert(Book book);
    void update(Book book);
    void deleteById(Integer id);
    Book findById(Integer id);
    List<Book> findByYear(Integer year);
    List<Book> findByAuthor(String name);
    List<Book> findByCategory(String name);
    List<Book> findAll();
    List<Book> orderByYear();
    List<Book> orderByYearDesc();
    List<Book> orderByCategory();
    List<Book> orderByCategoryDesc();
    List<Book> orderByAuthor();
    List<Book> orderByAuthorDesc();
    List<Book> findByFilters(String author, String category, Integer Year);
    List<Book> findPage(int page, int pageSize);
    int countBook();
    int countBooksByFilters(String author, String category, Integer year);
    List<Book> findPageByFilters(String author, String category, Integer year, Integer page, Integer pageSize);


}
