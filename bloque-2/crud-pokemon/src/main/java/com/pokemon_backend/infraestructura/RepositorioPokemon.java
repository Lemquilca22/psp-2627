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
                order INTEGER,
                weight INTEGER
                
            )
        """);
    }
    public List<Pokemon> getAll(){
        String sql = "SELECT id, name, type, baseExperience, order, weight FROM pokemons";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Pokemon(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getInt("baseExperience"),
                rs.getInt("order"),
                rs.getInt("weight")

        ));
    }
}
