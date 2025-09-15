package com.dat.api.csmis.config;


import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
/**
 * CsmisConfig Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.dat.api.csmis.repository",
        entityManagerFactoryRef = "csmisEntityManagerFactory",
        transactionManagerRef = "csmisTransactionManager"
)
@ConditionalOnProperty(prefix = "spring.datasource.csmis", name = "enabled", havingValue = "true")
public class CsmisConfig {

    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.csmis")
    public DataSourceProperties csmisProps() {
        return new DataSourceProperties();
    }

    @Bean(name = "csmisDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.csmis")
    public DataSource csmisDataSource() {
        return csmisProps()
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean(name = "csmisEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean csmisEntityManagerFactory(EntityManagerFactoryBuilder builder,
                                                                            @Qualifier("csmisDataSource") DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.dat.api.csmis.model")
                .persistenceUnit("csmis")
                .build();
    }

    @Bean(name = "csmisTransactionManager")
    public PlatformTransactionManager csmisTransactionManager(@Qualifier("csmisEntityManagerFactory") EntityManagerFactory factory) {

        return new JpaTransactionManager(factory);

    }
}
