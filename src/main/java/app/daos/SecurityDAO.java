package app.daos;

import app.config.HibernateConfig;
import app.entities.Role;
import app.entities.User;
import app.exceptions.EntityNotFoundException;
import app.exceptions.ValidationException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class SecurityDAO implements ISecurityDAO {

    EntityManagerFactory emf;

    public SecurityDAO(EntityManagerFactory emf){
        this.emf = emf;
    }

    @Override
    public User getVerifiedUser(String username, String password) throws ValidationException  {
        try(EntityManager em = emf.createEntityManager()){
            User foundUser = em.find(User.class, username);
            if(foundUser.checkPassword(password)){
                return foundUser;
            } else {
                throw new ValidationException("User or password incorrect");
            }
        }
    }

    @Override
    public User createUser(String username, String password) {
        try(EntityManager em = emf.createEntityManager()){
            User user = new User(username, password);
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();

            return user;
        }

    }

    @Override
    public Role createRole(String rolename) {
        try(EntityManager em = emf.createEntityManager()){
            Role role = new Role(rolename);
            em.getTransaction().begin();
            em.persist(role);
            em.getTransaction().commit();
            return role;

        }
    }

    @Override
    public User addUserRole(String username, String role) {
        try(EntityManager em = emf.createEntityManager()){
            User foundUser = em.find(User.class, username);
            Role foundRole = em.find(Role.class, role);
            if(foundUser == null || foundRole == null){
                    throw new EntityNotFoundException("User or Role doest not exist");
            }
            em.getTransaction().begin();
            foundUser.addRole(foundRole);
            em.getTransaction().commit();

            return foundUser;
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    public static void main(String[] args){

        ISecurityDAO dao = new SecurityDAO(HibernateConfig.getEntityManagerFactory());


        dao.createRole("user");
        dao.createRole("admin");
        try{
            //dao.addUserRole("user_demo", "user");
        } catch (jakarta.persistence.EntityNotFoundException e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
