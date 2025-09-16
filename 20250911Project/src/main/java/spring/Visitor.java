package spring;

import java.time.LocalDateTime;

public class Visitor {
	
	private Long id;
	private String name;
	private String message;
	private String loc;
	private LocalDateTime regdate;
	
	
	public Visitor(Long id, String name, String message, String loc, LocalDateTime regdate) {
		super();
		this.id = id;
		this.name = name;
		this.message = message;
		this.loc = loc;
		this.regdate = regdate;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}


	public String getLoc() {
		return loc;
	}


	public void setLoc(String loc) {
		this.loc = loc;
	}


	public LocalDateTime getRegdate() {
		return regdate;
	}


	public void setRegdate(LocalDateTime regdate) {
		this.regdate = regdate;
	}


	@Override
	public String toString() {
		return "Visitor [id=" + id + ", name=" + name + ", message=" + message + ", loc=" + loc + ", regdate=" + regdate
				+ "]";
	}
	
	
	
}
