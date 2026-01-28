package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Actor;
import entity.Movie;

public class FetchByActor {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Sandy");
		EntityManager em=emf.createEntityManager();
		
		Actor actor=em.find(Actor.class, 4);
		
		if(actor!=null) {
			System.out.println("=======Actor==========");
			System.out.println(actor.getAid());
			System.out.println(actor.getName());
			System.out.println(actor.getAge());
//			System.out.println(actor.getTime());
			
			System.out.println("----------Movies--------");
			List<Movie> movies = actor.getMovie();
			for (Movie movie : movies) {
				System.out.println(movie.getMid());
				System.out.println(movie.getTitle());
				System.out.println("-----------------");}
			
		}else {
		System.out.println("Not found");
	}
}}
