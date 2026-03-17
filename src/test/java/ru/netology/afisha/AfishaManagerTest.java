package ru.netology.afisha;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AfishaManagerTest {

    private String[] movies = {
            "Бладшот",
            "Вперёд",
            "Отель Белград",
            "Джентльмены",
            "Человек-невидимка",
            "Тролли. Мировой тур",
            "Номер один"
    };

    @Test
    void shouldFindAllMovies() {
        AfishaManager manager = new AfishaManager();

        for (String movie : movies) {
            manager.add(movie);
        }

        String[] actual = manager.findAll();

        assertArrayEquals(movies, actual);
    }

    @Test
    void shouldReturnLast5MoviesDefaultLimit() {
        AfishaManager manager = new AfishaManager();

        for (String movie : movies) {
            manager.add(movie);
        }

        String[] expected = {
                "Номер один",
                "Тролли. Мировой тур",
                "Человек-невидимка",
                "Джентльмены",
                "Отель Белград"
        };

        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldReturnLast3MoviesCustomLimit() {
        AfishaManager manager = new AfishaManager(3);

        for (String movie : movies) {
            manager.add(movie);
        }

        String[] expected = {
                "Номер один",
                "Тролли. Мировой тур",
                "Человек-невидимка"
        };

        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldReturnAllMoviesIfLessThanLimit() {
        AfishaManager manager = new AfishaManager(10);

        for (String movie : movies) {
            manager.add(movie);
        }

        String[] expected = {
                "Номер один",
                "Тролли. Мировой тур",
                "Человек-невидимка",
                "Джентльмены",
                "Отель Белград",
                "Вперёд",
                "Бладшот"
        };

        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }
}