package orderapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

import orderapp.Service.FoodService;
import orderapp.dto.ResponseStructure;

@Tag(name= "Food Controller",description="Operations related to food  management")
@RestController
@RequestMapping("/food/api")
public class FoodController {
	
	@Autowired
	private FoodService service;
	
	@Operation(summary="Creates a Food")
	@ApiResponses(value= {
			 @ApiResponse(responseCode="201",description="Food created successfully"),
			 @ApiResponse(responseCode="500",description="Internal server error"),
			 @ApiResponse(responseCode="400",description="Method argumnets invalid")
	})
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Food>> createFood(@Valid @RequestBody Food food){
		
		Food saved=service.createFood(food);
		
		ResponseStructure<Food> apiresponse= new ResponseStructure<Food>();
		apiresponse.setData(saved);
		apiresponse.setMessage("Food Object Created");
		apiresponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiresponse,HttpStatus.OK);
		
	}
	
	@Operation(summary = "Fetchs an food")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "food fetched"),
			@ApiResponse(responseCode = "404", description = "food with ID does not exist"),
			@ApiResponse(responseCode = "400", description = "bad request")
	})
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Food>> getById(@PathVariable Integer id){
		
		  Food getobject=service.getById(id);
		
		  ResponseStructure<Food> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(getobject);
		   apiResponse.setMessage("Food Object Found");
		   apiResponse.setStatusCode(HttpStatus.OK.value());
		   
		   return new  ResponseEntity<>(apiResponse,HttpStatus.OK);
		
	}
	
	@Operation(summary = "Fetches all foods")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "fetches all foods"),
			@ApiResponse(responseCode = "500", description = "internal server error")
	})
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<Page<Food>>> getAllRestaurants(
			@RequestParam(defaultValue = "0",required = false) int pageNum,
			@RequestParam(defaultValue = "5", required = false) int pageSize){
		
		Page<Food> response = service.getAllFood(pageNum,pageSize);
		
		ResponseStructure<Page<Food>> apiResponse = new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setStatusCode(HttpStatus.OK.value());
		apiResponse.setMessage("Api ran successfully");
		
		return ResponseEntity.ok(apiResponse);
	}
	
	@Operation(summary = "Updates a food")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "food updated successfully"),
			@ApiResponse(responseCode = "404", description = "food with ID not found"),
			@ApiResponse(responseCode = "400", description = "method argument invalid"),
	})
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Food>> updateFood(@Valid @RequestBody Food food,@PathVariable Integer id){
		
		Food updated=service.updateFood(food,id);
		
		ResponseStructure<Food> apiresponse= new ResponseStructure<Food>();
		apiresponse.setData(updated);
		apiresponse.setMessage("Food Object updated");
		apiresponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiresponse,HttpStatus.OK);
		
	}
	
	@Operation(summary = "Deletes a food")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "204", description = "food deleted successfully"),
			@ApiResponse(responseCode = "404", description = "food with ID not found")
	})
	@DeleteMapping("delete/{id}")
	public ResponseEntity DeleteById(@PathVariable Integer id){
		
		service.deleteFood(id);   
		return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}

}
