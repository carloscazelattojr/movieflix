package br.com.carlosjunior.moveflix.controller;

import br.com.carlosjunior.moveflix.request.MovieRequest;
import br.com.carlosjunior.moveflix.response.MovieResponse;
import br.com.carlosjunior.moveflix.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService service;

    @Operation(summary = "Salvar Filme", description = "APi para salvar filmes")
    @GetMapping
    public ResponseEntity<List<MovieResponse>> findAll() {
        return ResponseEntity.ok().body(service.findAll());
    }

    @PostMapping
    public ResponseEntity<MovieResponse> save(@RequestBody MovieRequest movie) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(movie));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> update(@PathVariable Long id, @RequestBody MovieRequest movie) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.update(id, movie));
    }

    @GetMapping("/search")
    public ResponseEntity<List<MovieResponse>> findMoviesByCategory(@RequestParam("category") Long categoryId) {
        return ResponseEntity.ok().body(service.findMoviesByCategory(categoryId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
