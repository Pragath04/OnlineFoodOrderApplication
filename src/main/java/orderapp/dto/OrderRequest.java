package orderapp.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequest {
	
	@NotNull
    @Schema(description = "This field specifies the list of OrderItemRequest objects")
	private List<OrderItemRequest> orderItems;
	
	
	@NotNull(message = "Restaurant id cannot be null")
	@Schema(description = "This field specifies the restaurant ID", example = "52")
	private Integer restaurantId;
	
}
