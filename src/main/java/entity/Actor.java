package entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;


@Entity
public class Actor {
	@Id
	private int aid;
	private String name;
	private int age;
//	private int time;
	
	@ManyToMany
	private List<Movie> movie;
	
	
	
	public Actor() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Actor(int aid, String name, int age) {
		super();
		this.aid = aid;
		this.name = name;
		this.age = age;
		//this.time=time;
		
	}
	public List<Movie> getMovie() {
		return movie;
	}
	public void setMovie(List<Movie> movie) {
		this.movie = movie;
	}
	public int getAid() {
		return aid;
	}
	public void setAid(int aid) {
		this.aid = aid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
//	public int getTime() {
//		return time;
//	}
//	public void setTime(int time) {
//		this.time=time;
//	}
//	
	
}
