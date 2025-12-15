package br.com.carlosjunior.moveflix.service;

import br.com.carlosjunior.moveflix.entity.Category;
import br.com.carlosjunior.moveflix.entity.Movie;
import br.com.carlosjunior.moveflix.entity.Streaming;
import br.com.carlosjunior.moveflix.mapper.MovieMapper;
import br.com.carlosjunior.moveflix.repository.MovieRepository;
import br.com.carlosjunior.moveflix.request.MovieRequest;
import br.com.carlosjunior.moveflix.response.MovieResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository repository;
    private final CategoryService categoryService;
    private final StreamingService streamingService;

    public MovieResponse save(MovieRequest movieRequest) {
        Movie movie = MovieMapper.toMovie(movieRequest);
        movie.setCategories(findCategories(movie.getCategories()));
        movie.setStreamings(findStreamings(movie.getStreamings()));
        return MovieMapper.toResponse(repository.save(movie));
    }

    public List<MovieResponse> findAll() {
        List<Movie> movies = repository.findAll();
        return movies.stream().map(MovieMapper::toResponse).toList();
    }

    private List<Category> findCategories(List<Category> categories) {
        List<Category> categoriesFound = new ArrayList<>();

        categories.forEach(category ->
                categoryService.findByIdEntity(category.getId())
                        .ifPresent(categoriesFound::add) // <- resolve
        );
        return categoriesFound;
    }

    private List<Streaming> findStreamings(List<Streaming> streamings) {
        List<Streaming> streamingsFound = new ArrayList<>();

        streamings.forEach(streaming ->
                streamingService.findByIdEntity(streaming.getId())
                        .ifPresent(streamingsFound::add) // <- resolve
        );
        return streamingsFound;
    }

    public Optional<MovieResponse> findById(Long id) {
        Optional<Movie> streaming = repository.findById(id);
        return streaming.map(MovieMapper::toResponse);
    }

    public MovieResponse update(Long id, MovieRequest request) {
        Optional<Movie> movieOpt = repository.findById(id);
        if (movieOpt.isPresent()) {
            List<Category> categories = findCategories(movieOpt.get().getCategories());
            List<Streaming> streamings = findStreamings(movieOpt.get().getStreamings());
            Movie movie = movieOpt.get();
            movie.setTitle(movie.getTitle());
            movie.setDescription(movie.getDescription());
            movie.setReleaseDate(movie.getReleaseDate());
            movie.setRating(movie.getRating());

            movie.getCategories().clear();
            movie.setCategories(categories);

            movie.getStreamings().clear();
            movie.setStreamings(streamings);
            movie = repository.save(movie);
            return MovieMapper.toResponse(movie);
        }
        return MovieMapper.toResponse(movieOpt.get());
    }

    public List<MovieResponse> findMoviesByCategory(Long categoryId) {
        List<Movie> movies = repository.findMovieByCategories(List.of(categoryId));
        return movies.stream().map(MovieMapper::toResponse).toList();
    }

    public void delete(Long id) {

        repository.deleteById(id);
    }
}
