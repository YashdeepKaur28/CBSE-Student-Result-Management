package com.appsquadz;

import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;

public class UserDaoJdbc implements UserDao {

    private JdbcTemplate jdbcTemplate;

    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public boolean validate(String username, String password) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ? AND password = ?";
        Integer count = jdbcTemplate.queryForObject(
                sql, new Object[]{username, password}, Integer.class);
        return count != null && count > 0;
    }

    public int register(String username, String password) {
        String sql = "INSERT INTO users VALUES (?, ?)";
        return jdbcTemplate.update(sql, username, password);
    }
}