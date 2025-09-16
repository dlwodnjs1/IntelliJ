package spring;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

@Component
public class VisitorDao {
	
	private JdbcTemplate jdbcTemplate;
	
	public VisitorDao(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}

	public int count(String loc) {
		return jdbcTemplate.queryForObject("select count(*) from member where loc = ?", Integer.class, loc);
	}
	
	public List<Visitor> selectAll() {
		return jdbcTemplate.query("select * from member",
				(rs, rowNum) -> {
					Visitor v = new Visitor(rs.getLong("id"), rs.getString("name"), 
			                rs.getString("message"), rs.getString("loc"),
			                rs.getTimestamp("regdate") == null ? null : rs.getTimestamp("regdate").toLocalDateTime());
					return v;
				});
	}
	
	public Visitor selectByEmail1(String email) {
		List<Visitor> results = jdbcTemplate.query("select * from member where loc = ?",
				(rs, rowNum) -> {
					Visitor mem = new Visitor(rs.getLong("id"), rs.getString("name"), 
			                rs.getString("message"), rs.getString("loc"),
			                rs.getTimestamp("regdate").toLocalDateTime());
					return mem;
				}
//				new RowMapper<Member>() {
//
//					@Override
//					public Member mapRow(ResultSet rs, int rowNum) throws SQLException {
//						Member mem = new Member(rs.getLong("id"), rs.getString("email"), 
//				                rs.getString("password"), rs.getString("name"),
//				                rs.getTimestamp("regdate").toLocalDateTime());
//						return mem;
//					}
//			
//		        }
		
		, email);
		return results.isEmpty() ? null : results.get(0);
	}
	
	public Visitor selectByEmail2(String loc) {
		return jdbcTemplate.queryForObject("select * from member where email = ?",
				new BeanPropertyRowMapper<>(Visitor.class)
				,loc);
	}
	
	
	public void insert(Visitor v) {
        jdbcTemplate.update(
            "INSERT INTO member (email, name, password, regdate) VALUES (?, ?, ?, ?)",
            v.getEmail(), v.getName(), v.getPassword(), LocalDateTime.now()
        );
    }
	
	public void insert2(Member member) {
		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(
				(con) -> {
					PreparedStatement pstmt = con.prepareStatement(
							"insert into member(email, password, name, regdate) value(?, ?, ?, ?)",
							new String[] {"id"});
					pstmt.setString(1, member.getEmail());
					pstmt.setString(2, member.getPassword());
					pstmt.setString(3, member.getName());
					pstmt.setTimestamp(4, Timestamp.valueOf(member.getRegdate()));
					return pstmt;
		        }, keyHolder);
		
//		jdbcTemplate.update(new PreparedStatementCreator() {
//			@Override
//			public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
//				PreparedStatement pstmt = con.prepareStatement(
//						"insert into member(email, password, name, regdate) value(?, ?, ?, ?)",
//						new String[] {"id"});
//				pstmt.setString(1, member.getEmail());
//				pstmt.setString(2, member.getPassword());
//				pstmt.setString(3, member.getName());
//				pstmt.setTimestamp(4, Timestamp.valueOf(member.getRegdate()));
//				return pstmt;
//			}
//		}, keyHolder);
		Number keyValue = keyHolder.getKey();
		member.setId(keyValue.longValue());
	}
}
