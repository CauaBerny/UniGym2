package br.com.apiunigym.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.apiunigym.DAO.IProfessor;
import br.com.apiunigym.model.Professor;

import java.util.Optional;

@Service
public class ProfessorDatailsService implements UserDetailsService {

    @Autowired
    private IProfessor professorRepository;

    /**
     * Este método é chamado pelo Spring Security para carregar os dados do usuário.
     * O 'username' aqui será o RA do professor, enviado pelo formulário de login.
     *
     * @param username O RA do professor (como String)
     * @return UserDetails (a entidade Professor)
     * @throws UsernameNotFoundException Se o professor não for encontrado
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        long ra;
        try {
            // Tenta converter o RA de String para long
            ra = Long.parseLong(username);
        } catch (NumberFormatException e) {
            // Se não for um número, lança exceção
            throw new UsernameNotFoundException("RA do Professor inválido: " + username);
        }

        // Busca o professor pelo RA
        Optional<Professor> professorOptional = professorRepository.findByRa(ra);

        // Se não encontrar, lança exceção
        if (professorOptional.isEmpty()) {
            throw new UsernameNotFoundException("Professor não encontrado com o RA: " + username);
        }

        // Retorna a entidade Professor, que implementa UserDetails
        return professorOptional.get();
    }
}
