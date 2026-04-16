package spring.boot.datatransfer.runner;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import spring.boot.datatransfer.service.OracleInsertService;
import spring.boot.datatransfer.service.PostgresSelectService;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataTransferRunner implements CommandLineRunner {

  private final OracleInsertService oracleInsertService;
  private final PostgresSelectService postgresSelectService;

  @Override
  public void run(String... args) {
    log.info("Data transfer started...");

    postgresSelectService.fetchAndTransfer(oracleInsertService);

    log.info("Data transfer finished!");
  }
}