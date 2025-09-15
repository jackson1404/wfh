/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.event.config;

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
 * EcsDatasourceConfig Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.dat.api.event.repository",
        entityManagerFactoryRef = "ecsEntityManagerFactory",
        transactionManagerRef = "ecsTransactionManager"
)
@ConditionalOnProperty(prefix = "spring.datasource.ecs", name = "enabled", havingValue = "true")
public class EcsDatasourceConfig {

    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.ecs")
    public DataSourceProperties ecsProps() {
        return new DataSourceProperties();
    }

    @Bean(name = "ecsDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.ecs")
    public DataSource ecsDataSource() {
        return ecsProps().initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }

    @Bean(name = "ecsEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean ecsEntityManagerFactory(EntityManagerFactoryBuilder builder,
                                                                          @Qualifier("ecsDataSource") DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.dat.api.event.model")
                .persistenceUnit("ecs")
                .build();

    }

    @Bean(name = "ecsTransactionManager")
    public PlatformTransactionManager ecsTransactionManager(
            @Qualifier("ecsEntityManagerFactory") EntityManagerFactory factory) {
        return new JpaTransactionManager(factory);
    }


}