package dept;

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
public class DeptDao {
	
	private JdbcTemplate jdbcTemplate;
	
	public DeptDao(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}

	public int count() {
		return jdbcTemplate.queryForObject("select count(*) from member", Integer.class);
	}
	
	public List<Member> selectAll() {
		return jdbcTemplate.query("select * from member",
				(rs, rowNum) -> {
					Member mem = new Member(rs.getString("deptno"), 
			                rs.getString("dname"), rs.getString("loc"));
					return mem;
				});
	}
	
	public Member selectByLocal(String loc) {
		List<Member> results = jdbcTemplate.query("select * from member where loc = ?",
				(rs, rowNum) -> {
					Member mem = new Member(rs.getString("deptno"), 
			                rs.getString("dname"), rs.getString("loc"));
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
		
		, loc);
		return results.isEmpty() ? null : results.get(0);
	}
	
	public Member selectByLocal2(String loc) {
		return jdbcTemplate.queryForObject("select * from member where loc = ?",
				new BeanPropertyRowMapper<>(Member.class)
				,loc);
	}
	
	
	public void insert(Member member) {
        jdbcTemplate.update(
            "INSERT INTO member (deptno, dname, loc) VALUES (?, ?, ?)",
            member.getDeptno(), member.getDname(), member.getLoc()
        );
    }
	
	public void insert2(Member member) {
		jdbcTemplate.update(
				(con) -> {
					PreparedStatement pstmt = con.prepareStatement(
							"insert into member(deptno, dname, loc) values (?, ?, ?)");
					pstmt.setString(1, member.getDeptno());
					pstmt.setString(2, member.getDname());
					pstmt.setString(3, member.getLoc());
					return pstmt;
		        });
		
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
	}
}
