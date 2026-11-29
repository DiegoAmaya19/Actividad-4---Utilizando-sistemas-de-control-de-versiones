package devseniorProyectoFinal.appJuegos.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.UserMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.User;
import devseniorproyectofinal.appjuegos.repository.TypeUserRepository;
import devseniorproyectofinal.appjuegos.repository.UserRepository;
import devseniorproyectofinal.appjuegos.services.impl.UserServiceImpl;

// Pruebas unitarias de UserServiceImpl usando Mockito (no necesitan base de datos)
@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private TypeUserRepository typeUserRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private UserResponseDTO userResponse;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .username("karen01")
                .password("Clave1234")
                .build();

        userResponse = new UserResponseDTO(user.getUuid(), "karen01", "CLIENTE", null);
    }

    @Test
    void readById_cuandoExiste_retornaElUsuario() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userMapper.toResponseDTO(user)).thenReturn(userResponse);

        var resultado = userService.readById(1L);

        assertThat(resultado.username()).isEqualTo("karen01");
    }

    @Test
    void readById_cuandoNoExiste_lanzaResourceNotFoundException() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.readById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void readByUuid_cuandoNoExiste_lanzaResourceNotFoundException() {
        var uuid = UUID.randomUUID();
        when(userRepository.findByUuid(uuid)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.readByUuid(uuid.toString()))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void readByUsername_retornaLaListaMapeada() {
        when(userRepository.findByUsernameContainingIgnoreCase("kar")).thenReturn(List.of(user));
        when(userMapper.toResponseDTO(user)).thenReturn(userResponse);

        var resultado = userService.readByUsername("kar");

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).username()).isEqualTo("karen01");
    }

    @Test
    void readAll_retornaLaPaginaConLosTotales() {
        Pageable pageable = PageRequest.of(0, 1);
        var pagina = new PageImpl<>(List.of(user), pageable, 3);
        when(userRepository.findAll(pageable)).thenReturn(pagina);
        when(userMapper.toResponseDTO(user)).thenReturn(userResponse);

        var resultado = userService.readAll(pageable);

        assertThat(resultado.content()).hasSize(1);
        assertThat(resultado.page()).isZero();
        assertThat(resultado.size()).isEqualTo(1);
        assertThat(resultado.totalElements()).isEqualTo(3);
        assertThat(resultado.totalPages()).isEqualTo(3);
    }

    @Test
    void create_cuandoElTipoDeUsuarioNoExiste_noGuardaElUsuario() {
        var request = new UserRequestDTO("karen01", "Clave1234", 5L, null);
        when(userMapper.toEntity(request)).thenReturn(user);
        when(typeUserRepository.findById(5L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.create(request))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(userRepository, never()).save(any());
    }

    @Test
    void delete_cuandoExiste_eliminaElUsuario() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        userService.delete(1L);

        verify(userRepository).delete(user);
    }

    @Test
    void delete_cuandoNoExiste_noEliminaNada() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.delete(99L))
                .isInstanceOf(RuntimeException.class);

        verify(userRepository, never()).delete(any());
    }

    @Test
    void countUsers_retornaElTotalDelRepositorio() {
        when(userRepository.count()).thenReturn(7L);

        assertThat(userService.countUsers()).isEqualTo(7L);
    }
}
