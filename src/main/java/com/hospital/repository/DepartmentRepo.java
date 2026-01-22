package com.hospital.repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.hospital.model.Department;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class DepartmentRepo {

    private final JdbcTemplate jdbcTemplate;

    public boolean addDepartment(Department d) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        String sql = "INSERT INTO Department(name,location) VALUES (?,?)";

        int rowsAffected = jdbcTemplate.update(connection -> {

            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, d.getName());
            ps.setString(2, d.getLocation());

            return ps;
        }, keyHolder);

        if (rowsAffected > 0) {
            d.setDepartmentId(keyHolder.getKey().intValue());
            return true;
        }

        return false;
    }

    public boolean deleteDepartment(int id) {
        String sql = "Delete From Department where department_id=?";
        return jdbcTemplate.update(sql, id) > 0;
    }

    public List<Department> getAllDepartments() {
        String sql = "SELECT * FROM Department";

        RowMapper<Department> rowMapper = (rs, rowNum) -> {

            Department dept = new Department();
            dept.setDepartmentId(rs.getInt("department_id"));
            dept.setName(rs.getString("name"));
            dept.setLocation(rs.getString("location"));
            return dept;
        };

        return jdbcTemplate.query(sql, rowMapper);
    }

    public boolean updateDepartment(Department dept) {
        String sql = "UPDATE Department SET Name=?, location=? " +
                "WHERE department_id=?";

        int rowsAffected = jdbcTemplate.update(sql,
                dept.getName(),
                dept.getLocation(),
                dept.getDepartmentId());

        System.out.println(rowsAffected);
        return rowsAffected > 0;

    }

    public Department getDepartmentById(int id) {
        String sql = "Select * from Department WHERE department_id=?";

        RowMapper<Department> rowMapper = (rs, rowNum) -> {

            Department dept = new Department();
            dept.setDepartmentId(rs.getInt("department_id"));
            dept.setName(rs.getString("name"));
            dept.setLocation(rs.getString("location"));
            return dept;
        };
        try {

            return jdbcTemplate.queryForObject(sql, rowMapper, id);

        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
