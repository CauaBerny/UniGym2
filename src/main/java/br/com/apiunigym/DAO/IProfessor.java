package br.com.apiunigym.DAO;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.apiunigym.model.Professor;


public interface IProfessor extends JpaRepository<Professor, Long>{
 Optional<Professor> findByRa(long ra);
}
