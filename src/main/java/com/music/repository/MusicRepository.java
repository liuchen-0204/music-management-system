package com.music.repository;

import com.music.model.Music;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MusicRepository extends JpaRepository<Music, Long> {
    List<Music> findByArtistContainingIgnoreCase(String artist);
    List<Music> findByTitleContainingIgnoreCase(String title);
    List<Music> findByGenreContainingIgnoreCase(String genre);
}