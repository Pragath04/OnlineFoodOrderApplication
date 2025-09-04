package orderapp.Service.Implimentation;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import orderapp.Entity.Food;
import orderapp.Entity.Restaurant;
import orderapp.Repository.FoodRepository;
import orderapp.Repository.RestaurantRepository;
import orderapp.Service.FoodService;

@Service
public class FoodSeviceImplementation implements FoodService{
	
	@Autowired
	private FoodRepository repository;
	
	@Autowired
	private RestaurantRepository resRepository;

	@Override
	public Food createFood(Food food) {
		
		return repository.save(food);
	}
	
	//scheduling
		@CacheEvict(value = "food_cache",allEntries = true)
		@Scheduled(fixedRate = 120000)//evict cache every 2 minutes
		public void evictAllCache() {
			System.out.println("Evicting all entries from 'food_cache' cache");
		}

	@Cacheable(value = "food_cache" ,key = "#id")
	@Override
	public Food getById(Integer id) {
		
		Optional<Food> response=repository.findById(id);
		
		if(response.isPresent()) {
			return response.get();
		}
		else {
			throw new NoSuchElementException("Food with Id: " +id+ " not found");
		}
	}

	@Cacheable(value = "food_cache")
	@Override
	public Page<Food> getAllFood(int pageNum, int pageSize) {
		
//		Sort sort = Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(pageNum, pageSize);
		Page<Food> page = repository.findAll(pageable);
		
		return page;
	}

	@CachePut(value = "food_cache" ,key = "#id")
	@Override
	public Food updateFood(Food food, Integer id) {
				Food ef = getById(id);
				ef.setId(food.getId());
				ef.setName(food.getName());
				ef.setPrice(food.getPrice());
				ef.setDescription(food.getDescription());
				
	    return repository.save(ef);
	}

	@CacheEvict(value = "food_cache" ,key = "#id")
	@Override
	public void deleteFood(Integer id) {
		Food food =getById(id);
		
		//get all restaurant that associated with a food
		List<Restaurant> restaurants = food.getRestaurant();
		
		//that if  list is empty it does not associated with any so delete it
		if(restaurants.size()==0) {
			repository.delete(food);
			return;
		}
		
		for(Restaurant res : restaurants) {
			res.getFood().remove(food);
		}
		
		resRepository.saveAll(restaurants);
		repository.delete(food);
		
		
	}

}
