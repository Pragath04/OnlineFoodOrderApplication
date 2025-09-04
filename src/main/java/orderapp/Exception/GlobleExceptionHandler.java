package orderapp.Exception;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import orderapp.dto.ResponseStructure;

@RestControllerAdvice
public class GlobleExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<ResponseStructure<String>> noSuchElementException(NoSuchElementException exception){
	  ResponseStructure<String> response=new ResponseStructure<String>();
	  response.setData(exception.getMessage());
	  response.setMessage("Exception created and handled");
	  response.setStatusCode(HttpStatus.NOT_FOUND.value());
	  
	  return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PaymentFailedException.class)
	public ResponseEntity<ResponseStructure<String>> paymentFailedException(PaymentFailedException exception){
		ResponseStructure<String> response=new ResponseStructure<String>();
		 response.setData(exception.getMessage());
		  response.setMessage("Exception created and handled");
		  response.setStatusCode(HttpStatus.NOT_ACCEPTABLE.value());
		  
		  return new ResponseEntity<>(response,HttpStatus.NOT_ACCEPTABLE);
	}
	
}
