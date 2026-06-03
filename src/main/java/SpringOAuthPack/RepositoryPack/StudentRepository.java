package SpringOAuthPack.RepositoryPack;

import org.springframework.data.jpa.repository.JpaRepository;

import SpringOAuthPack.EntityPack.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
         
}
