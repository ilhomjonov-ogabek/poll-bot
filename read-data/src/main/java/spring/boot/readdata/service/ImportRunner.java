package spring.boot.readdata.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class ImportRunner implements ApplicationRunner {

  private final BookImportService bookImportService;

  public ImportRunner(BookImportService bookImportService) {
    this.bookImportService = bookImportService;
  }

  @Override
  public void run(ApplicationArguments args) throws Exception {
    bookImportService.importFromFile("D:/Downloads/books_insert.txt");
  }
}