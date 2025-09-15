/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

/**
 * WfhDataSourceConfig Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.dat.api.wfh.repository",
        entityManagerFactoryRef = "wfhEntityManagerFactory",
        transactionManagerRef = "wfhTransactionManager"
)
@ConditionalOnProperty(prefix = "spring.datasource.wfh", name = "enabled", havingValue = "true")
public class WfhDataSourceConfig {

    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.wfh")
    @Primary
    public DataSourceProperties wfhProps() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean(name = "wfhDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.wfh")
    public DataSource wfhDataSource() {
        return wfhProps().initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }

    @Primary
    @Bean(name = "wfhEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean wfhEntityManagerFactory(EntityManagerFactoryBuilder builder,
                                                                          @Qualifier("wfhDataSource") DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.dat.api.wfh.model")
                .persistenceUnit("wfh")
                .build();

    }

    @Primary
    @Bean(name = "wfhTransactionManager")
    public PlatformTransactionManager wfhTransactionManager(
            @Qualifier("wfhEntityManagerFactory") EntityManagerFactory factory) {
        return new JpaTransactionManager(factory);
    }


}
