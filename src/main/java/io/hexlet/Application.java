package io.hexlet;

import java.sql.*;

public class Application {
    // Нужно указывать базовое исключение,
    // потому что выполнение запросов может привести к исключениям
    public static void main(String[] args) throws SQLException {
        // Создаем соединение с базой в памяти
        // База создается прямо во время выполнения этой строчки
        // Здесь mem означает, что подключение происходит к базе данных в памяти,
        // а hexlet_test — это имя базы данных
        try (var conn = DriverManager.getConnection("jdbc:h2:mem:hexlet_test");) {
            String sql = "CREATE TABLE users (id BIGINT PRIMARY KEY AUTO_INCREMENT," +
                    "username VARCHAR(255), phone VARCHAR(255))";

            // Чтобы выполнить запрос, создадим объект statement
            try (var statement = conn.createStatement()) {
                // Выполняем запрос
                statement.execute(sql);
            }

            String sql2 = "INSERT INTO users (username, phone) VALUES " +
                    "('tommy', '123456789'), " +
                    "('alice', '987654321'), " +
                    "('bob', '555123456'), " +
                    "('charlie', '444789012')," +
                    "('diana', '333456789'), " +
                    "('edward', '222890123'), " +
                    "('fiona', '111234567'), " +
                    "('george', '999876543')," +
                    "('hannah', '888210987'), " +
                    "('ian', '777345678'), " +
                    "('jess', '666567890'), " +
                    "('kevin', '555987654'), " +
                    "('laura', '444112233'), " +
                    "('mike', '333445566'), " +
                    "('nina', '222778899'), " +
                    "('oscar', '111009988'), " +
                    "('paul', '999334455'), " +
                    "('quinn', '888667788'), " +
                    "('rachel', '777990011'), " +
                    "('steve', '666223344');";
            try (var statement2 = conn.createStatement();) {
                statement2.executeUpdate(sql2);
            }

            String  sql3 = "SELECT username, phone FROM users";
            try (var statement3 = conn.createStatement();) {

                // Здесь вы видите указатель на набор данных в памяти СУБД
                ResultSet resultSet = statement3.executeQuery(sql3);
                // Набор данных — это итератор
                // Мы перемещаемся по нему с помощью next() и каждый раз получаем новые значения
                while (resultSet.next()) {
                    System.out.printf("%s%n%s%n",
                            resultSet.getString("username"),
                            resultSet.getString("phone"));
                }
            }
        }
    }
}