package br.com.carstore.carstore.dao;


import br.com.carstore.carstore.dto.carDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CarDao {

    private final JdbcTemplate jdbc;

    public CarDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<carDTO> rowMapper = new RowMapper<>() {

        @Override
        public carDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
            carDTO dto = new carDTO();
            dto.setId(rs.getString("id"));
            dto.setName(rs.getString("name"));
            dto.setColor(rs.getString("color"));
            return dto;
        }

    };

    // SELECT * FROM car -> List<CarDTO>
    public List<carDTO> findAll() {

        String sql = "SELECT * FROM car";

        return jdbc.query(sql, rowMapper);

    }

    // INSERT INTO car (name, color)
    public void save(carDTO carDTO) {

        String sql = "INSERT INTO car (name, color) VALUES (?, ?)";

        jdbc.update(sql, carDTO.getName(), carDTO.getColor());

    }

    // DELETE FROM car WHERE id = ?
    public void deleteById(String id) {

        String sql = "DELETE FROM car WHERE id = ?";

        jdbc.update(sql, Long.valueOf(id));

    }

    // UPDATE car SET name = ?, color = ? WHERE id = ?
    public void update(String id, carDTO carDTO) {

        String sql = "UPDATE car SET name = ?, color = ? WHERE id = ?";

        jdbc.update(sql, carDTO.getName(), carDTO.getColor(), Long.valueOf(id));

    }

    public carDTO findById(String id) {

        String sql = "SELECT * FROM CAR WHERE id = ?";

        return jdbc.queryForObject(sql, rowMapper, Long.valueOf(id));

    }

}