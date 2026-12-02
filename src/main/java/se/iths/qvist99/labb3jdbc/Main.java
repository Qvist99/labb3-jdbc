package se.iths.qvist99.labb3jdbc;

import se.iths.qvist99.labb3jdbc.model.Person;
import se.sprinto.hakan.dbconnection.DatabaseManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main() {
        savePerson("John", "Doe", LocalDate.of(1997, 3, 12), 35000);


        List<Person> persons = getAllPersons();

        for (Person person : persons) {
            IO.println(person);
        }

    }


    private static List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
        ) {

            try (ResultSet rs = statement.executeQuery()) {
                Person person;
                while (rs.next()) {
                    Integer id = rs.getObject("person_id", Integer.class);
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    LocalDate dob = rs.getDate("dob").toLocalDate();
                    Double income = rs.getDouble("income");

                    person = new Person(id, firstName, lastName, dob, income);
                    persons.add(person);
                }
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }

        return persons;

    }

    private static void savePerson(String firstName, String lastName, LocalDate dob, double income) {
        String sql = "INSERT INTO person "
                + "(first_name, last_name, dob, income) "
                + "VALUES (?,?,?,?)";


        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setDate(3, Date.valueOf(dob));
            statement.setDouble(4, income);


            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
