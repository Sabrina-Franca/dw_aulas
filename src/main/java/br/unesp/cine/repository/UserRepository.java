package br.unesp.cine.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.unesp.cine.model.User;

@Repository
public interface UserRepository extends CrudRepository<User, Long>{
    @Query("select u from User u where u.email = ?1")
    User findByLogin(String email);
}