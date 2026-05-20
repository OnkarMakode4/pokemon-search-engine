package com.pokemon_backend.controller;

import com.pokemon_backend.dto.PokemonResponse;
import com.pokemon_backend.service.PokemonService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")
@CrossOrigin(origins = "*")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/{name}")
    public PokemonResponse getPokemon(
            @PathVariable String name) {

        return pokemonService.getPokemon(name);
    }
}