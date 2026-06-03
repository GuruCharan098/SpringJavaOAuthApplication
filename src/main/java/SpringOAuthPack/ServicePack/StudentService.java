package SpringOAuthPack.ServicePack;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SpringOAuthPack.EntityPack.Student;
import SpringOAuthPack.RepositoryPack.StudentRepository;

@Service
public class StudentService {
       
	@Autowired
	private final StudentRepository repo;
	
	public StudentService(StudentRepository repo) {
		this.repo = repo;
	}
	
	public List<Student> getAllStudent(){
		return repo.findAll();
	}
	
	public void saveStudent(Student std) {
		repo.save(std);
	}
	
	public Student getById(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	public void deleteStudent(Long id) {
		repo.deleteById(id);
	}
	
}
