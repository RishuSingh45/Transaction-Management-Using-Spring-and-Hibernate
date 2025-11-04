package com.example.bank.config; // <-- MUST MATCH YOUR FOLDERS

import org.apache.commons.dbcp2.BasicDataSource; // You might need to add this pom dependency if it's red
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate6.HibernateTransactionManager;
import org.springframework.orm.hibernate6.LocalSessionFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@ComponentScan(basePackages = "com.example.bank") // Scan all our packages
@EnableTransactionManagement // This enables @Transactional
public class AppConfig {

    // Bean for the Database Connection Pool
    @Bean
    public DataSource dataSource() {
        // Using BasicDataSource for connection pooling
        BasicDataSource ds = new BasicDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/spring_tx_demo");
        // !!! CHANGE THESE to your MySQL username and password !!!
        ds.setUsername("YOUR_MYSQL_USERNAME");
        ds.setPassword("YOUR_MYSQL_PASSWORD");

        ds.setInitialSize(5); // Start with 5 connections
        return ds;
    }

    // Bean for the Hibernate SessionFactory
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);

        // Tell Hibernate where to find our @Entity classes
        sessionFactory.setPackagesToScan("com.example.bank.model");

        // Set Hibernate properties
        Properties hibernateProps = new Properties();
        hibernateProps.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        hibernateProps.setProperty("hibernate.show_sql", "true");
        hibernateProps.setProperty("hibernate.hbm2ddl.auto", "update"); // Creates/updates tables

        sessionFactory.setHibernateProperties(hibernateProps);
        return sessionFactory;
    }

    // Bean for managing the transactions
    @Bean
    public PlatformTransactionManager transactionManager(LocalSessionFactoryBean sessionFactory) {
        HibernateTransactionManager txManager = new HibernateTransactionManager();
        txManager.setSessionFactory(sessionFactory.getObject()); // Pass in the session factory
        return txManager;
    }
}

