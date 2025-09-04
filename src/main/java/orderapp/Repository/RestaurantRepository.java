package orderapp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import orderapp.Entity.Food;
import orderapp.Entity.Order;
import orderapp.Entity.Restaurant;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {

	@Query("SELECT r.food FROM Restaurant r WHERE r.id= :restaurantId")
	List<Food> findFoodByRestaurantId(@Param(value="restaurantId") int id);

	@Query("Select r.order From Restaurant r Where r.id= :restaurantId")
	List<Order> findOrderByRestaurantId(@Param(value ="restaurantId") int id);
	
}
