package com.hibernate.actor_movie.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import com.hibernate.actor_movie.entity.Actor;
import com.hibernate.actor_movie.entity.Movie;
import com.mysql.cj.x.protobuf.MysqlxCrud.Delete;

public class MovieDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");
	Scanner sc = new Scanner (System.in);
	
	
	
	public void addMovie() {
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Movie movie = new Movie();
		System.out.println("Please Entered the movie details:");
		
		System.out.println("Enter the movie id: ");
		movie.setMovieId(sc.nextInt());
		sc.nextLine();
		System.out.println("Enter the title: ");
		movie.setTitle(sc.nextLine());
		
		System.out.println("Enter the Director: ");
		movie.setDirector(sc.nextLine());
		
		System.out.println("Enter the Language: ");
		movie.setLanguage(sc.nextLine());
		
		Query query= em.createQuery("SELECT a FROM Actor a",Actor.class);
		List<Actor>actors = query.getResultList();
		System.out.println("PLs schoose the actor ids: ");
		for(Actor actor: actors) {
			System.out.println(actor);
		}
		
		List<Actor>actorToBeMapped=new ArrayList<>();
		String ids=sc.next();
		String[] stringId= ids.split(",");
		
		
		for(String id :stringId) {
			int actorId=Integer.parseInt(id);
			Actor actor = em.find(Actor.class, actorId);
			actorToBeMapped.add(actor);
		}
		
		movie.setActors(actorToBeMapped);
		em.persist(movie);
		et.commit();
		em.close();
		
		
	}
	
	public void findMovieById() {
		
		EntityManager em = emf.createEntityManager();
	    System.out.println("Enter movie ID to search:");
	    int id = sc.nextInt();
	    
	    Movie movie = em.find(Movie.class, id);
	    System.out.println(movie);
	    em.close();
		
	} // in built methods

	public void findMovieByTitle() {
		
		//hql
				EntityManager em = emf.createEntityManager();
				System.out.println("Enter the title: ");
				String title = sc.next();
				
				Query query = em.createQuery("SELECT m FROM Movie m WHERE m.title = ?1", Movie.class);
				query.setParameter(1, title);
				List<Movie> listt=query.getResultList();
				
				for(Movie movie: listt)
				{
					System.out.println(movie);
				}
					
		                
				em.close();
		
	} // HQL
	
	public void findMovieByGenre() {
		
		//sql
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the Genre: ");
		String name = sc.next();
		
		Query query = em.createNativeQuery("SELECT * FROM Movie  WHERE genre = ?1", Movie.class);
		query.setParameter(1, name);
		List<Movie> listt=query.getResultList();
		
		for(Movie a: listt)
		{
			System.out.println(a);
		}
			
		
                
		em.close();
		
	}// SQL
	
	
	public void findMovieByDirector() {
		
		//criteriaBuilder
		
				EntityManager em = emf.createEntityManager();
				EntityTransaction et = em.getTransaction();
				CriteriaBuilder cb=em.getCriteriaBuilder();
				
				
				System.out.println("Enter the Director name: ");
				String name = sc.nextLine();
				
				CriteriaQuery<Movie> cq = cb.createQuery(Movie.class);
				Root<Movie> root = cq.from(Movie.class);
				
				cq.select(root).where(cb.equal(root.get("director"), name));
				
				 List<Movie> results = em.createQuery(cq).getResultList();
				    
				    for(Movie movie: results)
					{
						System.out.println(movie);
					}
						
	
			                
					em.close();
				
		
	}// Criteria Builder
	
	public void updateMovieLanguageByTitle() {
		
		EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();
	    
	    System.out.println("Enter the Language: :");
	    String langauge = sc.nextLine();
	    
	    System.out.println("Enter the title: ");
	    String title = sc.nextLine();
	    
	    et.begin();
	    Query query = em.createQuery("UPDATE Movie  SET language = ?1 WHERE title=?2");
	    query.setParameter(1, langauge);
	    query.setParameter(2, title);
	    
	    
	    int res=query.executeUpdate();
	    System.out.println(res+"data updated");
	    et.commit();
		em.close();
		  
		
	} //SQL
	
	public void deleteMoviesById() {
		
		EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();
	    CriteriaBuilder cb=em.getCriteriaBuilder();
	    
	    System.out.println("Enter the id: ");
	    int id = sc.nextInt();
	    
	    et.begin();
	
	    CriteriaDelete<Movie> cd = cb.createCriteriaDelete(Movie.class);
	    Root<Movie> root = cd.from(Movie.class);
	    cd.where(cb.equal(root.get("movieId"),id));
	    
	    Query query= em.createQuery(cd);
	    int result= query.executeUpdate();
	    System.out.println(result+"Data updated");
	    et.commit();
	    em.close();;
	    
	    
	    
		
	} // Criteria Builder
	
	public void findmoviesByActorId() {
		
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the ActorId: ");
		int id = sc.nextInt();
		
		Query query = em.createQuery("SELECT m FROM Movie m JOIN m.actors a WHERE a.actorId = ?1");
		query.setParameter(1, id);
		List<Movie> movies = query.getResultList();
		
		for (Movie m : movies) {
            System.out.println(m);
        }
		em.close();
		
		
	}//hql
}
