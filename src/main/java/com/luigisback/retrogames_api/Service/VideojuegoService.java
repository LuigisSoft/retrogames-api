
package com.luigisback.retrogames_api.Service;

import com.luigisback.retrogames_api.Entity.EstadoVideojuego;
import com.luigisback.retrogames_api.Entity.Videojuego;
import com.luigisback.retrogames_api.Exception.VideojuegoNotFoundException;
import com.luigisback.retrogames_api.Repository.VideojuegoRepository;
import com.luigisback.retrogames_api.dto.VideojuegoRequest;
import com.luigisback.retrogames_api.dto.VideojuegoResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class VideojuegoService {

    private final VideojuegoRepository videojuegoRepository;

    public VideojuegoService(VideojuegoRepository videojuegoRepository) {
        this.videojuegoRepository = videojuegoRepository;
    }

    // Convierte una entidad Videojuego en un DTO VideojuegoResponse
    private VideojuegoResponse convertirAResponse(Videojuego videojuego) {

        VideojuegoResponse response = new VideojuegoResponse();

        response.setId(videojuego.getId());
        response.setTitulo(videojuego.getTitulo());
        response.setPrecio(videojuego.getPrecio());
        response.setPlataforma(videojuego.getPlataforma());
        response.setEstado(videojuego.getEstado());
        response.setYear(videojuego.getYear());
        response.setImagenUrl(videojuego.getImagenUrl());

        return response;
    }

    // Obtener todos los videojuegos
    public List<VideojuegoResponse> obtenerVideojuego() {
        return videojuegoRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    // Obtener un videojuego por ID
    public VideojuegoResponse obtenerPorId(Long id) {

        Videojuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new VideojuegoNotFoundException(
                        "Videojuego no encontrado"
                ));

        return convertirAResponse(videojuego);
    }

    // Crear un videojuego
    public VideojuegoResponse crearVideojuego(VideojuegoRequest request) {

        Videojuego videojuego = new Videojuego();

        videojuego.setTitulo(request.getTitulo());
        videojuego.setPlataforma(request.getPlataforma());
        videojuego.setYear(request.getYear());
        videojuego.setEstado(request.getEstado());
        videojuego.setPrecio(request.getPrecio());
        videojuego.setImagenUrl(request.getImagenUrl());
        Videojuego guardado = videojuegoRepository.save(videojuego);

        return convertirAResponse(guardado);
    }

    // Actualizar un videojuego
    public VideojuegoResponse actualizarVideojuego(Long id, VideojuegoRequest request) {

        Videojuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new VideojuegoNotFoundException(
                        "Videojuego no encontrado"
                ));

        videojuego.setTitulo(request.getTitulo());
        videojuego.setPlataforma(request.getPlataforma());
        videojuego.setYear(request.getYear());
        videojuego.setEstado(request.getEstado());
        videojuego.setPrecio(request.getPrecio());
        videojuego.setImagenUrl(request.getImagenUrl());


        Videojuego actualizado = videojuegoRepository.save(videojuego);

        return convertirAResponse(actualizado);
    }

    // Eliminar un videojuego
    public void eliminarVidejuego(Long id) {

        Videojuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new VideojuegoNotFoundException(
                        "Videojuego no encontrado"
                ));

        videojuegoRepository.delete(videojuego);
    }

    // Obtener videojuegos paginados
    public Page<VideojuegoResponse> obtenerVideojuegosPaginados(Pageable pageable) {

        return videojuegoRepository.findAll(pageable)
                .map(this::convertirAResponse);
    }

    // Buscar por título
    public List<VideojuegoResponse> buscarPorTitulo(String titulo) {

        return videojuegoRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    // Buscar por plataforma
    public List<VideojuegoResponse> buscarPorPlataforma(String plataforma) {

        return videojuegoRepository.findByPlataformaIgnoreCase(plataforma)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    // Buscar por estado
    public List<VideojuegoResponse> buscarPorEstado(EstadoVideojuego estado) {

        return videojuegoRepository.findByEstado(estado)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    // Buscar por rango de precio
    public List<VideojuegoResponse> buscarPorRangoPrecio(
            BigDecimal precioMin, BigDecimal precioMax) {

        return videojuegoRepository.findByPrecioBetween(precioMin, precioMax)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }
}
