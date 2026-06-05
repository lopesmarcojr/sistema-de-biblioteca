package model.dao.impl;

import com.sun.jdi.ArrayReference;
import db.DB;
import db.DBException;
import model.dao.BookDao;
import model.entities.Author;
import model.entities.Book;
import model.entities.Category;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDaoJDBC implements BookDao {
    public Connection conn;

    public BookDaoJDBC(Connection connection) {

        this.conn = connection;
    }

    @Override
    public void insert(Book book) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "INSERT into book "
                    +   "(Title, Year, AuthorId, CategoryId) "
                    +   "VALUES "
                    +   "(?,?,?,?)",PreparedStatement.RETURN_GENERATED_KEYS
            );
            st.setString(1,book.getTitle());
            st.setInt(2,book.getYear());
            st.setInt(3,book.getAuthor().getId());
            st.setInt(4,book.getCategory().getId());
            int rowsAffected = st.executeUpdate();
            rs = st.getGeneratedKeys();
            if(rowsAffected > 0){
                if(rs.next()){
                    int id = rs.getInt(1);
                    book.setId(id);
                }
            }
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public void update(Book book) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement(
                    "UPDATE book "
                    +   "Set Title = ?, Year = ?, AuthorId = ?, CategoryId = ? "
                    +   "WHERE Id = ?");
            st.setString(1,book.getTitle());
            st.setInt(2,book.getYear());
            st.setInt(3,book.getAuthor().getId());
            st.setInt(4,book.getCategory().getId());
            st.setInt(5,book.getId());
            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0) {
                throw new DBException("Book with the id not found");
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
            st = conn.prepareStatement("DELETE FROM book WHERE Id = ?");
            st.setInt(1,id);
            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0){
                throw new DBException("Book with the id not found!");
            }
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
        }
    }

    @Override
    public Book findById(Integer id) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try{
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, category.Id as CategoryId, category.Name as CategoryName FROM book "
                    +   "LEFT JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "LEFT JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "WHERE book.Id = ?");
            st.setInt(1,id);
            rs = st.executeQuery();
            if(rs.next()){
                Book book = instantiateBook(rs);
                Author author = instantiateAuthor(rs);
                Category category = instantiateCategory(rs);
                book.setCategory(category);
                book.setAuthor(author);
                return book;
            }
            return null;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> findByYear(Integer year) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName FROM book "
                    +   "LEFT JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "LEFT JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "WHERE book.Year = ?");
            st.setInt(1,year);
            rs = st.executeQuery();
            List<Book> books = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                Author author = instantiateAuthor(rs);
                Category category = instantiateCategory(rs);
                book.setAuthor(author);
                book.setCategory(category);
                books.add(book);
            }
            return books;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally{
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> findByAuthor(String name) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName FROM book "
                    +   "LEFT JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "LEFT JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "WHERE LOWER (author.Name) LIKE ?");
            st.setString(1,"%"+name.toLowerCase()+"%");
            rs = st.executeQuery();
            List<Book> booksByAuthor = new ArrayList<>();
            while(rs.next()){
                    Book book = instantiateBook(rs);
                    book.setAuthor(instantiateAuthor(rs));
                    book.setCategory(instantiateCategory(rs));
                    booksByAuthor.add(book);
            }
            return booksByAuthor;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> findByCategory(String name) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName FROM book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "WHERE LOWER (category.Name) LIKE ?"
            );
            st.setString(1,"%" + name.toLowerCase() + "%");
            rs = st.executeQuery();
            List<Book> findByCategory = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
               findByCategory.add(book);
            }
            return findByCategory;
        }catch (SQLException e){
            throw new DBException(e.getMessage());

        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }




    @Override
    public List<Book> findAll() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, category.Id "
                    +   " as CategoryId, category.Name as CategoryName FROM book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "

            );
            rs = st.executeQuery();
            List<Book> findAllBooks = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                findAllBooks.add(book);
            }
            return findAllBooks;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> orderByYear() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName from book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "ORDER BY book.Year"
            );
            rs = st.executeQuery();
            List<Book> byYear = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                byYear.add(book);
            }
            return byYear;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> orderByYearDesc() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName from book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "ORDER BY book.Year DESC");
            rs = st.executeQuery();
            List<Book> byYearDesc = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                byYearDesc.add(book);
            }
            return byYearDesc;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> orderByCategory() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName from book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "ORDER BY category.Name");
            rs = st.executeQuery();
            List<Book> byCategory = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                byCategory.add(book);
            }
            return byCategory;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> orderByCategoryDesc() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName from book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "ORDER BY category.Name DESC");
            rs = st.executeQuery();
            List<Book> byCategoryDesc = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                byCategoryDesc.add(book);
            }
            return byCategoryDesc;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> orderByAuthor() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName from book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "ORDER BY author.Name");
            rs = st.executeQuery();
            List<Book> byAuthor = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                byAuthor.add(book);
            }
            return byAuthor;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> orderByAuthorDesc() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName from book "
                    +   "INNER JOIN author "
                    +   "ON author.Id = book.AuthorId "
                    +   "INNER JOIN category "
                    +   "ON category.Id = book.CategoryId "
                    +   "ORDER BY author.Name DESC");
            rs = st.executeQuery();
            List<Book> byAuthorDesc = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                byAuthorDesc.add(book);
            }
            return byAuthorDesc;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally{
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> findByFilters(String author, String category, Integer year) {
        PreparedStatement st = null;
        ResultSet rs = null;
        Integer contador = 0;
        String query = "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +  " category.Id as CategoryId, category.Name as CategoryName FROM book"
                    +  " JOIN author ON author.Id = book.AuthorId"
                    +  " JOIN category ON category.Id = book.CategoryId WHERE ";
        if(author != null || category != null || year != null){
            if(author != null){
                query += " LOWER (author.Name) LIKE ?";
                contador++;
            }
            if(category != null){
                if(contador > 0){
                    query += " AND LOWER (category.Name) LIKE ?";
                    contador++;
                }
                else{
                    query += " LOWER (category.Name) LIKE ?";
                    contador++;
                }
            }
            if(year != null){
                if(contador > 0){
                    query += " AND book.year = ?";
                    contador++;
                }
                else{
                    query += " book.year = ?";
                    contador++;
                }
            }
        }else{
            throw new DBException("None of the parameters has a valid value!");
        }
        try{
            st = conn.prepareStatement(query);
            int indice = 1;
            if(author != null){
                st.setString(indice, "%" + author.toLowerCase() + "%");
                indice++;
            }
            if(category != null){
                st.setString(indice, "%" + category.toLowerCase() + "%");
                indice++;
            }
            if(year != null){
                st.setInt(indice, year);
            }
            rs = st.executeQuery();
            List<Book> listBook = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                listBook.add(book);
            }
            return listBook;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> findPage(int page, int pageSize) {
        PreparedStatement st = null;
        ResultSet rs = null;
        int offset = (page - 1) * pageSize;
        try {
            st = conn.prepareStatement(
                    "SELECT book.*, author.Id as AuthorId, author.Name as AuthorName, "
                    +   " category.Id as CategoryId, category.Name as CategoryName from book "
                    +   "INNER JOIN author ON author.Id = book.AuthorId "
                    +   "INNER JOIN category ON category.Id = book.CategoryId "
                    +   "ORDER BY book.Year "
                    +   "LIMIT ? OFFSET ?");
            st.setInt(1,pageSize);
            st.setInt(2, offset);
            rs = st.executeQuery();
            List<Book> findPageBooks = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                findPageBooks.add(book);
            }
            return findPageBooks;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public int countBook() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT COUNT(*) as TotalBooks FROM book"
            );
            rs = st.executeQuery();
            int count = 0;
            if(rs.next()){
                count = rs.getInt("TotalBooks");
            }
            return count;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }
        finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public int countBooksByFilters(String author, String category, Integer year) {
        PreparedStatement st = null;
        ResultSet rs = null;
        int contador = 0;
        String query = "SELECT COUNT(*) as TotalBooks FROM book "
                    +  " INNER JOIN author ON author.Id = book.AuthorId "
                    +  " INNER JOIN category on category.Id = book.CategoryId WHERE ";
        if(author != null || category != null || year != null){
            if (author != null) {
                query += "LOWER (author.Name) LIKE ?";
                contador++;
            }
            if(category != null){
                if(contador > 0){
                    query += " AND LOWER (category.Name) LIKE ?";
                    contador++;
                }
                else{
                    query += " LOWER (category.Name) LIKE ?";
                    contador++;
                }
            }
            if(year != null){
                if(contador > 0){
                    query += " AND book.year = ?";
                    contador++;
                }
                else {
                    query += " book.year = ?";
                    contador++;
                }
            }
        }
        try {
            st = conn.prepareStatement(query);
            int indice = 1;
            if(author != null){
                st.setString(indice, "%" + (author.toLowerCase()) + "%");
                indice++;
            }
            if(category != null){
                st.setString(indice, "%" + category.toLowerCase() + "%");
                indice++;
            }
            if(year != null){
                st.setInt(indice,year);
            }
            rs = st.executeQuery();
            int count = 0;
            if(rs.next()){
                count = rs.getInt("TotalBooks");
            }
            return count;
        }catch (SQLException e){
            throw new DBException(e.getMessage());
        }finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public List<Book> findPageByFilters(String author, String category, Integer year, Integer page, Integer pageSize) {
        PreparedStatement st = null;
        ResultSet rs = null;
        int contador = 0;
        int indice = 1;
        int offset = (page - 1) * pageSize;
        String query = "SELECT book.*,author.Id as AuthorId, author.Name as AuthorName, "
                +      " category.Id as CategoryId, category.Name as CategoryName FROM book "
                +      "INNER JOIN author ON author.Id = book.AuthorId "
                +      "INNER JOIN category ON category.Id = book.CategoryId WHERE ";
        if(author != null || category != null || year != null){
            if(author != null){
                query += " LOWER (author.Name) LIKE ?";
                contador++;
            }
            if(category != null){
                if(contador > 0){
                    query += " AND LOWER (category.Name) LIKE ? ";
                    contador++;
                }
                else{
                    query += " LOWER (category.Name) LIKE ? ";
                    contador++;
                }
            }
            if(year != null){
                if(contador > 0){
                    query += " AND book.year = ? ";
                    contador++;
                }
                else{
                    query += " book.year = ?";
                    contador++;
                }
            }
        }
        else{
            throw new DBException("At least one of the parameters must be valid!");
        }
        query += " ORDER BY book.Year LIMIT ? OFFSET ? ";
        try{
            st = conn.prepareStatement(query);
            if(author != null){
                st.setString(indice, "%" + author.toLowerCase() + "%");
                indice++;
            }
            if(category != null){
                st.setString(indice, "%" + category.toLowerCase() + "%");
                indice++;
            }
            if(year != null){
                st.setInt(indice, year);
                indice++;
            }
            st.setInt(indice, pageSize);
            indice++;
            st.setInt(indice,offset);
            rs = st.executeQuery();
            List<Book> findPageByThisFilters = new ArrayList<>();
            while(rs.next()){
                Book book = instantiateBook(rs);
                findPageByThisFilters.add(book);
            }
            return findPageByThisFilters;
        }
        catch (SQLException e){
            throw new DBException(e.getMessage());
        }
        finally {
            DB.closePreparedStatement(st);
            DB.closeResultSet(rs);
        }
    }

    public Book instantiateBook(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("Id"));
        book.setTitle(rs.getString("Title"));
        book.setYear(rs.getInt("Year"));
        book.setAuthor(instantiateAuthor(rs));
        book.setCategory(instantiateCategory(rs));
        return book;
    }

    public Author instantiateAuthor(ResultSet rs) throws SQLException {
        Author author = new Author();
        author.setId(rs.getInt("AuthorId"));
        author.setName(rs.getString("AuthorName"));
        return author;
    }

    public Category instantiateCategory(ResultSet rs) throws SQLException {
        Category category = new Category();
        category.setId(rs.getInt("CategoryId"));
        category.setName(rs.getString("CategoryName"));
        return category;
    }
}