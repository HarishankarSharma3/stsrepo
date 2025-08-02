package CodewithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.entities.Book;
import CodewithHarry.repo.BookRepo;
import CodewithHarry.services.BookService;
@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepo repo;
	@Override
	public Book createBook(Book book) {
		return repo.save(book);
	}

	@Override
	public Book updateBook(Book book, Long id) {
		Book bk = repo.findById(id)
			.orElseThrow(()-> new RuntimeException("Book Id NotFound"+id));
		bk.setTitle(book.getTitle());
		bk.setAuthor(book.getAuthor());
		bk.setPrice(book.getPrice());
		Book updateBook = repo.save(bk);
		return updateBook;
	}

	

	@Override
	public List<Book> getAllBook() {
		List<Book> getAllBook = repo.findAll();
		return getAllBook;
	}

	@Override
	public Book getSingleBook(Long id) {
		Book getBook = repo.findById(id).orElseThrow(()-> new RuntimeException("Book Id NotFound"+id));
		 return getBook;
	}

	@Override
	public void deleteBook(Long id) {
		Book deletebook = repo.findById(id)
				.orElseThrow(()-> new RuntimeException("Bood Id not Found"+id));
	           repo.delete(deletebook);
	}


	

	

}
