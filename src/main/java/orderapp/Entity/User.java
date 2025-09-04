package orderapp.Entity;

import java.util.List;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Table(name = "Users")
@Entity
public class User {

	@GeneratedValue(strategy = GenerationType.AUTO)
	@Id
	private int id;
	@NotNull
	@NotBlank
	private String name;
	@NotNull
	@NotBlank
	@Pattern(
			regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z]{2,6}$",
			flags = Pattern.Flag.CASE_INSENSITIVE,
			message = "Invalid email format"
			)
	private String email;
	@NotNull
	private String password;
	@NotNull
	private Long contactNumber;
	private String address;
	private String gender;
	
	@Lob 
	private byte[] image;
	
	@OneToMany(mappedBy="user",cascade=CascadeType.ALL)
	private List<Order> orders;
	
}
