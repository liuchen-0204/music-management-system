package com.music.service;

import com.music.model.Music;
import com.music.repository.MusicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MusicService {

    @Autowired
    private MusicRepository musicRepository;

    public List<Music> getAllMusic() {
        return musicRepository.findAll();
    }

    public Optional<Music> getMusicById(Long id) {
        return musicRepository.findById(id);
    }

    public Music saveMusic(Music music) {
        return musicRepository.save(music);
    }

    public void deleteMusic(Long id) {
        musicRepository.deleteById(id);
    }

    public List<Music> searchByArtist(String artist) {
        return musicRepository.findByArtistContainingIgnoreCase(artist);
    }

    public List<Music> searchByTitle(String title) {
        return musicRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Music> searchByGenre(String genre) {
        return musicRepository.findByGenreContainingIgnoreCase(genre);
    }
}