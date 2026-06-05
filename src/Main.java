import db.DB;
import model.dao.AuthorDao;
import model.dao.BookDao;
import model.dao.CategoryDao;
import model.dao.DaoFactory;
import model.dao.impl.AuthorDaoJDBC;
import model.entities.Author;
import model.entities.Book;
import model.entities.Category;
import model.service.BookService;

import java.sql.Connection;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    DB.getConnection();

    /*System.out.println("=== TESTE 1: Inserção de author no banco");
    AuthorDao authorDao = DaoFactory.createAuthorDao();
    Author author = new Author();
    author.setName("Carl Jung");
    authorDao.insert(author);
    System.out.println("New author inserted!");*/

    /*System.out.println("=== TESTE 2: Alteração do author no banco com update");
    Author author = new Author();
    author.setName("Augusto Curry");
    author.setId(2);
    authorDao.update(author);
    System.out.println("Novo autor alterado!");

    System.out.println("=== TESTE 3: Deletando um usuário pelo Id");
    authorDao.deleteById(4);
    System.out.println("Usuário deletado!");*/

    /*System.out.println("=== TESTE 4: Encontrando um autor pelo Id");
    System.out.println(authorDao.findById(2));

    System.out.println("=== TESTE 5: Retornando todos os autores");
    List<Author> authors = authorDao.findAll();
    for(Author a : authors){
        System.out.println(a);
    }*/

    /*System.out.println("===TESTE 1: inserção de nova cagetoria");
    CategoryDao categoryDao = DaoFactory.createCategoryDao();
    Category category = new Category();
    category.setName("Conto");
    categoryDao.insert(category);
    System.out.println("Nova categoria inserida!");*/

    /*System.out.println("===TESTE 2: atualização de categoria");
    Category category = new Category();
    category.setName("Aventura");
    category.setId(4);
    categoryDao.update(category);*/

    /*System.out.println("===TESTE 3: deletando categoria");
    System.out.println("Categoria deletada!");*/

    /*System.out.println("===TESTE 4: Achando categoria pelo Id");
    System.out.println(categoryDao.findById(3));*/

    /*System.out.println("===TESTE 5: Listando todas as categorias");
    List<Category> categories = categoryDao.findAll();
    for(Category c : categories){
        System.out.println(c);
    }*/
    /*System.out.println("===TESTE 1: inserindo livro no banco");
    BookDao bookDao = DaoFactory.createBookDao();
    Author author = new Author();
    Category category = new Category();
    Book book = new Book();
    book.setTitle("O Livro Vermelho");
    book.setYear(2009);
    author.setId(24);
    category.setId(32);
    book.setAuthor(author);
    book.setCategory(category);
    bookDao.insert(book);
    System.out.println("Livro inserido!");*/


    /*System.out.println("===TESTE 2: Buscando livro no banco");
    System.out.println(bookDao.findById(6));*/

    /*System.out.println("===TESTE 3: Atualizando livro no banco");
    Book book = bookDao.findById(13);
    book.setTitle("Dom Casmurro");
    bookDao.update(book);
    System.out.println("Atualizado!");*/

    /*System.out.println("===TESTE 4: Buscando livro no banco pelo ano");
    List<Book> books = bookDao.findByYear(1955);
    for(Book b : books) {
        System.out.println(b);
    }
    System.out.println("===TESTE 5: Buscando livros por autores===");
        List<Book> booksByAuthor = bookDao.findByAuthor("tolkien");
        for (Book c : booksByAuthor) {
            System.out.println(c);
        }*/

        System.out.println("===TESTE 6: Buscando todos os livros===");
        BookService bookService = new BookService();
        /*List<Book> allBooks = bookDao.findAll();
        for (Book d : allBooks) {
            System.out.println(d);
        }*/

    /*System.out.println("===TESTE 7: Buscando por categorias===");
    List<Book> list = bookDao.findByCategory("ciencias sociais");
    for(Book l : list){
        System.out.println(l);
    }*/

    /*System.out.println("===TESTE 8: Achando uma determinada página===");
    List<Book> list = bookService.findPage(2,5);
    for(Book b : list){
        System.out.println(b);
    }*/

    /*System.out.println("===TESTE 8: Listando ordenado por ano crescente====");
    List<Book> list = bookService.findByFilters(null,null,null);
    for(Book b : list){
        System.out.println(b);
    }*/

    /*System.out.println("===TESTE 9:Contando a quantidade de livros===");
    System.out.println(bookService.countBook());*/

    /*System.out.println("===TESTE 10:Contando livros por filtros===");
    System.out.println(bookService.countBooksByFilters("tolkien","fantasia",1955));*/

    System.out.println("===TESTE 11:Paginação de livros por filtro===");
    List<Book> books = bookService.findPageByFilters(null,null,219,1,5);
    for(Book b : books){
        System.out.println(b);
    }
    }

