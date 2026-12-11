package com.pokemon_backend;

import com.pokemon_backend.infraestructura.RepositorioPokemon;
import com.pokemon_backend.infraestructura.SqliteDataSourceConfig;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

public class Main {
    public static void main(String[] args) throws Exception {

        SqliteDataSourceConfig config = new SqliteDataSourceConfig();
        DataSource dataSource = config.dataSource();
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        RepositorioPokemon repo = new RepositorioPokemon(jdbcTemplate);

        repo.init();

        Pokemon p1 = new Pokemon("Bulbasaur","hoja",0,1,7);
        repo.insertPokemon(p1);


        System.out.println("Por id 1: " + repo.getPokemonById(1));

        System.out.println("Todos en BD: " + repo.getAll());
    }
}
