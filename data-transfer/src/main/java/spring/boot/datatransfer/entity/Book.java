package spring.boot.datatransfer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "books")
@Getter
@Setter
public class Book {

  @Id
  private Long id;

  private String title;

  private String author;

  @Column(name = "author_key")
  private String authorKey;

  @Column(name = "cover_id")
  private String coverId;

  @Column(name = "edition_count")
  private Integer editionCount;

  @Column(name = "first_publish_year")
  private Integer firstPublishYear;

  @Column(name = "has_fulltext")
  private Boolean hasFulltext;

  @Column(name = "open_library_key")
  private String openLibraryKey;

  @Column(name = "public_scan")
  private Boolean publicScan;
}