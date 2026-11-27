package simple.simpleboard.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import simple.simpleboard.domain.Writing;
@Repository 
public class JpaWritingRepository implements WritingRepository{

    private final EntityManager em; 
    public JpaWritingRepository(EntityManager em) {
        this.em = em;
    }


    @Override
    public Writing save(Writing writing) {
        
        Long start = System.currentTimeMillis();
        try{
            em.persist(writing);
        
        }finally{
            Long end = System.currentTimeMillis();
            System.out.println(start-end);
        }
        return writing;
        
    }

    @Override
    public List<Writing> findAll() {
        return em.createQuery("SELECT w FROM Writing w", Writing.class)
            .getResultList();
    }

    @Override
    public Optional<Writing> findById(Long id) {
        Writing writing= em.find(Writing.class, id);
        return Optional.ofNullable(writing);
    }

    @Override
    public List<Writing> findByName(String name) {
        return em.createQuery("SELECT w FROM Writing w where w.name = :name", Writing.class).setParameter("name", name).getResultList();
    }

    @Override
    public List<Writing> findByTitle(String title) {
        return em.createQuery("SELECT w FROM Writing w where w.title = :title", Writing.class).setParameter("title", title).getResultList();
    }

    @Override   
    public void removeWriting(Writing writing){
       em.createQuery("DELETE FROM Writing w where w.id = :id").setParameter("id", writing.getId()).executeUpdate();
    }

}
