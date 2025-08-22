package com.hibernate.actor_movie;

import com.hibernate.actor_movie.dao.MovieDao;

public class AppMovie {
	public static void main(String[] args) {
		MovieDao md= new MovieDao();
//		md.addMovie();
//		md.findMovieById();
//		md.findMovieByTitle();
//		md.findMovieByGenre();
//		md.findMovieByDirector();
//		md.updateMovieLanguageByTitle();
//		md.deleteMoviesById();
		md.findmoviesByActorId();
		
		
		
	}
}
