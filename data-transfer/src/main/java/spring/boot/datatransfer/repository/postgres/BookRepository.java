package spring.boot.datatransfer.repository.postgres;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.boot.datatransfer.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}