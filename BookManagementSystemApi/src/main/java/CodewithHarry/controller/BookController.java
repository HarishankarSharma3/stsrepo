package CodewithHarry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entities.Book;
import CodewithHarry.services.BookService;

@RestController
@RequestMapping("/apis/book")
public class BookController {

	@Autowired
	private BookService service;
	//insert
	@PostMapping("/")
	public ResponseEntity<Book> RegisterBoo(@RequestBody Book book){
		Book createBook = service.createBook(book);
		return new ResponseEntity<>(createBook,HttpStatus.CREATED);
		}
	
	//update
	@PutMapping("/{id}")
	public ResponseEntity<Book> updateBookData(
			@RequestBody Book book,
			@PathVariable("id")Long id){
		
		Book updateBook = service.updateBook(book, id);
		return new ResponseEntity<Book>(updateBook,HttpStatus.OK);
		}
	//delete
	@DeleteMapping("/{id}")
	 public ResponseEntity<Book> deleteBooKData(
			 @PathVariable Long id){
		service.deleteBook(id);
		return new ResponseEntity<Book>(HttpStatus.OK);
		 
	 }
	
	//get book
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookS(
			@PathVariable Long id){
		Book singleBook = service.getSingleBook(id);
		return new ResponseEntity<Book>(singleBook,HttpStatus.OK);
		
	}
	//get all Book
	@GetMapping("/")
	public ResponseEntity<List<Book>> getAllBooks(){
		List<Book> allBook = service.getAllBook();
		
		return new ResponseEntity<List<Book>>(allBook,HttpStatus.OK);
		
	}
	
}
