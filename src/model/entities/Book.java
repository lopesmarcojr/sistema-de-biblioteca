package model.entities;

import java.util.Objects;

public class Book {

    private Integer Id;
    private String title;
    private Integer year;

    private Author author;
    private Category category;

    public Book(){

    }

    public Book(Integer id, String title, Integer year, Author author, Category category) {
        Id = id;
        this.title = title;
        this.year = year;
        this.author = author;
        this.category = category;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(Id, book.Id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(Id);
    }

    @Override
    public String toString() {
        return
                "Título: " + title +
                ", Ano: " + year +
                ", Autor: " + author +
                ", Categoria: " + category + "\n";
    }
}
