package br.com.carlosjunior.moveflix.service;

import br.com.carlosjunior.moveflix.entity.Streaming;
import br.com.carlosjunior.moveflix.mapper.StreamingMapper;
import br.com.carlosjunior.moveflix.repository.StreamingRepository;
import br.com.carlosjunior.moveflix.request.StreamingRequest;
import br.com.carlosjunior.moveflix.response.StreamingResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StreamingService {

    private final StreamingRepository repository;

    public List<StreamingResponse> findAll() {
        List<Streaming> streamings = repository.findAll();
        return streamings.stream().map(StreamingMapper::toResponse).toList();
    }


    public StreamingResponse save(@Valid StreamingRequest streamingResponse) {
        Streaming streaming = StreamingMapper.toStreaming(streamingResponse);
        return StreamingMapper.toResponse(repository.save(streaming));
    }

    public Optional<StreamingResponse> findById(Long id) {
        Optional<Streaming> streaming = repository.findById(id);
        return streaming.map(StreamingMapper::toResponse);
    }

    public Optional<Streaming> findByIdEntity(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

