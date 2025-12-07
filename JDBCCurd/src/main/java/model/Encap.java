package model;

public class Encap {

	
	private int id;
	private String name;
	private String ten;
	private String twel;
	private String grade;
	private String username;
	private String passwod;
	
	
	
	public Encap() {
		// TODO Auto-generated constructor stub
	}



	public Encap(int id, String name, String ten, String twel, String grade, String username, String passwod) {
		super();
		this.id = id;
		this.name = name;
		this.ten = ten;
		this.twel = twel;
		this.grade = grade;
		this.username = username;
		this.passwod = passwod;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getTen() {
		return ten;
	}



	public void setTen(String ten) {
		this.ten = ten;
	}



	public String getTwel() {
		return twel;
	}



	public void setTwel(String twel) {
		this.twel = twel;
	}



	public String getGrade() {
		return grade;
	}



	public void setGrade(String grade) {
		this.grade = grade;
	}



	public String getUsername() {
		return username;
	}



	public void setUsername(String username) {
		this.username = username;
	}



	public String getPasswod() {
		return passwod;
	}



	public void setPasswod(String passwod) {
		this.passwod = passwod;
	}



	@Override
	public String toString() {
		return "Encap [id=" + id + ", name=" + name + ", ten=" + ten + ", twel=" + twel + ", grade=" + grade
				+ ", username=" + username + ", passwod=" + passwod + "]";
	}
	
	
	
	
}
