package entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Movie {
	@Id
	private int mid;
	private String title;
	
	@ManyToMany
	private List<Actor> actor;
	
	
	
	public Movie() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Movie(int mid, String title) {
		super();
		this.mid = mid;
		this.title = title;
		
	}
	public List<Actor> getActor() {
		return actor;
	}
	public void setActor(List<Actor> actor) {
		this.actor = actor;
	}
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	
}
