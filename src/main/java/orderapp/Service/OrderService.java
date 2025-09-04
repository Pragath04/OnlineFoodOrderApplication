package orderapp.Service;

import orderapp.Entity.Order;
import orderapp.Entity.OrderStatus;
import orderapp.dto.BillResponse;
import orderapp.dto.OrderRequest;
import orderapp.dto.PaymentDto;

public interface OrderService {

	BillResponse generateBill(OrderRequest orderRequest);
	
	String payAndPlaceOrder(PaymentDto payment);
	
	Order updateStatusbyAdmin(Integer id ,OrderStatus status);
	
	String cancelOrder(Integer id);
	
	void deleteOrder(Integer id);
	
	Order getOrder(Integer id);
}
