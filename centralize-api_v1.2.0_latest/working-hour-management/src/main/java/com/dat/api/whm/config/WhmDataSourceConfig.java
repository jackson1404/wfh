/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.whm.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.persistenceunit.PersistenceUnitManager;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * WhmDataSourceConfig Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.dat.api.whm.repository",
        entityManagerFactoryRef = "whmEntityManagerFactory",
        transactionManagerRef = "whmTransactionManager"
)
@ConditionalOnProperty(prefix = "spring.datasource.whm", name = "enabled", havingValue = "true")
public class WhmDataSourceConfig {

    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.whm")
    public DataSourceProperties whmProps() {
        return new DataSourceProperties();
    }

    @Bean(name = "whmDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.whm")
    public DataSource whmDataSource() {
        return whmProps().initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }

    @Bean(name = "whmEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean whmEntityManagerFactory(EntityManagerFactoryBuilder builder,
                                                                          @Qualifier("whmDataSource") DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.dat.api.whm.model")
                .persistenceUnit("whm")
                .build();

    }

    @Bean(name = "whmTransactionManager")
    public PlatformTransactionManager whmTransactionManager(
            @Qualifier("whmEntityManagerFactory") EntityManagerFactory factory) {
        return new JpaTransactionManager(factory);
    }


}
