package com.codeWithharry.repo;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.codeWithharry.entity.Emp;

@Repository
public class EmpRepository {

	@Autowired
    private JdbcTemplate jdbcTemplate;

    // RowMapper to convert ResultSet → User object
    private final RowMapper<Emp> userRowMapper = (rs, rowNum) -> 
        new Emp(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("email")
        );

// create insert 
	  public Emp insert(Emp emp) {
		  String sql = "INSERT INTO emps (name, email) VALUES (?, ?) RETURNING id";
		  Long id = jdbcTemplate.queryForObject(sql, Long.class, emp.getName(), emp.getEmail());
	        emp.setId(id);
	        
		  return emp;
		  
	  }
	// READ (all users)
	    public List<Emp> findAll() {
	        String sql = "SELECT * FROM emps";
	        return jdbcTemplate.query(sql, userRowMapper);
	    }

	    // READ (by ID)
	    public Emp findById(Long id) {
	        String sql = "SELECT * FROM users WHERE id = ?";
	        return jdbcTemplate.queryForObject(sql, userRowMapper, id);
	    }

	    // UPDATE
	    public Emp update(Emp emp) {
	        String sql = "UPDATE emps SET name = ?, email = ? WHERE id = ?";
	        jdbcTemplate.update(sql, emp.getName(), emp.getEmail(), emp.getId());
	        return emp;
	    }

	    // DELETE
	    public void deleteById(Long id) {
	        String sql = "DELETE FROM emps WHERE id = ?";
	        jdbcTemplate.update(sql, id);
	    }
	  
	 
	 
	 
}
