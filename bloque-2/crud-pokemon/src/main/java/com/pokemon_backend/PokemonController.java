package com.pokemon_backend;

import com.pokemon_backend.Pokemon;
import com.pokemon_backend.infraestructura.RepositorioPokemon;
import java.util.List;

public class PokemonController {

    private final RepositorioPokemon repositorioPokemon;

    public PokemonController(RepositorioPokemon repositorioPokemon) {
        this.repositorioPokemon = repositorioPokemon;
    }

    public List<Pokemon> obtenerTodos() {
        return repositorioPokemon.getAll();
    }

    public Pokemon buscarPorId(int id) {
        if (id <= 0) {
            return null;
        }
        return repositorioPokemon.getPokemonById(id);
    }

    public void crearPokemon(Pokemon pokemon) {
        if (pokemon == null) {
            throw new IllegalArgumentException("El Pokemon no puede ser nulo");
        }
        repositorioPokemon.insertPokemon(pokemon);
    }

    public void actualizarPokemon(Pokemon pokemon) {
        if (pokemon == null || pokemon.getId()<1){
            throw new IllegalArgumentException("El pokemon no puede ser nulo ni su Id ser menor a 1");
        }
        repositorioPokemon.updatePokemon(pokemon);
        // 1. Comprueba que pokemon no sea null y que pokemon.getId() > 0
        // 2. Llama a repositorioPokemon.updatePokemon(pokemon)
    }

    public void eliminarPokemon(int id) {
        if (id<1){
            throw new IllegalArgumentException("El Id del pokemon debe ser mayor o igual a 1");
        }
        repositorioPokemon.deletePokemon(id);
        // 1. Comprueba que id > 0
        // 2. Llama a repositorioPokemon.deletePokemon(id)
    }
}
