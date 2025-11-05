package com.tca;

import com.tca.entitis.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        Configuration configuration=null;
        SessionFactory sessionFactory= null;
        Session session = null;
        Transaction transaction= null;

        try
        {
            configuration = new Configuration();
            configuration.configure();

            sessionFactory = configuration.buildSessionFactory();

            session = sessionFactory.openSession();

            transaction= session.beginTransaction();

            Student ob = new Student();
            ob.setName("dnyanesh");
            ob.setPer(24.5);

            session.persist(ob);
            transaction.commit();
            System.out.println("kjaa");

        }
        catch(Exception e)
        {
            transaction.rollback();
            System.out.println(e.getMessage());
        }
        finally
        {
            sessionFactory.close();
            session.close();
        }

    }
}
