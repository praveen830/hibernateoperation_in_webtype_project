package services;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import dbconnections.studentdb;
import hibernate.models.studentregister;

public class registerservices {
		public void insertion(studentregister sd) {
			Session s=null;
			Transaction t=null;
	
		try {
			 s=studentdb.getsession();
			 t=s.beginTransaction();
			 s.persist(sd);

			t.commit();
			
			
		} catch (Exception e) {
			e.printStackTrace();
			if(t!=null) {
				t.rollback();
			}
		}finally {
			if(s!=null) {
				s.close();
			}
		}
				
		
	}
    public void update(String name ,String newemail) {
    	try {
    		Session s=studentdb.getsession();
    		Transaction t=s.beginTransaction();
    		List<studentregister> ll=s.createQuery("from studentregister  where name=:n",studentregister.class).setParameter("n",name).list();
    		if(ll!=null &&!ll.isEmpty()) {
    			for(studentregister sd:ll) {
    				sd.setEmail(newemail);
    				s.merge(sd);
    			}
    			
    		}
    		t.commit();
    		s.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	
			
		}
    public void delete(String email) {
    	try {
    		Session s=studentdb.getsession();
    		Transaction t=s.beginTransaction();
    		List<studentregister> l=s.createQuery("from studentregister where email=:e1",studentregister.class).setParameter("e1", email).list();
    		if(l!=null &&!l.isEmpty()) {
    			for(studentregister sd:l) {
    				s.remove(sd);
    			}
    		}
    		t.commit();
    		s.close();
    		
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
    	
    }
    public List<studentregister> getby(String email) {
    	Session s=studentdb.getsession();
    	List<studentregister> l1=null;
    	try {
    		
    		
    		 l1=s.createQuery("from studentregister where email=:e2",studentregister.class).setParameter("e2", email).list();
    		    		
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			s.close();
		}
    	return l1;
    	
    	
    }
    public List<studentregister> getall(){
    	Session s=studentdb.getsession();
    	List<studentregister> l2=null;
  try {
	  
	  l2=s.createQuery("from studentregister ",studentregister.class).list();
	 
     	
			
} catch (Exception e) {
	// TODO: handle exception
	e.printStackTrace();
	
	

} finally {
	s.close();
}
  return l2;
    	
    }

}
