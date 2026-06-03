package SpringOAuthPack.ControllerPack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import SpringOAuthPack.EntityPack.Student;
import SpringOAuthPack.ServicePack.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {
       
	@Autowired
	private final StudentService service ;
	
	public StudentController (StudentService service) {
		this.service = service;
	}
	
	@GetMapping
	public String listStudents(Model model) {
		model.addAttribute("students", service.getAllStudent());
		return "students";
	}
	
	@GetMapping("/add")
	public String addForm(Model model) {
		model.addAttribute("student", new Student());
		return "addStudent";
	}
	
	@PostMapping("/save")
	public String saveStudent(Student std) {
		service.saveStudent(std);
		return "redirect:/students";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable Long id) {
		service.deleteStudent(id);	
		return "redirect:/students";
	}
	
}
