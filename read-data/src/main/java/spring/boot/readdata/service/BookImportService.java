package spring.boot.readdata.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.boot.readdata.entity.Book;
import spring.boot.readdata.repository.BookRepository;

@Slf4j
@Service
public class BookImportService {

  private final BookRepository bookRepository;
  private final BookImportService self; // o'zini inject qilish

  public BookImportService(BookRepository bookRepository,
      @Lazy BookImportService self) {
    this.bookRepository = bookRepository;
    this.self = self;
  }

  // @Transactional YO'Q — bu metod transaction emas
  public void importFromFile(String filePath) throws Exception {
    List<Book> batch = new ArrayList<>();
    int totalSaved = 0;

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
      String line;

      while ((line = reader.readLine()) != null) {
        line = line.trim();
        if (line.isEmpty() || line.startsWith("--") || line.startsWith("INSERT")) continue;

        line = line.replaceAll("[,;]$", "").trim();

        Book book = parseLine(line);
        if (book != null) {
          batch.add(book);
        }

        if (batch.size() == 100) {
          self.saveBatch(batch); // alohida transaction
          totalSaved += batch.size();
          log.info("Saqlandi: {} ta | Jami: {}", batch.size(), totalSaved);
          batch.clear();
        }
      }

      if (!batch.isEmpty()) {
        self.saveBatch(batch);
        totalSaved += batch.size();
      }
    }

    log.info("Import tugadi! Jami: {} ta", totalSaved);
  }

  @Transactional // faqat shu metod transaction
  public void saveBatch(List<Book> books) {
    bookRepository.saveAll(books);
  }

  private Book parseLine(String line) {
    try {
      line = line.replaceAll("^\\(|\\)$", "");

      java.util.regex.Pattern p = java.util.regex.Pattern.compile(
          "'([^']*)', '([^']*)', '([^']*)', '([^']*)', (\\d+), (\\d+), (\\d+), (true|false), (true|false)"
      );
      java.util.regex.Matcher m = p.matcher(line);

      if (m.find()) {
        Book book = new Book();
        book.setOpenLibraryKey(m.group(1));
        book.setTitle(m.group(2));
        book.setAuthor(m.group(3));
        book.setAuthorKey(m.group(4));
        book.setFirstPublishYear(Integer.parseInt(m.group(5)));
        book.setEditionCount(Integer.parseInt(m.group(6)));
        book.setCoverId(Long.parseLong(m.group(7)));
        book.setHasFulltext(Boolean.parseBoolean(m.group(8)));
        book.setPublicScan(Boolean.parseBoolean(m.group(9)));
        return book;
      }
    } catch (Exception e) {
      log.warn("Parse xatolik: {}", line);
    }
    return null;
  }
}
