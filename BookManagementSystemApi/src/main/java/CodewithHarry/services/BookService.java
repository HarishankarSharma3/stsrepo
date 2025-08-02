package CodewithHarry.services;

import java.util.List;

import CodewithHarry.entities.Book;

public interface BookService {

	Book createBook(Book book);
	
	Book updateBook(Book book,Long id);
	
	Book getSingleBook(Long id);
	
	List<Book> getAllBook();
	
	void deleteBook(Long id);
}
