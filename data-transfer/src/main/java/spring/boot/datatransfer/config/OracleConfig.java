package spring.boot.datatransfer.config;

import java.util.Objects;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories(
    basePackages = "spring.boot.datatransfer.repository.oracle",
    entityManagerFactoryRef = "oracleEntityManagerFactory",
    transactionManagerRef = "oracleTransactionManager"
)
public class OracleConfig {

  @Bean
  @Primary
  @ConfigurationProperties("spring.datasource.oracle")
  public DataSourceProperties oracleDataSourceProperties() {
    return new DataSourceProperties();
  }

  @Bean
  @Primary
  public DataSource oracleDataSource() {
    return oracleDataSourceProperties()
        .initializeDataSourceBuilder()
        .build();
  }

  @Bean
  @Primary
  public LocalContainerEntityManagerFactoryBean oracleEntityManagerFactory(
      EntityManagerFactoryBuilder builder
  ) {
    return builder
        .dataSource(oracleDataSource())
        .packages("spring.boot.datatransfer.entity")
        .persistenceUnit("oracle")
        .build();
  }

  @Bean
  @Primary
  public PlatformTransactionManager oracleTransactionManager(
      @Qualifier("oracleEntityManagerFactory")
      LocalContainerEntityManagerFactoryBean oracleEntityManagerFactory
  ) {
    return new JpaTransactionManager(
        Objects.requireNonNull(oracleEntityManagerFactory.getObject())
    );
  }
}


