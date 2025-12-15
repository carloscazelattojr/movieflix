package br.com.carlosjunior.moveflix.controller;

import br.com.carlosjunior.moveflix.request.StreamingRequest;
import br.com.carlosjunior.moveflix.response.StreamingResponse;
import br.com.carlosjunior.moveflix.service.StreamingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/streaming")
@RequiredArgsConstructor
public class StreamingController {

    private final StreamingService service;

    @GetMapping()
    public ResponseEntity<List<StreamingResponse>> getAllCategories() {
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping
    public ResponseEntity<StreamingResponse> save(@RequestBody @Valid StreamingRequest streaming) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(streaming));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StreamingResponse> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }


}
