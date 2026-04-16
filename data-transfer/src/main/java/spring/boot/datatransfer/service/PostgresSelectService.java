package spring.boot.datatransfer.service;


import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import spring.boot.datatransfer.entity.Book;
import spring.boot.datatransfer.repository.postgres.BookRepository;

@Slf4j
@Service
public class PostgresSelectService {

  private final BookRepository bookRepository;

  public PostgresSelectService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public void fetchAndTransfer(OracleInsertService oracleInsertService) {
    int page = 0;
    int size = 500;
    int totalTransferred = 0;

    while (true) {
      PageRequest pageable = PageRequest.of(page, size);
      List<Book> books = bookRepository.findAll(pageable).getContent();

      if (books.isEmpty()) break;

      oracleInsertService.insertAll(books);
      totalTransferred += books.size();
      log.info("Transfer: {} ta | Jami: {}", books.size(), totalTransferred);

      page++;
    }

    log.info("Hammasi tugadi! Jami: {} ta", totalTransferred);
  }
}
