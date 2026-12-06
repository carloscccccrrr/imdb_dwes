package com.credencia.imdb.app;

import com.credencia.imdb.model.*;
import com.credencia.imdb.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ComprobacionConsola implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final DirectorRepository directorRepository;
    private final ActorRepository actorRepository;
    private final GenreRepository genreRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final MovieListRepository movieListRepository;

    public ComprobacionConsola(MovieRepository movieRepository,
                               DirectorRepository directorRepository,
                               ActorRepository actorRepository,
                               GenreRepository genreRepository,
                               RoleRepository roleRepository,
                               UserRepository userRepository,
                               CommentRepository commentRepository,
                               MovieListRepository movieListRepository) {
        this.movieRepository = movieRepository;
        this.directorRepository = directorRepository;
        this.actorRepository = actorRepository;
        this.genreRepository = genreRepository;
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
        this.movieListRepository = movieListRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        System.out.println("\n========== IMDB DWES · COMPROBACIONES ==========\n");

        // 1. Ficha de Matrix
        System.out.println("== 1 · Ficha de Matrix ==");
        Movie matrix = movieRepository.findById(207992).orElseThrow();

        System.out.println(matrix.getName() + " (" + matrix.getYear()
                + ") - Nota: " + matrix.getRating());

        System.out.println("Géneros:");
        matrix.getGenres().forEach(g -> System.out.println(" - " + g.getName()));

        System.out.println("Directores:");
        matrix.getDirectors().forEach(d ->
                System.out.println(" - " + d.getFirstName() + " " + d.getLastName()));

        // 2. Reparto de Matrix
        System.out.println("\n== 2 · Reparto de Matrix ==");
        List<Role> matrixRoles =
                roleRepository.findByMovie_IdOrderByActor_LastNameAscActor_FirstNameAsc(207992);

        System.out.println("Total de papeles: " + matrixRoles.size());

        matrixRoles.forEach(r ->
                System.out.println(r.getActor().getFirstName() + " "
                        + r.getActor().getLastName() + " - " + r.getCharacterName()));

        // 3. Filmografía de Kevin Bacon
        System.out.println("\n== 3 · Filmografía de Kevin Bacon ==");
        Actor bacon = actorRepository
                .findByFirstNameIgnoreCaseAndLastNameIgnoreCase("Kevin", "Bacon")
                .orElseThrow();

        List<Role> baconRoles = roleRepository.findByActor_IdOrderByMovie_YearAsc(bacon.getId());

        System.out.println("Total de películas: " + baconRoles.size());
        baconRoles.forEach(r ->
                System.out.println(r.getMovie().getYear() + " - "
                        + r.getMovie().getName() + " - " + r.getCharacterName()));

        // 4. Películas de Quentin Tarantino
        System.out.println("\n== 4 · Películas de Quentin Tarantino ==");
        List<Movie> tarantinoMovies =
                movieRepository.findDistinctByDirectors_FirstNameIgnoreCaseAndDirectors_LastNameIgnoreCaseOrderByYearAsc(
                        "Quentin", "Tarantino");

        tarantinoMovies.forEach(m ->
                System.out.println(m.getYear() + " - " + m.getName()));

        // 5. Películas de ciencia ficción
        System.out.println("\n== 5 · Películas de Sci-Fi ==");
        List<Movie> sciFiMovies =
                movieRepository.findByGenres_NameIgnoreCaseOrderByRatingDesc("Sci-Fi");

        System.out.println("Total: " + sciFiMovies.size());
        sciFiMovies.forEach(m ->
                System.out.println(m.getName() + " - " + m.getRating()));

        // 6. Top 10 películas
        System.out.println("\n== 6 · Top 10 películas ==");
        List<Movie> topMovies =
                movieRepository.findTop10ByRatingIsNotNullOrderByRatingDescNameAsc();

        topMovies.forEach(m ->
                System.out.println(m.getName() + " - " + m.getRating()));

        // 7. Películas sin nota
        System.out.println("\n== 7 · Películas sin nota ==");
        List<Movie> unratedMovies =
                movieRepository.findByRatingIsNullOrderByNameAsc();

        unratedMovies.forEach(m ->
                System.out.println(m.getName() + " (" + m.getYear() + ")"));

        // 8. Títulos que contienen the
        System.out.println("\n== 8 · Películas cuyo título contiene 'the' ==");
        List<Movie> titlesWithThe =
                movieRepository.findByNameContainingIgnoreCaseOrderByNameAsc("the");

        System.out.println("Total: " + titlesWithThe.size());
        titlesWithThe.forEach(m -> System.out.println(m.getName()));

        // 9. Crear usuario, comentario y lista si no existen
        System.out.println("\n== 9 · Usuario, comentario y lista de prueba ==");

        User user = userRepository.findByUsername("prueba").orElseGet(() -> {
            User newUser = new User();
            newUser.setUsername("prueba");
            newUser.setEmail("prueba@imdbdwes.local");
            newUser.setPassword("prueba");
            newUser.setUserRole(UserRole.USER);
            newUser.setActive(true);
            newUser.setCreatedAt(LocalDateTime.now());
            return userRepository.save(newUser);
        });

        if (!commentRepository.existsByUser_IdAndMovie_Id(user.getId(), 207992)) {
            Comment comment = new Comment();
            comment.setText("Comentario de prueba sobre Matrix.");
            comment.setCreatedAt(LocalDateTime.now());
            comment.setUpdatedAt(LocalDateTime.now());
            comment.setUser(user);
            comment.setMovie(matrix);
            commentRepository.save(comment);
        }

        MovieList movieList = movieListRepository
                .findByUser_IdAndName(user.getId(), "Ciencia ficción")
                .orElseGet(() -> {
                    MovieList newList = new MovieList();
                    newList.setName("Ciencia ficción");
                    newList.setDescription("Lista de películas de ciencia ficción.");
                    newList.setCreatedAt(LocalDateTime.now());
                    newList.setUser(user);
                    return movieListRepository.save(newList);
                });

        movieList.getMovies().addAll(sciFiMovies);
        movieListRepository.save(movieList);

        System.out.println("Usuario: " + user.getUsername());
        System.out.println("Comentarios sobre Matrix: "
                + commentRepository.countByMovie_Id(207992));
        System.out.println("Películas en la lista: " + movieList.getMovies().size());

        // 10. Crear y borrar una película de prueba
        System.out.println("\n== 10 · Crear y borrar película de prueba ==");

        Movie testMovie = new Movie();
        testMovie.setName("ZZZ - Película de prueba UT2");
        testMovie.setYear(2026);
        testMovie.setRating(1.0f);

        Director testDirector = new Director();
        testDirector.setFirstName("Director");
        testDirector.setLastName("De Prueba");
        directorRepository.save(testDirector);

        Genre action = genreRepository.findByNameIgnoreCase("Action").orElseThrow();

        testMovie.getDirectors().add(testDirector);
        testMovie.getGenres().add(action);
        movieRepository.saveAndFlush(testMovie);

        Role testRole = new Role();
        testRole.setActor(bacon);
        testRole.setMovie(testMovie);
        testRole.setCharacterName("Personaje de prueba");
        roleRepository.save(testRole);

        Comment testComment = new Comment();
        testComment.setText("Comentario de prueba para borrar.");
        testComment.setCreatedAt(LocalDateTime.now());
        testComment.setUpdatedAt(LocalDateTime.now());
        testComment.setUser(user);
        testComment.setMovie(testMovie);
        commentRepository.save(testComment);

        movieList.getMovies().add(testMovie);
        movieListRepository.saveAndFlush(movieList);

        System.out.println("Antes del borrado:");
        System.out.println("Películas de Kevin Bacon: "
                + roleRepository.countByActor_Id(bacon.getId()));
        System.out.println("Películas en la lista: " + movieList.getMovies().size());

        // Se elimina el papel del actor
        roleRepository.delete(testRole);
        roleRepository.flush();

        // Se elimina el comentario de prueba
        commentRepository.delete(testComment);
        commentRepository.flush();

        // Se quita la película de la lista
        movieList.getMovies().remove(testMovie);
        movieListRepository.saveAndFlush(movieList);

        // Se elimina la película
        movieRepository.delete(testMovie);
        movieRepository.flush();

        System.out.println("Después del borrado:");
        System.out.println("Películas de Kevin Bacon: "
                + roleRepository.countByActor_Id(bacon.getId()));
        System.out.println("Películas en la lista: " + movieList.getMovies().size());
        System.out.println("El papel de prueba existe: "
                + roleRepository.existsByActor_IdAndMovie_Id(bacon.getId(), testMovie.getId()));
        System.out.println("El comentario de prueba existe: "
                + commentRepository.existsByUser_IdAndMovie_Id(user.getId(), testMovie.getId()));

        System.out.println("\n========== FIN DE LAS COMPROBACIONES ==========\n");
    }
}