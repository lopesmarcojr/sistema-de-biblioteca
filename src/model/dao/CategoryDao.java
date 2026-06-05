package model.dao;

import model.entities.Book;
import model.entities.Category;

import java.util.List;

public interface CategoryDao {

    void insert(Category category);
    void update(Category category);
    void deleteById(Integer id);
    Category findById(Integer id);
    List<Category> findAll();
    List<Book> findBooksPerCategory();
}
