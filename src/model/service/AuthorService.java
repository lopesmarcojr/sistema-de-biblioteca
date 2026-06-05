package model.service;

import db.DBException;
import model.dao.AuthorDao;
import model.dao.DaoFactory;
import model.entities.Author;

import java.util.List;

public class AuthorService {

    private AuthorDao authorDao = DaoFactory.createAuthorDao();

    public void insert(Author author){
        if(author == null){
            throw new DBException("Author cannot be null");
        }
        if(author.getName() == null){
            throw new DBException("Author name cannot be null");
        }
        if(author.getName().trim().isEmpty()){
            throw new DBException("Author name cannot be empty");
        }
        authorDao.insert(author);
    }
    public void update(Author author){
        if(author == null){
            throw new DBException("Author cannot be null");
        }
        if(author.getId() == null){
            throw new DBException("Author id cannot be null");
        }
        if(author.getId() <= 0){
            throw new DBException("Author must be greater than zero");
        }
        if(author.getName() == null){
            throw new DBException("Author name cannot be null");
        }
        if(author.getName().trim().isEmpty()){
            throw new DBException("Author name cannot be empty");
        }
        authorDao.update(author);
    }
    public void deleteById(Integer id){
        if(id == null){
            throw new DBException("Id cannot be null");
        }
        if(id <= 0) {
            throw new DBException("Id must be greater than zero");
        }
        authorDao.deleteById(id);
    }
    public Author findById(Integer id){
        if(id == null){
            throw new DBException("Id cannot be null");
        }
        if(id <= 0){
            throw new DBException("Id must be greater than zero");
        }
        return authorDao.findById(id);
    }

    public List<Author> findAll(){
        return authorDao.findAll();
    }
}
