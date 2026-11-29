package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.util.List;

import org.springframework.data.domain.Page;

// Respuesta generica para los listados paginados
public record PageResponseDTO<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages) {

    public static <T> PageResponseDTO<T> from(Page<T> page) {
        return new PageResponseDTO<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages());
    }
}
