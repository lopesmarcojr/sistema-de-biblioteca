package model.service;

import db.DBException;
import model.dao.CategoryDao;
import model.dao.DaoFactory;
import model.entities.Book;
import model.entities.Category;

import java.util.List;

public class CategoryService {

    private CategoryDao categoryDao = DaoFactory.createCategoryDao();


    public void insert(Category category){
        if(category == null){
            throw new DBException("Category cannot be null");
        }
        if(category.getName() == null){
            throw new DBException("Category name cannot be null");
        }
        if(category.getName().trim().isEmpty()){
            throw new DBException("Category name cannot be empty");
        }
    }

    public void update(Category category){
        if(category.getId() == null){
            throw new DBException("Category id cannot be null");
        }
        if(category.getId() <= 0){
            throw new DBException("Category id must be greater than zero");
        }
        if(category.getName() == null){
            throw new DBException("Category name cannot be null");
        }
        if(category.getName().trim().isEmpty()){
            throw new DBException("Category name cannot be empty");
        }
    }
    public void deleteById(Integer id){
        if(id == null){
            throw new DBException("Id cannot be null");
        }
        if(id <= 0){
            throw new DBException("Id must be greater than zero");
        }
        categoryDao.deleteById(id);
    }
    public Category findById(Integer id){
        if(id == null){
            throw new DBException("Id cannot be null");
        }
        if(id <= 0){
            throw new DBException("Id must be greater than zero");
        }
        return categoryDao.findById(id);
    }
    List<Category> findAll(){
        return categoryDao.findAll();
    }
    List<Book> findBooksPerCategory(){
        return categoryDao.findBooksPerCategory();
    }
}
