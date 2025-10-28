package com.example.springmvc.sprngWeb.dao;

import com.example.springmvc.sprngWeb.models.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;


@Component
public class PersonDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public PersonDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
//    private static int Count;

    // подключение к БД postgresql в ручную не используя jdbcTemplate

//    private static final String URL = "jdbc:postgresql://localhost:5432/first_db";
//    private static final String USERNAME = "postgres";
//    private static final String PASSWORD = "161072";
//
//    private static Connection connection;
//
//    static {
//        try {
//            Class.forName("org.postgresql.Driver");
//        } catch (ClassNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//        try {
//            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }

    public List<Person> index() {
        return jdbcTemplate.query("SELECT * FROM Person", new BeanPropertyRowMapper<>(Person.class));
    }


    public Person show(int id) {
        return jdbcTemplate.query("SELECT * FROM Person where id=?",
                new Object[]{id}, new BeanPropertyRowMapper<>(Person.class)).stream().findAny().orElse(null);
    }

    public void save(Person person) {
    jdbcTemplate.update("insert into Person values (1,?,?,?)",person.getName(),person.getAge(),person.getEmail());

    }

    public void update(int id, Person updatePerson) {
       jdbcTemplate.update("update Person SET name=?, age=?, email=? where id=?",
               updatePerson.getName(),updatePerson.getAge(),updatePerson.getEmail(),id);
    }

    public void delete(int id) {
        jdbcTemplate.update("delete from Person where id=?",id);

    }
}
