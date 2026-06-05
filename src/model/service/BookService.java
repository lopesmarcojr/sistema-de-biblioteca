package model.service;

import db.DBException;
import model.dao.BookDao;
import model.dao.DaoFactory;
import model.entities.Book;

import java.util.List;

public class BookService {

    private BookDao bookDao = DaoFactory.createBookDao();

    public List<Book> findAll(){
        return bookDao.findAll();
    }

    public int countBook(){
        return  bookDao.countBook();
    }

    public Book findById(Integer id){
        if(id == null){
            throw new DBException("Id must be a valid entry");
        }
        else if(id <= 0){
            throw new DBException("Id must be greater than zero!");
        }
        return bookDao.findById(id);
    }

    public List<Book> findPage(Integer page, Integer pageSize){
        if(page == null){
            throw new DBException("Page must be valid entry");
        }
        if(pageSize == null){
            throw new DBException("Pagesize must be a valid entry");
        }
        if(page <= 0){
            throw new DBException("Page must be a value greater than zero!");
        }
        if(pageSize <= 0){
            throw new DBException("PageSize must be a value greater than zero!");
        }
        return bookDao.findPage(page,pageSize);
    }
    public int countBooksByFilters(String author, String category, Integer year){
        if(author == null && category == null && year == null){
            throw new DBException("At least one of the parameters must be valid!");
        }
        return bookDao.countBooksByFilters(author,category,year);
    }

    public List<Book> findPageByFilters(String author, String category, Integer year, Integer page, Integer pageSize){
        if(author == null && category == null && year == null){
            throw new DBException("At least one of the parameters must be valid");
        }
        if(page == null){
            throw new DBException("Page must be valid entry");
        }
        if(pageSize == null){
            throw new DBException("Pagesize must be a valid entry");
        }
        if(page <= 0){
            throw new DBException("Page must be a value greater than zero!");
        }
        if(pageSize <= 0){
            throw new DBException("PageSize must be a value greater than zero!");
        }
        return bookDao.findPageByFilters(author, category, year, page,pageSize);
    }
}
