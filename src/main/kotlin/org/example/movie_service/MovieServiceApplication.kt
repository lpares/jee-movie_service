package org.example.movie_service

import org.example.movie_service.entities.MovieEntity
import org.example.movie_service.repositories.MovieRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MovieServiceApplication(var movieRepository: MovieRepository) : CommandLineRunner {
    override fun run(vararg args: String) {
        movieRepository.save(MovieEntity(null, "Titanic", 1997))
        movieRepository.save(MovieEntity(null, "Avengers", 2012))
    }
}

fun main(args: Array<String>) {
    runApplication<MovieServiceApplication>(*args)
}
