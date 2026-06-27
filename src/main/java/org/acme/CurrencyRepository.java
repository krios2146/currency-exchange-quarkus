package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class CurrencyRepository {

    @Inject
    DataSource dataSource;

    public List<Currency> findAll() {
        List<Currency> currencies = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM currencies;")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    currencies.add(new Currency(
                            rs.getLong("id"),
                            rs.getString("code"),
                            rs.getString("full_name"),
                            rs.getString("sign")
                            )
                    );
                }
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return currencies;
    }
}
