package model.dao.impl;

import db.DB;
import db.DBException;
import model.dao.CategoryDao;
import model.entities.Book;
import model.entities.Category;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDaoJDBC implements CategoryDao {

    public Connection conn;

    public CategoryDaoJDBC(Connection conn){
        this.conn = conn;
    }

    @Override
    public void insert(Category category) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement(
                    "INSERT INTO category "
                    +   "(Name) "
                    +   "VALUE"
                    +   "(?)",PreparedStatement.RETURN_GENERATED_KEYS);
            st.setString(1,category.getName());
            int rowsAffected = st.executeUpdate();
            ResultSet rs = st.getGeneratedKeys();
            if(rowsAffected > 0){
                if(rs.next()){
                    int id = rs.getInt(1);
                    category.setId(id);
                }
            }
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
        }
    }

    @Override
    public void update(Category category) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement(
                    "UPDATE category "
                    +   "SET Name = ? "
                    +   "WHERE Id = ?");
            st.setString(1,category.getName());
            st.setInt(2,category.getId());
            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0){
                throw new DBException("Category with the id not found");
            }
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
        }
    }

    @Override
    public void deleteById(Integer id) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement("DELETE FROM category WHERE Id = ?");

            st.setInt(1,id);
            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0){
                throw new DBException("Category with the id not found");
            }
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
        }
    }

    @Override
    public Category findById(Integer id) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try{
            st = conn.prepareStatement(
                    "SELECT Id, Name FROM category "
                    +   "WHERE Id = ?");
            st.setInt(1,id);
            rs = st.executeQuery();
            if(rs.next()){
                Category category = instantiateCategory(rs);
                return category;
            }
            return null;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }
        finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Category> findAll() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT * FROM category"
            );
            rs = st.executeQuery();
            List<Category> categories = new ArrayList<>();
            while(rs.next()){
                Category category = instantiateCategory(rs);
                categories.add(category);
            }
            return categories;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> findBooksPerCategory() {
        return List.of();
    }

    public Category instantiateCategory(ResultSet rs) throws SQLException{
        Category category = new Category();
        category.setId(rs.getInt("Id"));
        category.setName(rs.getString("Name"));
        return category;
    }
}
