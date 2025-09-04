package orderapp.Service.Implimentation;


import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import orderapp.Entity.Food;
import orderapp.Entity.Order;
import orderapp.Entity.Restaurant;
import orderapp.Repository.FoodRepository;
import orderapp.Repository.RestaurantRepository;
import orderapp.Service.RestaurantService;

@Service
public class RestaurantServiceImplementaion implements RestaurantService {
	
	@Autowired
	private RestaurantRepository repository;
	
	@Autowired
	private FoodRepository foodRepository;
	
	//scheduling
		@CacheEvict(value = "restaurant_cache",allEntries = true)
		@Scheduled(fixedRate = 120000)//evict cache every 2 minutes
		public void evictAllCache() {
			System.out.println("Evicting all entries from 'restaurant_cache' cache");
		}

	@Override
	public Restaurant createRestaurant(Restaurant restaurant) {
		
		return repository.save(restaurant);
	}

	@Cacheable(value = "restaurant_cache",key = "#id")
	@Override
	public Restaurant getById(Integer id) {
		
		Optional<Restaurant> response=repository.findById(id);
		
		if(response.isPresent()) {
			return response.get();
		}
		else {
			throw new NoSuchElementException("Restaurant with Id: " +id+ " not found");
		}
		
	}
	
	@Cacheable(value = "restaurant_cache")
	@Override
	public List<Restaurant> getAllRestaurant() {
		List<Restaurant> response=repository.findAll();
		
		if(response.isEmpty()) {
			throw new NoSuchElementException("There are no restaurants found");
		}
		else {
			
			return response;
		}
		
	}

	@CacheEvict(value = "restaurant_cache",key = "#id")
	@Override
	public void DeleteById(Integer id) {
		Optional<Restaurant> response=repository.findById(id);
		
		if(response.isPresent()) {
			repository.delete(response.get());
		}
		else {
			throw new NoSuchElementException("Restaurant with Id: " +id+ " not found");
		}
		
		
	}

	@Override
	public Page getAllRestaurants(int pageNum, int pageSize, String sortBy) {
//		Sort sort = Sort.by(sortBy).descending();
//		Pageable pageable = PageRequest.of(pageNum, pageSize, sort);
//		Page page = repository.findAll(pageable);
//		
//		return page;
		
		return null;
	}

	@CachePut(value = "restaurant_cache",key = "#id")
	@Override
	public Restaurant assignFood(Integer restaurantId, Set<Integer> foodId) {
	
Restaurant restaurant = getById(restaurantId);
		
		List<Food> foodItems = new ArrayList<Food>();
		
		for(Integer id : foodId) {
			Food food = foodRepository.findById(id).orElseThrow(()->new NoSuchElementException("Food with ID: "+id+" not found"));
			foodItems.add(food);
		}
		
		restaurant.setFood(foodItems);
		
		return repository.save(restaurant);
		
	}

	@Cacheable(value = "restaurant_cache",key = "#id")
	@Override
	public List<Food> findFoodByRestaurantId(Integer id) {
	 List<Food> food=repository.findFoodByRestaurantId(id);
	 if(food==null || food.size()==0) {
		 throw new NoSuchElementException("Restaurant with Id: " +id+ " not found or the food is not " + "assigned to this restaurant");
	 }
		return food;
	}

	@Cacheable(value = "restaurant_cache",key = "#id")
	@Override
	public List<Order> findOrderByRestaurantId(Integer id) {
		 List<Order> order=repository.findOrderByRestaurantId(id);
		 if(order==null || order.size()==0) {
			 throw new NoSuchElementException("Restaurant with Id: " +id+ " not found or there are no orders ");
		 }
			return order;
	}



}
