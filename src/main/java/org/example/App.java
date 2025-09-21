package org.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App
{
    public static void main( String[] args )
    {
        Student st=new Student();
        st.setId(101);
        st.setName("Amit");
        st.setStudentClass("Developer");
        StandardServiceRegistry ssr= new StandardServiceRegistryBuilder().configure().build();
        Metadata metadata=new MetadataSources(ssr).getMetadataBuilder().build();
        SessionFactory sf= metadata.getSessionFactoryBuilder().build();
        Session session=sf.openSession();
        Transaction t=session.beginTransaction();
        session.save(st);
        t.commit();
        System.out.println("Hello, welcome to Jatin, you successfully update your log.......");
        sf.close();
        session.close();
    }
}
