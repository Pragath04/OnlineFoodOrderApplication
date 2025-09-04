package orderapp.Service.Implimentation;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import orderapp.Entity.User;
import orderapp.Repository.UserRepository;
import orderapp.Service.UserService;

@Service
public class UserServiceImplementation implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	//scheduling
	@CacheEvict(value = "user_cache",allEntries = true)
	@Scheduled(fixedRate = 120000)//evict cache every 2 minutes
	public void evictAllCache() {
		System.out.println("Evicting all entries from 'user_cache' cache");
	}
	
	@Override
	public User createUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public User getUser(Integer id) {
		
		Optional<User> response= userRepository.findById(id);
		if(response.isPresent()) {
			return response.get();
			
		}
		else {
			throw new NoSuchElementException("User with id "+id+" not found");
		}
	}
	
	@Cacheable(value = "user_cache")
	@Override
	public List<User> getAll() {
		List<User> users =userRepository.findAll();
		if(users.isEmpty()) {
			throw new NoSuchElementException("No user found");
		}
		return users;
	}

	@CacheEvict(value = "user_cache",key="#id")
	@Override
	public void deleteUser(Integer id) {
		
		User user = getUser(id);
		userRepository.delete(user);
		
	}

	@CachePut(value = "user_cache",key="#id")
	@Override
	public User updateUser(User user, Integer id) {
		User response = getUser(id);
		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setPassword(user.getPassword());
		response.setContactNumber(user.getContactNumber());
		response.setAddress(user.getAddress());
		response.setGender(user.getGender());
		
		return  userRepository.save(response);
	}

	@Override
	public String uploadImage(MultipartFile file, Integer id) throws IOException {
		byte[] image = file.getBytes();
		User user = getUser(id);
		user.setImage(image);
		userRepository.save(user);	
		return "Image upload";
	}

	@Override
	public byte[] getImage(Integer id) {
		User user =getUser(id);
		byte[] image = user.getImage();
		if(image==null || image.length==0) {
			throw new NoSuchElementException("User with id "+id+" does not have image");
		}
		return image;
	}

}
