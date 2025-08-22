package com.hibernate.actor_movie;

import com.hibernate.actor_movie.dao.ActorDao;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ActorDao ad = new ActorDao();
        //ad.addActor();
        //ad.findActorById();
        //ad.findActorByFirstName();
        //ad.findActorByLastName();
        //ad.findActorBetweenAge();
        //ad.findActorByIndustry();
        //ad.findActorByNationality();
//        ad.updateActorByAgeById();
//        ad.updateActorNationalityByFirstName();
       // ad.updateActorSalayByIndustry();
        ad.deletectorById();
    }
}
