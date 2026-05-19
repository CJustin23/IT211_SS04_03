package com.it211_ss04_03;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    // Tình huống A — Xem chi tiết phim
    // Endpoint: GET /api/v1/movies/M001
    @GetMapping("/{movieId}")
    public String getMovieDetail(@PathVariable("movieId") String movieId) {
        // Trong thực tế sẽ gọi xuống Service để tìm phim theo ID
        return "Thông tin chi tiết của bộ phim có movieId = " + movieId;
    }

    // Tình huống B — Lọc theo thể loại
    // Endpoint: GET /api/v1/movies?genre=Sci-Fi
    @GetMapping
    public String getMoviesByGenre(@RequestParam(name = "genre", required = false) String genre) {
        if (genre == null || genre.isEmpty()) {
            return "Danh sách tất cả phim (Không áp dụng bộ lọc)";
        }
        // Trong thực tế sẽ gọi xuống Service để lọc danh sách phim theo thể loại
        return "Danh sách tất cả phim thuộc thể loại " + genre;
    }
}