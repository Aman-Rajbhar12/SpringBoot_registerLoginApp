package RegiLoginApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import RegiLoginApp.entities.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Integer> {

	  User findByEmail(String email);

}
