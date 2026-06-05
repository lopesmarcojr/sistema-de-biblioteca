package model.dao.impl;

import db.DB;
import db.DBException;
import model.dao.AuthorDao;
import model.entities.Author;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AuthorDaoJDBC implements AuthorDao {

    public Connection conn;

    public AuthorDaoJDBC(Connection conn){
        this.conn = conn;
    }
    @Override
    public void insert(Author author) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement(
                    "INSERT into Author "
                    +   "(Name)"
                    +   "VALUE "
                    +   "(?)", PreparedStatement.RETURN_GENERATED_KEYS);
            st.setString(1,author.getName());

            int rowsAffected = st.executeUpdate();
            if(rowsAffected > 0){
                ResultSet rs = st.getGeneratedKeys();
                if(rs.next()) {
                    int i = rs.getInt(1);
                    author.setId(i);
                }
            }

        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }
        finally {
            DB.closePreparedStatement(st);
        }
    }

    @Override
    public void update(Author author) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement(
                    "UPDATE author "
                    +   "Set Name = ? "
                    +   "WHERE Id = ?"
            );
            st.setString(1,author.getName());
            st.setInt(2,author.getId());

            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0){
                throw new DBException("No author found with this id");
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
            st = conn.prepareStatement(
                    "DELETE FROM author "
                    +   "WHERE Id = ?"
            );
            st.setInt(1,id);
            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0){
                throw new DBException("Author with the id not found");
            }
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
        }
    }

    @Override
    public Author findById(Integer id) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try{
            st = conn.prepareStatement(
                    "SELECT Id, Name FROM author "
                    +   "WHERE Id = ?");
            st.setInt(1,id);
            rs = st.executeQuery();
            if(rs.next()){
                Author author = instantiateAuthor(rs);
                return author;
            }
            return null;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }
        finally {
            DB.closeResultSet(rs);
            DB.closePreparedStatement(st);
        }
    }

    @Override
    public List<Author> findAll() {
        PreparedStatement st = null;
        ResultSet rs = null;
        List<Author> authors = new ArrayList<>();
        try{
            st = conn.prepareStatement("SELECT Id, Name FROM author");
            rs = st.executeQuery();
            while(rs.next()){
                Author author = instantiateAuthor(rs);
                authors.add(author);
            }
        return authors;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }
        finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    private Author instantiateAuthor(ResultSet rs) throws SQLException {
        Author author = new Author();
        author.setId(rs.getInt("Id"));
        author.setName(rs.getString("Name"));
        return author;
    }
}
