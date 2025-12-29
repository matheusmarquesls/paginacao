package sptech.school.paginacao.service;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import sptech.school.paginacao.entity.Usuario;
import sptech.school.paginacao.entity.Usuario;
import sptech.school.paginacao.repository.UsuarioRepository;



@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Page<Usuario> getUsersPaginated(int page, int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("nome").ascending());

        return usuarioRepository.findAll(pageable);
    }
}
