package in.naveenit.com.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.naveenit.com.entity.User;

public interface UserRepository  extends JpaRepository<User, Integer>{

	Optional<User> findByUsername(String username);

}
