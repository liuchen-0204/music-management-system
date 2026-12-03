package com.music.controller;

import com.music.model.Music;
import com.music.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MusicController {

    @Autowired
    private MusicService musicService;

    @GetMapping("/")
    public String index(Model model) {
        List<Music> musicList = musicService.getAllMusic();
        model.addAttribute("musicList", musicList);
        model.addAttribute("music", new Music()); // 确保不为null
        return "index";
    }

    @PostMapping("/add")
    public String addMusic(@ModelAttribute Music music) {
        musicService.saveMusic(music);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editMusic(@PathVariable Long id, Model model) {
        Music music = musicService.getMusicById(id).orElse(new Music()); // 确保不为null
        List<Music> musicList = musicService.getAllMusic();
        model.addAttribute("music", music);
        model.addAttribute("musicList", musicList);
        return "index";
    }

    @PostMapping("/update")
    public String updateMusic(@ModelAttribute Music music) {
        musicService.saveMusic(music);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteMusic(@PathVariable Long id) {
        musicService.deleteMusic(id);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String searchMusic(@RequestParam("query") String query,
                              @RequestParam("type") String type,
                              Model model) {
        List<Music> musicList;
        switch (type) {
            case "artist":
                musicList = musicService.searchByArtist(query);
                break;
            case "title":
                musicList = musicService.searchByTitle(query);
                break;
            case "genre":
                musicList = musicService.searchByGenre(query);
                break;
            default:
                musicList = musicService.getAllMusic();
                break;
        }

        model.addAttribute("musicList", musicList);
        model.addAttribute("music", new Music()); // 确保不为null
        model.addAttribute("searchQuery", query);
        model.addAttribute("searchType", type);
        return "index";
    }
}