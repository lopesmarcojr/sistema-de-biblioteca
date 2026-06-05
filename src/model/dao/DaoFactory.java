package model.dao;

import db.DB;
import model.dao.impl.AuthorDaoJDBC;
import model.dao.impl.BookDaoJDBC;
import model.dao.impl.CategoryDaoJDBC;

public class DaoFactory {

    public static AuthorDao createAuthorDao(){
        return new AuthorDaoJDBC(DB.getConnection());

    }

    public static BookDao createBookDao(){
        return new BookDaoJDBC(DB.getConnection());
    }

    public static CategoryDao createCategoryDao(){
        return new CategoryDaoJDBC(DB.getConnection());
    }
}
