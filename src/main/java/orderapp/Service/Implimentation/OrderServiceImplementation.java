package orderapp.Service.Implimentation;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import orderapp.Entity.Food;
import orderapp.Entity.Order;
import orderapp.Entity.OrderItem;
import orderapp.Entity.OrderStatus;
import orderapp.Entity.Restaurant;
import orderapp.Entity.User;
import orderapp.Exception.PaymentFailedException;
import orderapp.Repository.OrderRepository;
import orderapp.Service.FoodService;
import orderapp.Service.OrderService;
import orderapp.Service.RestaurantService;
import orderapp.Service.UserService;
import orderapp.dto.BillResponse;
import orderapp.dto.OrderItemRequest;
import orderapp.dto.OrderRequest;
import orderapp.dto.PaymentDto;

@Service
@RequiredArgsConstructor
public class OrderServiceImplementation implements OrderService {

	private final RestaurantService restaurantService;
	
	private final FoodService foodService;
	
	private final UserService userService;
	
	private final OrderRepository orderRepository;
	
	//scheduling
		@CacheEvict(value = "order_cache",allEntries = true)
		@Scheduled(fixedRate = 120000)//evict cache every 2 minutes
		public void evictAllCache() {
			System.out.println("Evicting all entries from 'order_cache' cache");
		}
	
	@Override
	public BillResponse generateBill(OrderRequest orderRequest) {
		Restaurant restaurant= restaurantService.getById(orderRequest.getRestaurantId());
		
		StringBuilder summary = new StringBuilder();
		
		float totalPrice=0;
		 for(OrderItemRequest orderItem : orderRequest.getOrderItems()) {
			 Food food=foodService.getById(orderItem.getFoodId());
			 
			 float price = food.getPrice() * orderItem.getQuantity(); ;
			 
			 totalPrice+= price;
			 
			 summary.append(food.getName()).append(" X").append(orderItem.getQuantity()).append(" = ").append(price).append("\n");
			 
		 }
		
		return new BillResponse(restaurant.getName(),summary.toString(),totalPrice);
	}

	@Override
	public String payAndPlaceOrder(PaymentDto payment) {
		 
		//simulate payment
		if(payment.isPaymentSuccessfully()) {
			Order order =new Order();
			order.setStatus(OrderStatus.PLACED);
			
			//set restaurant to order
			Restaurant restaurant = restaurantService.getById(payment.getRestaurantId());
			order.setRestaurant(restaurant);
			
			//set user to order
			User user=userService.getUser(payment.getUserId());
			order.setUser(user);
			
			List<OrderItem> items= new ArrayList<>();
			double totalPrice=0;
			
			for(OrderItemRequest request : payment.getOrderItems()) {
				Food food=foodService.getById(request.getFoodId());
				
				OrderItem orderItem = new OrderItem();
				orderItem.setFood(food);
				orderItem.setQuantity(request.getQuantity());
				orderItem.setOrder(order);
				
                       items.add(orderItem);
				
				double price = food.getPrice() * request.getQuantity();
				totalPrice += price;
			}
			
			order.setTotalPrice(totalPrice);
			order.setOrderItems(items);
			orderRepository.save(order);
			return "Order has been placed";
		}
		else {
			throw new PaymentFailedException("Payment not succussfull");
		}
		
	}

	@CachePut(value = "order_cache",key = "#id")
	@Override
	public Order updateStatusbyAdmin(Integer id, OrderStatus status) {
		if(status != OrderStatus.PLACED && status != OrderStatus.PREPARING && status !=OrderStatus.DELIVERED) {
			throw new IllegalArgumentException("Invalid status. Allowed:PLACED, PREPARED, DELIVERED");
		}
		
		Optional<Order> response=orderRepository.findById(id);
		if(response.isPresent()) {
			Order order= response.get();
			order.setStatus(status);
			return orderRepository.save(order);
		}
		else {
			throw new NoSuchElementException("Order with id "+id+" not found");
		}
		
	}

	@CachePut(value = "order_cache",key = "#id")
	@Override
	public String cancelOrder(Integer id) {
	  
		Order order = orderRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Order with id "+id+" not found"));
		
		if(order.getStatus()==OrderStatus.DELIVERED) {
			throw new IllegalArgumentException("DELIVERED orders cannot be cancelled");
		}
		
		if(order.getStatus()==OrderStatus.CANCELLED) {
			throw new IllegalArgumentException("Order is already cancelled");
		}
		
		order.setStatus(OrderStatus.CANCELLED);
		orderRepository.save(order);
		return "Order Cancelled,your money will be refunded in 2 business hours";
	
		
	}

	@CacheEvict(value = "order_cache",key = "#id")
	@Override
	public void deleteOrder(Integer id) {
		Order order=getOrder(id);
		orderRepository.delete(order);
	}
	
	@Cacheable(value = "order_cache",key = "#id")
	@Override
	public Order getOrder(Integer id) {
		Optional<Order> order= orderRepository.findById(id);
		if(order.isPresent()) {
			return order.get();
		}
		throw new NoSuchElementException("Order with id "+id+" not found");
	}

}
