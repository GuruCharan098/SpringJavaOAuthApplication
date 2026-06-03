package SpringOAuthPack.EntityPack;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "Student_users")
public class Student {
	     @Id
	     @GeneratedValue(strategy = GenerationType.IDENTITY)
         private Long id ;
         private String name ;
         private String city;
         private String course;
         
         public Student() {};
         
         public Student(Long id, String name, String city, String course) {
        	 this.id = id;
        	 this.name = name;
        	 this.city = city;
        	 this.course = course;
         }
         
         //Getter Methods for Fields 
          
         public Long getId() {
        	 return id;
         }
         public String getName() {
        	 return name;
         }
         public String getCity() {
        	 return city;
         }
         public String getCourse() {
        	 return course;
         }
         
         //Setter Methods for Fields
         
         public void setId(Long id) {
        	 this.id = id;
         }
         public void setName(String name) {
        	 this.name = name;
         }
         public void setCity(String city) {
        	 this.city = city ;
         }
         public void setCourse(String course) {
        	 this.course = course;
         }
}
