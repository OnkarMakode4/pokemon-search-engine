package com.pokemon_backend.service;

import com.pokemon_backend.dto.PokemonResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PokemonService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "pokemon", key = "#name")
    public PokemonResponse getPokemon(String name) {

        String url =
                "https://pokeapi.co/api/v2/pokemon/"
                        + name.toLowerCase();

        Map<String, Object> response =
                restTemplate.getForObject(url, Map.class);

        PokemonResponse pokemon =
                new PokemonResponse();

        pokemon.setName((String) response.get("name"));

        pokemon.setHeight((Integer) response.get("height"));

        pokemon.setWeight((Integer) response.get("weight"));

        List<Map<String, Object>> abilitiesData =
                (List<Map<String, Object>>) response.get("abilities");

        List<String> abilities = new ArrayList<>();

        for (Map<String, Object> ability : abilitiesData) {

            Map<String, Object> abilityInfo =
                    (Map<String, Object>) ability.get("ability");

            abilities.add((String) abilityInfo.get("name"));
        }

        pokemon.setAbilities(abilities);

        Map<String, Object> sprites =
                (Map<String, Object>) response.get("sprites");

        pokemon.setImage(
                (String) sprites.get("front_default")
        );

        return pokemon;
    }
}