package com.re.hackathong.ss13;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Properties;
import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();

        // 1. Thiết lập nguồn dữ liệu (DataSource)
        sessionFactory.setDataSource(dataSource);

        // 2. Chỉ định package chứa các Entity (ví dụ: Medicine, Prescription)
        sessionFactory.setPackagesToScan("com.pharmacy.entity");

        // 3. Cấu hình các thuộc tính Hibernate quan trọng
        Properties props = new Properties();

        // Chọn Dialect phù hợp với phiên bản MySQL đang dùng
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");

        // Tự động tạo/cập nhật bảng từ Java Class
        props.put("hibernate.hbm2ddl.auto", "update");

        // Hiển thị câu lệnh SQL ra console để dễ debug (tùy chọn)
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");

        sessionFactory.setHibernateProperties(props);

        return sessionFactory;
    }
}