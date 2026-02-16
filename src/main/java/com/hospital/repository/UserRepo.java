package com.hospital.repository;

import com.hospital.model.dto.userUpdate;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import com.hospital.model.Role;
import com.hospital.model.User;

import lombok.RequiredArgsConstructor;

import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class UserRepo {

    private final JdbcTemplate jdbcTemplate;
    private final BCryptPasswordEncoder passwordEncoder;

    // Add a new user
    public User addUser(User user) {
        String sql = "INSERT INTO users (username, full_name, role, password) " +
                "VALUES (?, ?, ?::role_type, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        System.out.println(user);

        try {
            int rowsAffected = jdbcTemplate.update(connection -> {

                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"user_id","created_at"});
                ps.setString(1, user.getUserName());
                ps.setString(2, user.getFullName());
                ps.setString(3, user.getRole().name());
                ps.setString(4, user.getPassword());
                return ps;
            }, keyHolder);
            if (rowsAffected > 0) {
                Map<String, Object> keys = keyHolder.getKeys();
                user.setUserId((Integer) keys.get("user_id"));

                // Convert Timestamp to LocalDateTime if using Java 8+
                Timestamp createdAt = (Timestamp) keys.get("created_at");
                user.setCreatedAt(createdAt.toLocalDateTime());
                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error while inserting user: " + e.getMessage());
        }
        return null;
    }

    // Update an existing user
    public User updateUser(int userId, userUpdate user) {
        StringBuilder sql = new StringBuilder("UPDATE users SET ");
        List<Object> params = new ArrayList<>();

        if (user.getUserName() != null) {
            sql.append("username = ?, ");
            params.add(user.getUserName());
        }

        if (user.getFullName() != null) {
            sql.append("full_name = ?, ");
            params.add(user.getFullName());
        }

        if (user.getRole() != null) {
            sql.append("role = ?::role_type, ");
            params.add(user.getRole().toString());
        }

        // Nothing to update
        if (params.isEmpty()) {
            throw new IllegalArgumentException("No fields provided for update");
        }

        sql.setLength(sql.length() - 2);

        sql.append(" WHERE user_id = ? ");
        params.add(userId);

        sql.append(" RETURNING user_id, username, full_name, role");

        return jdbcTemplate.queryForObject(
                sql.toString(),
                userRowMapper,
                params.toArray()
        );
    }
    public int updateUserPassword(int userId,String newPassword) {

        String sql = "UPDATE users SET password = ? " +
                "WHERE user_id = ?";

        int rowsAffected= jdbcTemplate.update(sql,
                newPassword,
                userId
        );
        return Math.max(rowsAffected, 0);
    }

    // Soft delete user (deactivate)
    public void deleteUser(int userId) {
        String sql = "UPDATE users SET status = false WHERE user_id = ?";
        jdbcTemplate.update(sql, userId);
    }

    // Get a user by username
    public User getUserByUsername(String username) {
        try {
            String sql = "SELECT * FROM users WHERE username = ? AND status = true";
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUserName(rs.getString("username"));
                user.setFullName(rs.getString("full_name"));
                // Map role to the Role enum
                user.setRole(Role.valueOf(rs.getString("role")));
                user.setStatus(rs.getBoolean("status"));
                user.setPassword(rs.getString("password"));
                user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                return user;
            }, username);

        } catch (EmptyResultDataAccessException e) {
            return null;  // User not found or inactive
        }
    }

    // Authenticate user by username and password
    public boolean authenticateUser(String username, String password) {
        User user = getUserByUsername(username);

        return user != null && passwordEncoder.matches(password, user.getPassword());  // Authentication success
// Authentication failure
    }
    private final RowMapper<User> userRowMapper = (rs, rowNum) -> {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUserName(rs.getString("username"));
        user.setFullName(rs.getString("full_name"));
        user.setRole(Role.valueOf(rs.getString("role")));
        return user;
    };
}
