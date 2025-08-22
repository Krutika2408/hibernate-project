package com.hibernate.actor_movie.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Root;

import com.hibernate.actor_movie.entity.Actor;

public class ActorDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");
	Scanner sc = new Scanner (System.in);
	
	public void addActor() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		while(true) {
		Actor a = new Actor();
		System.out.println("Enter the Actor Details");
		
		System.out.println("Enter the FirstName:");
		a.setFirstName(sc.next());
		
		System.out.println("Enter the LastName: ");
		a.setLastName(sc.next());
		
		System.out.println("Enter the Actor age:");
		a.setAge(sc.nextInt());
		sc.nextLine();
		
		System.out.println("Enter the industry name");
		a.setIndustry(sc.nextLine());
		
		System.out.println("Enter the Nationality");
		a.setNationality(sc.next());
		
		System.out.println("Enter the salary:");
		a.setSalary(sc.nextInt());
		et.begin();
		em.persist(a);
		et.commit();
		System.out.println("Actor added");
		System.out.println("do you want to add actor ? yes or no");
		if(sc.nextInt()!=1) {
			System.out.println("All actors are added");
			em.close();
			break;
		}
		}
		
		
	}
	
	public void findActorById() {
		
		EntityManager em = emf.createEntityManager();
	    System.out.println("Enter Actor ID to search:");
	    int id = sc.nextInt();
	    
	    Actor a = em.find(Actor.class, id);
	    System.out.println(a);
	    em.close();
	    
		
		
	}
	
	public void findActorByFirstName() {
		//hql
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the FirstName: ");
		String name = sc.next();
		
		Query query = em.createQuery("SELECT a FROM Actor a WHERE a.firstName = ?1", Actor.class);
		query.setParameter(1, name);
		List<Actor> listt=query.getResultList();
		
		for(Actor a: listt)
		{
			System.out.println(a);
		}
			
		
                
		em.close();
	}
	
	public void findActorByLastName() {
		//sql
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the LastName: ");
		String name = sc.next();
		
		Query query = em.createNativeQuery("SELECT * FROM Actor  WHERE lastName = ?1", Actor.class);
		query.setParameter(1, name);
		List<Actor> listt=query.getResultList();
		
		for(Actor a: listt)
		{
			System.out.println(a);
		}
			
		
                
		em.close();
		
	}
	
	public void findActorBetweenAge() {
		
		EntityManager em = emf.createEntityManager();
		CriteriaBuilder cb=em.getCriteriaBuilder();
		
		
	    System.out.println("Enter min age:");
	    int min = sc.nextInt();
	    
	    System.out.println("Enter max age:");
	    int max = sc.nextInt();
	    
	    CriteriaQuery<Actor> cq = cb.createQuery(Actor.class);
	    Root<Actor> root = cq.from(Actor.class);
	  
	    cq.select(root).where(cb.between(root.get("age"), min, max));
	    
	    List<Actor> results = em.createQuery(cq).getResultList();
	    
	    for(Actor a: results)
		{
			System.out.println(a);
		}
			
		
                
		em.close();
  
		
	}
	
	public void findActorByIndustry() {
		//hql
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the IndustryName: ");
		String name = sc.next();
		
		Query query = em.createQuery("SELECT a FROM Actor a WHERE a.industry = ?1", Actor.class);
		query.setParameter(1, name);
		List<Actor> listt=query.getResultList();
		
		for(Actor a: listt)
		{
			System.out.println(a);
		}
			
		
                
		em.close();
		
	}
	
	public void findActorByNationality() {
		
		//sql
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the Nationality: ");
		String name = sc.next();
		
		Query query = em.createNativeQuery("SELECT * FROM Actor  WHERE nationality = ?1", Actor.class);
		query.setParameter(1, name);
		List<Actor> listt=query.getResultList();
		
		for(Actor a: listt)
		{
			System.out.println(a);
		}
			
		
                
		em.close();
		
	}
	
	public void updateActorByAgeById() {
		//criteriaBuilder
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		CriteriaBuilder cb=em.getCriteriaBuilder();
		
		
		
		System.out.println("Enter Actor ID:");
	    int actorId = sc.nextInt();

	    System.out.println("Enter new Age:");
	    int newAge = sc.nextInt();
	    
	    CriteriaQuery<Actor> cq = cb.createQuery(Actor.class);
	    Root<Actor> root = cq.from(Actor.class);
	  
	    cq.select(root).where(cb.equal(root.get("actorId"), actorId));
	    
	    List<Actor> results = em.createQuery(cq).getResultList();
	    Actor a = results.get(0);
	    
	    et.begin();
        a.setAge(newAge);
        em.merge(a);
        et.commit();

        System.out.println("Actor age updated successfully.");
			
		
                
		em.close();
  
		
		
		
	}
	
	public void updateActorNationalityByFirstName() {
		
		//hql
		EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();

	    System.out.println("Enter new Nationality:");
	    String nationality = sc.next();
	    
	    System.out.println("Enter the First Name:");
	    String firstName = sc.next();

	    et.begin();
	    
	    Query query = em.createQuery("UPDATE Actor a SET a.nationality = ?1 WHERE a.firstName=?2");
	    query.setParameter(1, nationality);
	    query.setParameter(2, firstName);
	    
	    int res=query.executeUpdate();
	    System.out.println(res+"data updated");
	    et.commit();
		em.close();
		
	}
	
	public void updateActorSalayByIndustry() {
		
		EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();

	    System.out.println("Enter industry:");
	    String industry = sc.next();

	    System.out.println("Enter amount to increase salary:");
	    int increment = sc.nextInt();

	    // Step 1: Use CriteriaBuilder to fetch actors
	    CriteriaBuilder cb = em.getCriteriaBuilder();
	    CriteriaQuery<Actor> cq = cb.createQuery(Actor.class);
	    Root<Actor> root = cq.from(Actor.class);

	    cq.select(root).where(cb.equal(root.get("industry"), industry));

	    List<Actor> actors = em.createQuery(cq).getResultList();

	    if (actors.isEmpty()) {
	        System.out.println("No actors found in this industry.");
	    } else {
	        et.begin();
	        for (Actor actor : actors) {
	            actor.setSalary(actor.getSalary() + increment);
	            em.merge(actor);
	        }
	        et.commit();
	        System.out.println("Updated salary of " + actors.size() + " actor(s).");
	    }

	    em.close();
            
            
	}
	
	public void deletectorById() {
		
		EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();

	    System.out.println("Enter Actor ID to delete:");
	    int id = sc.nextInt();

	    Actor actor = em.find(Actor.class, id);

	    if (actor != null) {
	        et.begin();
	        em.remove(actor);
	        et.commit();
	        System.out.println("Actor deleted successfully.");
	    } else {
	        System.out.println("Actor not found with ID: " + id);
	    }

	    em.close();
	}
	
	public void findActorsByMovieTitle() {
	
		
	}
	
	public void updateActorsSalaryByMovieId() {
		
		
	}
}
