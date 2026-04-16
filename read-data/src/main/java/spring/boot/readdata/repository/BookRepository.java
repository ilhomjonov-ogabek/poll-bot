package spring.boot.readdata.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.boot.readdata.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

  boolean existsByOpenLibraryKey(String openLibraryKey);


}