package spring.boot.readdata.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "books")
public class Book {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(nullable = false)
  private Long id;

  @Column(unique = true, nullable = false)
  private String openLibraryKey;
  private String title;
  private String author;
  private String authorKey;
  private Integer firstPublishYear;
  private Integer editionCount;
  private Long coverId;
  private Boolean hasFulltext;
  private Boolean publicScan;

}
