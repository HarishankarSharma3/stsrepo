package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entities.Book;

public interface BookRepo extends JpaRepository<Book, Long> {

}
