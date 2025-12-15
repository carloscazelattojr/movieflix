package br.com.carlosjunior.moveflix.mapper;

import br.com.carlosjunior.moveflix.entity.Streaming;
import br.com.carlosjunior.moveflix.request.StreamingRequest;
import br.com.carlosjunior.moveflix.response.StreamingResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class StreamingMapper {

    public static Streaming toStreaming(StreamingRequest request) {
        return Streaming.builder()
                .name(request.name())
                .build();
    }

    public static StreamingResponse toResponse(Streaming response) {
        return StreamingResponse
                .builder()
                .id(response.getId())
                .name(response.getName())
                .build();
    }

}