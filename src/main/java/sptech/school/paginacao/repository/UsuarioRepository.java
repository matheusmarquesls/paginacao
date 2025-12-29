package sptech.school.paginacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sptech.school.paginacao.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {



}
