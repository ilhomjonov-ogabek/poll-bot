package spring.boot.datatransfer.service;

import java.util.List;
import javax.sql.DataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import spring.boot.datatransfer.entity.Book;

@Slf4j
@Service
public class OracleInsertService {

  private final JdbcTemplate oracleJdbcTemplate;

  public OracleInsertService(@Qualifier("oracleDataSource") DataSource oracleDataSource) {
    this.oracleJdbcTemplate = new JdbcTemplate(oracleDataSource);
  }

  public void insertAll(List<Book> books) {
    String sql = """
                INSERT INTO books
                (id,open_library_key, title, author, author_key, first_publish_year, edition_count, cover_id, has_fulltext, public_scan)
                VALUES (?,?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

    List<Object[]> batchArgs = books.stream()
        .map(b -> new Object[]{
            b.getId(),
            b.getOpenLibraryKey(),
            b.getTitle(),
            b.getAuthor(),
            b.getAuthorKey(),
            b.getFirstPublishYear(),
            b.getEditionCount(),
            b.getCoverId(),
            b.getHasFulltext(),
            b.getPublicScan()
        })
        .toList();

    oracleJdbcTemplate.batchUpdate(sql, batchArgs);
    log.info("Oracle ga {} ta kitob saqlandi.", books.size());
  }
}
