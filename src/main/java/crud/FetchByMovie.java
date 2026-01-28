package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Actor;
import entity.Movie;

public class FetchByMovie {
	public static void main(String[] args) {
		
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Sandy");
	EntityManager em=emf.createEntityManager();
	
	Movie movie=em.find(Movie.class,12);
	if(movie!=null) {
		System.out.println("------Movie-----");
		System.out.println(movie.getMid());
		
		System.out.println(movie.getTitle());
		
		List<Actor> actors = movie.getActor();
		System.out.println("----Actors------");
		for (Actor actor : actors) {
			System.out.println(actor.getAid());
			System.out.println(actor.getName());
			System.out.println(actor.getAge());
			System.out.println("-------------");
	}}
	else {
		System.out.println("Recorf not found");
}}}
