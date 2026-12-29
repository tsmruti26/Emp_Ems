package com.ems;

import java.util.Properties;
import javax.sql.DataSource;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
@EnableWebMvc
@EnableTransactionManagement
@ComponentScan("com.ems")
public class AppConfig implements WebMvcConfigurer {
    public void configureViewResolvers(ViewResolverRegistry registry) {
        registry.jsp("/WEB-INF/views/", ".jsp");
    }

    @Bean
    public DataSource dataSource() {
        String user = System.getenv("EMS_DB_USER");
        String password = System.getenv("EMS_DB_PASSWORD");
        if (user == null || password == null) {
            throw new IllegalStateException("Set EMS_DB_USER and EMS_DB_PASSWORD");
        }
        DriverManagerDataSource ds = new DriverManagerDataSource(
            System.getenv().getOrDefault("EMS_DB_URL", "jdbc:mysql://localhost:3306/emsdb?createDatabaseIfNotExist=true"), user, password);
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        return ds;
    }

    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean sf = new LocalSessionFactoryBean();
        sf.setDataSource(dataSource());
        sf.setPackagesToScan("com.ems");
        Properties p = new Properties();
        p.setProperty("hibernate.hbm2ddl.auto", "update");
        sf.setHibernateProperties(p);
        return sf;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sf) {
        return new HibernateTransactionManager(sf);
    }
}
