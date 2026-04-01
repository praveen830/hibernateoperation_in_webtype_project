package hibernate.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class studentregister {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;
private String name;
private String username;
private Long pinnumber;
private String email;
private String password;
private Long mobilenumber;
public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public Long getPinnumber() {
	return pinnumber;
}
public void setPinnumber(Long pinnumber) {
	this.pinnumber = pinnumber;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public Long getMobilenumber() {
	return mobilenumber;
}
public void setMobilenumber(Long mobilenumber) {
	this.mobilenumber = mobilenumber;
}
public studentregister() {
	super();
	// TODO Auto-generated constructor stub
}
public studentregister(Integer id, String name, String username, Long pinnumber, String email, String password,
		Long mobilenumber) {
	super();
	this.id = id;
	this.name = name;
	this.username = username;
	this.pinnumber = pinnumber;
	this.email = email;
	this.password = password;
	this.mobilenumber = mobilenumber;
}


}
