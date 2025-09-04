package orderapp.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import orderapp.Entity.Order;
import orderapp.Entity.OrderStatus;
import orderapp.Service.OrderService;
import orderapp.dto.BillResponse;
import orderapp.dto.OrderRequest;
import orderapp.dto.PaymentDto;
import orderapp.dto.ResponseStructure;

@Tag(name= "Order Controller",description="Operations related to order  management")
@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
	@Autowired
	private OrderService orderservice;
	
	@Operation(summary="Generates a Bill")
	@ApiResponses(value= {
			 @ApiResponse(responseCode="201",description="Bill generated successfully"),
			 @ApiResponse(responseCode="500",description="Internal server error"),
			 @ApiResponse(responseCode="400",description="Method argumnets invalid")
	})
	@PostMapping("/generate-bill")
	public ResponseEntity<ResponseStructure<BillResponse>> generateBill(@Valid @RequestBody OrderRequest orderRequest){
		
		BillResponse response = orderservice.generateBill(orderRequest);
		
		ResponseStructure<BillResponse> apiresponse = new ResponseStructure<>();
		apiresponse.setData(response);
		apiresponse.setMessage("Bill has been generated");
		apiresponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiresponse,HttpStatus.CREATED);
		
	}
	
	@Operation(summary="Place an order")
	@ApiResponses(value= {
			 @ApiResponse(responseCode="201",description="Order placed successfully"),
			 @ApiResponse(responseCode="500",description="Internal server error"),
			 @ApiResponse(responseCode="400",description="Method argumnets invalid")
	})
	@PostMapping("/pay-and-place-order")
	public ResponseEntity<ResponseStructure<String>> payAndPlaceOrder(@Valid @RequestBody PaymentDto payment){
		String data = orderservice.payAndPlaceOrder(payment);
		ResponseStructure<String> apiResponse = new ResponseStructure<>();
		apiResponse.setData(data);
		apiResponse.setMessage("Order placed");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	
	@Operation(summary = "Updates Status by admin")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "status updated successfully"),
			@ApiResponse(responseCode = "404", description = "Order with ID not found"),
			@ApiResponse(responseCode = "500", description = "Internal server error")
	})
	@PatchMapping("/{orderId}/status")
	public ResponseEntity<ResponseStructure<Order>> updateStatusByAdmin(@PathVariable int id,@RequestParam OrderStatus status){
		
		Order getobject=orderservice.updateStatusbyAdmin(id,status);
		
		  ResponseStructure<Order> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(getobject);
		   apiResponse.setMessage(" Order Status Changed");
		   apiResponse.setStatusCode(HttpStatus.OK.value());
		   
		   return  ResponseEntity.ok(apiResponse);
	}
	
	@Operation(summary = "Cancels order successfully")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Order cancelled successfully"),
			@ApiResponse(responseCode = "404", description = "Order with ID not found"),
			@ApiResponse(responseCode = "500", description = "Internal server error")
	})
	@PatchMapping("/{orderId}/cancel")
	public ResponseEntity<ResponseStructure<String>> cancelOrder(@PathVariable int id){
		
		String getobject=orderservice.cancelOrder(id);
		
		  ResponseStructure<String> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(getobject);
		   apiResponse.setMessage(" Order has been Cancelled");
		   apiResponse.setStatusCode(HttpStatus.OK.value());
		   
		   return  ResponseEntity.ok(apiResponse);
	}
	
	@Operation(summary = "Deletes an Order")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "204", description = "Order deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Order with ID not found")
	})
	@DeleteMapping("/{orderId}/delete")
	public ResponseEntity deleteOrder(@PathVariable int id){
		orderservice.deleteOrder(id);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}
	
	@Operation(summary = "Fetchs an Order")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Order fetched"),
			@ApiResponse(responseCode = "404", description = "Order with ID does not exist"),
			@ApiResponse(responseCode = "400", description = "bad request")
	})
	@GetMapping("/{id}/get")
    public ResponseEntity<ResponseStructure<Order>> getOrder(@PathVariable int id){
		
		Order getobject=orderservice.getOrder(id);
		
		  ResponseStructure<Order> apiResponse=new ResponseStructure<>();
		   apiResponse.setData(getobject);
		   apiResponse.setMessage(" Order Found");
		   apiResponse.setStatusCode(HttpStatus.OK.value());
		   
		   return  ResponseEntity.ok(apiResponse);
	}

}
