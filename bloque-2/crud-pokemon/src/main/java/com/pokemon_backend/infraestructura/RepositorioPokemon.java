package com.pokemon_backend.infraestructura;

import com.pokemon_backend.Pokemon;
import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RepositorioPokemon {

    private final JdbcTemplate jdbcTemplate;

    public RepositorioPokemon(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void init(){
        jdbcTemplate.execute("""
            CREATE TABLE IF NOT EXISTS pokemons (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT not null,
                type TEXT not null,
                baseExperience INTEGER,
                "sortOrder" INTEGER,
                weight INTEGER
                
            )
        """);
    }
    public void insertPokemon (Pokemon pokemon){
        String sql = "INSERT INTO pokemons (name, type, baseExperience, sortOrder, weight) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getBaseExperience(),
                pokemon.getSortOrder(),
                pokemon.getWeight()
        );
    }
    public List<Pokemon> getAll(){
        String sql = "SELECT id, name, type, baseExperience, sortOrder, weight FROM pokemons";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Pokemon(
                //rs son filas
                //Él".getInt o String" convierte la columna de una fila en java
                //Aquí lo que pasa es que para mostrarlo en Java se debe convertir en un objeto
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getInt("baseExperience"),
                rs.getInt("sortOrder"),
                rs.getInt("weight")

        ));
    }
    public Pokemon getPokemonById(int id){
        String sql = "SELECT id, name, type, baseExperience, sortOrder, weight FROM pokemons WHERE id= ?";
        List<Pokemon> resultados = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Pokemon(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getInt("baseExperience"),
                        rs.getInt("sortOrder"),
                        rs.getInt("weight")

                ), id
        );
        if(resultados.isEmpty()){
            return null;
        }
        return resultados.get(0);// Aquí devuelvo un objeto de tipo pokemon, si no, no me deja.
    }
    public void deletePokemon(int id){
        String sql = "DELETE FROM pokemons WHERE id = ?";
        jdbcTemplate.update(sql,id);
    }
    public void updatePokemon(Pokemon pokemon){
        String sql = "UPDATE pokemons SET name = ?, type = ?, baseExperience = ?, sortOrder = ?, weight = ? WHERE id = ?";
        jdbcTemplate.update(
                sql,
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getBaseExperience(),
                pokemon.getSortOrder(),
                pokemon.getWeight(),
                pokemon.getId()


        );
    }
}
