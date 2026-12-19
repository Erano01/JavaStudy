package me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.factories.Connection;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.products.statement.PreparedStatement;

// Client -> bağlantı metodun en başında alınır, Spring'de @Transactional da böyle yapar.
// Metot veritabanına hiç gitmeden dönerse bu bağlantı boşuna açılmış olur.
public class UserService {

    private final DataSource dataSource;

    public UserService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean changeEmail(String name, String email) {
        try (Connection connection = dataSource.getConnection()) {
            if (!email.contains("@")) {
                System.out.println("invalid email: " + email);
                return false;
            }
            PreparedStatement statement = connection.prepareStatement("UPDATE users SET email = ? WHERE name = ?");
            statement.setString(1, email);
            statement.setString(2, name);
            return statement.executeUpdate() == 1;
        }
    }
}
