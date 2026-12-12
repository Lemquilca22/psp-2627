package com.pokemon_backend;

import com.pokemon_backend.Pokemon;
import com.pokemon_backend.infraestructura.RepositorioPokemon;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/pokemons")
public class PokemonController {

    private final RepositorioPokemon repositorioPokemon;

    public PokemonController(RepositorioPokemon repositorioPokemon) {
        this.repositorioPokemon = repositorioPokemon;
    }

    @GetMapping
    public List<Pokemon> obtenerTodos() {
        return repositorioPokemon.getAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Pokemon> buscarPorId(@PathVariable int id) {
        // Para este caso debe devolver un Pokemon para que suceda lo siguiete
        // Pokemon Java --> Pokemon JSON y que se muestre por pantalla
        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Pokemon pokemon = repositorioPokemon.getPokemonById(id);
        if (pokemon == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pokemon);
    }
    @PostMapping
    public ResponseEntity<String> crearPokemon(@RequestBody Pokemon pokemon) {
        //Nota personal: Lo que va dentro de <> es lo que va a devolver la respuesta HTTP
        if (pokemon == null) {
            return ResponseEntity.badRequest().body("El Pokemon no puede ser nulo");
        }
        repositorioPokemon.insertPokemon(pokemon);
        return ResponseEntity.status(HttpStatus.CREATED).body("Pokemon creado correctamente");
    }
    @PutMapping
    public ResponseEntity<String> actualizarPokemon(@RequestBody Pokemon pokemon) {

        if (pokemon == null || pokemon.getId() < 1) {
            return ResponseEntity.badRequest().body("El pokemon no puede ser nulo ni su Id ser menor a 1");
        }
        repositorioPokemon.updatePokemon(pokemon);
        return ResponseEntity.ok("Pokemon actualizado correctamente");
        // Comprueba que pokemon no sea null y que pokemon.getId() > 0
        // Llama a repositorioPokemon.updatePokemon(pokemon)
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarPokemon(@PathVariable int id) {
        if (id < 1) {
            return ResponseEntity.badRequest().body("El Id del pokemon debe ser mayor o igual a 1");
        }
        repositorioPokemon.deletePokemon(id);
        return ResponseEntity.ok("Pokemon eliminado correctamente");
    }
}
