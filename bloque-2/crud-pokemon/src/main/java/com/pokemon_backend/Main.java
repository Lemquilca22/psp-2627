//package com.pokemon_backend;
//
//import com.pokemon_backend.infraestructura.RepositorioPokemon;
//import com.pokemon_backend.infraestructura.SqliteDataSourceConfig;
//import org.springframework.jdbc.core.JdbcTemplate;
//
//import javax.sql.DataSource;
//
//public class Main {
//    public static void main(String[] args) throws Exception {
//
//        SqliteDataSourceConfig config = new SqliteDataSourceConfig();
//        DataSource dataSource = config.dataSource();
//        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//        RepositorioPokemon repo = new RepositorioPokemon(jdbcTemplate);
//        repo.init();
//        PokemonController controller = new PokemonController(repo);
//
//        Pokemon p1 = new Pokemon("Charmander", "fuego", 0, 4, 9);
//        Pokemon p2 = new Pokemon("Charmeleon", "fuego", 0, 5, 19);
//
//        controller.crearPokemon(p1);
//        controller.crearPokemon(p2);
//
//        System.out.println("Todos: " + controller.obtenerTodos());
//        System.out.println("Buscar 1: " + controller.buscarPorId(1));
//
//        Pokemon buscado = controller.buscarPorId(1);
//        if (buscado != null) {
//            buscado.setName("Charizard");
//            buscado.setWeight(90);
//            controller.actualizarPokemon(buscado);
//        }
//        System.out.println("Actualizado 1: " + controller.buscarPorId(1));
//
//        controller.eliminarPokemon(2);
//        System.out.println("Todos al final: " + controller.obtenerTodos());
//    }
//}