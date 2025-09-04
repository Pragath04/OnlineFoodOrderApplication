package orderapp.Service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import orderapp.Entity.Food;
import orderapp.Entity.Order;
import orderapp.Entity.Restaurant;

@Service
public interface RestaurantService {
	
	Restaurant createRestaurant(Restaurant restaurant);
	
	Restaurant getById(Integer id);

	List<Restaurant> getAllRestaurant();

	void DeleteById(Integer id);
	
	Page getAllRestaurants(int pageNum,int pageSize, String sortBy);
	
	Restaurant assignFood(Integer restaurantId,Set<Integer> foodId);
	
	List<Food> findFoodByRestaurantId(Integer id);
	
	List<Order> findOrderByRestaurantId(Integer id);
	

}
