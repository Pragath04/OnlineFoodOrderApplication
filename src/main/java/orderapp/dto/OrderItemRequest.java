package orderapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {
	@NotNull
	 @Schema(description = "This field specifies the food ID", example = "52")
	private Integer foodId;
	
	@Min(1)
	@Schema(description = "This field specifies the quantity of the food", example = "3")
	private int quantity;
}
