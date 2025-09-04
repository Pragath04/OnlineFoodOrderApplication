package orderapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import orderapp.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

}
