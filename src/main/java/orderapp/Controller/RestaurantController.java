package orderapp.Controller;


import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import orderapp.Entity.Food;
import orderapp.Entity.Order;
import orderapp.Entity.Restaurant;
import orderapp.Service.RestaurantService;
import orderapp.dto.ResponseStructure;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Tag(name= "Restaurant Controller",description="Operations related to restaurant  management")
@RestController
@RequestMapping("restaurant/api")
public class RestaurantController {
	
	@Autowired
	private RestaurantService service;

	@Operation(summary="Creates a Restaurant")
	@ApiResponses(value= {
			 @ApiResponse(responseCode="201",description="Restaurant created successfully"),
			 @ApiResponse(responseCode="500",description="Internal server error"),
			 @ApiResponse(responseCode="400",description="Method argumnets invalid")
	})
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Restaurant>> createRestaurant(@Valid @RequestBody Restaurant restaurant){
		
		   Restaurant savedObject = service.createRestaurant(restaurant);
		   
		   ResponseStructure<Restaurant> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(savedObject);
		   apiResponse.setMessage("Restaurent Object created");
		   apiResponse.setStatusCode(HttpStatus.CREATED.value());
		   
		   return new  ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	
	@Operation(summary = "Fetchs an Restaurant")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Restaurant fetched"),
			@ApiResponse(responseCode = "404", description = "Restaurant with ID does not exist"),
			@ApiResponse(responseCode = "400", description = "bad request")
	})
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> getById(@PathVariable Integer id){
		
		Restaurant getobject=service.getById(id);
		
		  ResponseStructure<Restaurant> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(getobject);
		   apiResponse.setMessage("Restaurent Object Found");
		   apiResponse.setStatusCode(HttpStatus.OK.value());
		   
		   return new  ResponseEntity<>(apiResponse,HttpStatus.OK);
		
	}
	
	@Operation(summary = "Fetches all Restaurants")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "fetches all Restaurants"),
			@ApiResponse(responseCode = "500", description = "internal server error")
	})
	@GetMapping("/getall")
	public ResponseEntity<ResponseStructure<List<Restaurant>>> getAllRestaurant(){
		
		List<Restaurant> getAll = service.getAllRestaurant();
		
		ResponseStructure<List<Restaurant>> apiResponse = new ResponseStructure<>();
		apiResponse.setData(getAll);
		apiResponse.setMessage("Restaurant Objects found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		 return new  ResponseEntity<>(apiResponse,HttpStatus.OK);
		
	}
	
	@Operation(summary = "Deletes a Restaurant")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "204", description = "Restaurant deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Restaurant with ID not found")
	})
	@DeleteMapping("delete/{id}")
	public ResponseEntity DeleteById(@PathVariable Integer id){
		
		service.DeleteById(id);   
		return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}
	
	@Operation(summary="Assign a food to restaurant")
	@ApiResponses(value= {
			 @ApiResponse(responseCode="201",description="Food assigned successfully"),
			 @ApiResponse(responseCode="500",description="Internal server error"),
			 @ApiResponse(responseCode="400",description="Method argumnets invalid")
	})
	@PostMapping("/{restaurantId}/assignFood")
	public ResponseEntity<ResponseStructure<Restaurant>> assignFood(@PathVariable Integer restaurantId,@Valid @RequestBody Set<Integer> food){
		Restaurant restaurant = service.assignFood(restaurantId, food);
		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMessage("Assigned");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	
	@Operation(summary = "Fetches all Restaurants")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "fetches all Restaurants"),
			@ApiResponse(responseCode = "500", description = "internal server error")
	})
	@GetMapping("/get/all")
	public ResponseEntity<ResponseStructure<Page>> getAllRestaurants(
			@RequestParam(defaultValue = "0",required = false) int pageNum,
			@RequestParam(defaultValue = "5", required = false) int pageSize,
			@RequestParam(defaultValue = "createdAt", required = false) String sortBy){
		Page response = service.getAllRestaurants(pageNum,pageSize,sortBy);
		ResponseStructure<Page> apiResponse = new ResponseStructure();
		apiResponse.setData(response);
		apiResponse.setStatusCode(HttpStatus.OK.value());
		apiResponse.setMessage("Api ran successfully");
		return ResponseEntity.ok(apiResponse);
	}
	
	@Operation(summary = "Fetchs a food by restaurant")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Food items fetched"),
			@ApiResponse(responseCode = "404", description = "Restaurant with ID does not exist"),
			@ApiResponse(responseCode = "400", description = "bad request")
	})
	@GetMapping("/getFood/{id}")
	public ResponseEntity<ResponseStructure<List<Food>>> getFoodByRestaurantId(@PathVariable Integer id){
		
		   List<Food> getobject=service.findFoodByRestaurantId(id);
		
		  ResponseStructure<List<Food>> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(getobject);
		   apiResponse.setMessage(" Food items Found");
		   apiResponse.setStatusCode(HttpStatus.OK.value());
		   
		   return  ResponseEntity.ok(apiResponse);
		
	}
	
	@Operation(summary = "Fetchs an Order by Restaurant")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Orders fetched"),
			@ApiResponse(responseCode = "404", description = "Restaurant with ID does not exist"),
			@ApiResponse(responseCode = "400", description = "bad request")
	})
	@GetMapping("/getOrder/{id}")
	public ResponseEntity<ResponseStructure<List<Order>>> getOrderByRestaurantId(@PathVariable Integer id){
		
		   List<Order> getobject=service.findOrderByRestaurantId(id);
		
		  ResponseStructure<List<Order>> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(getobject);
		   apiResponse.setMessage(" Orders Found");
		   apiResponse.setStatusCode(HttpStatus.OK.value());
		   
		   return  ResponseEntity.ok(apiResponse);
		
	}
}
