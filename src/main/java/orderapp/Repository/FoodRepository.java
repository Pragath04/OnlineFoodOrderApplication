package orderapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import orderapp.Entity.Food;

@Repository
public interface FoodRepository extends JpaRepository<Food, Integer> {

}
