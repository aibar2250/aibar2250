package jobportal;

import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.Map;

@Configuration
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        String url = "jdbc:postgresql://localhost:5432/jobportal_db";
        String user = "postgres";
        String pass = "1234";

        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("org.postgresql.Driver");
        ds.setUrl(url);
        ds.setUsername(user);
        ds.setPassword(pass);
        return ds;
    }

    @Bean
    public HibernatePropertiesCustomizer hibernateCustomizer() {
        return (Map<String, Object> props) -> {
            props.put("hibernate.hbm2ddl.auto", "none");
        };
    }
}
