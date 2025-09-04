package orderapp.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import orderapp.Entity.User;

public interface UserService {

	User createUser(User user);
	
	User getUser(Integer id);
	
	List<User> getAll();
	
	void deleteUser(Integer id);
	
	User updateUser(User user,Integer id);
	
	String uploadImage(MultipartFile file,Integer id) throws IOException;
	
	byte[] getImage(Integer id);
}
