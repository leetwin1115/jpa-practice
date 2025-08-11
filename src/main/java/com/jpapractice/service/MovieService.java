package com.jpapractice.service;

import com.jpapractice.dto.MovieRequest;
import com.jpapractice.dto.MovieResponse;
import com.jpapractice.entity.Movie;
import com.jpapractice.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    @Transactional
    public MovieResponse save(MovieRequest request) {
        Movie movie = new Movie();
        Movie savedMovie = movieRepository.save(movie);
        return new MovieResponse(
                savedMovie.getId(),
                savedMovie.getTitle()
        );
    }

    @Transactional
    public List<MovieResponse> findAll() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movie -> new MovieResponse(
                        movie.getId(),
                        movie.getTitle()
                )).toList();
    }

    @Transactional(readOnly = true)
    public MovieResponse findByMovieId(Long movieId) {

        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new IllegalArgumentException("해당하는 movieID 없습니다.")
        );

        return new MovieResponse(movie.getId(), movie.getTitle());
    }

    @Transactional
    public MovieResponse updateMovie(Long movieId, MovieRequest movieRequest) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new IllegalArgumentException("해당하는 movieID 없습니다.")
        );
        movie.updateTitle(movieRequest.getTitle());
        return new MovieResponse(
                movie.getId(),
                movie.getTitle()
        );
    }
}
