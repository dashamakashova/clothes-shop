package ru.dvmakashova.repository.jdbc;

import ru.dvmakashova.entity.Category;
import ru.dvmakashova.entity.Garment;
import ru.dvmakashova.ex.DatabaseException;
import ru.dvmakashova.ex.EntityNotFoundException;
import ru.dvmakashova.repository.GarmentRepository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Хранит изделия в таблице garments в PostgreSQL. */
public class JdbcGarmentRepository implements GarmentRepository {

    private static final int FIRST_PARAMETER = 1;

    private static final String COLUMNS = "id, name, category, clothing_size, price, quantity";
    private static final String INSERT =
            "INSERT INTO garments (name, category, clothing_size, price, quantity) "
                    + "VALUES (?, ?, ?, ?, ?) RETURNING id";
    private static final String UPDATE =
            "UPDATE garments SET name = ?, category = ?, clothing_size = ?, price = ?, quantity = ? "
                    + "WHERE id = ?";
    private static final String SELECT_BY_ID = "SELECT " + COLUMNS + " FROM garments WHERE id = ?";
    private static final String SELECT_ALL = "SELECT " + COLUMNS + " FROM garments ORDER BY id";
    private static final String DELETE = "DELETE FROM garments WHERE id = ?";

    private final DataSource dataSource;

    public JdbcGarmentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Garment save(Garment garment) {
        try (Connection connection = dataSource.getConnection()) {
            if (garment.getId() == null) {
                insert(connection, garment);
            } else {
                update(connection, garment);
            }
            return garment;
        } catch (SQLException e) {
            throw new DatabaseException("Не удалось сохранить изделие", e);
        }
    }

    @Override
    public Optional<Garment> findById(Long id) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID)) {
            statement.setLong(FIRST_PARAMETER, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() ? Optional.of(mapRow(resultSet)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Не удалось найти изделие", e);
        }
    }

    @Override
    public List<Garment> findAll() {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            List<Garment> garments = new ArrayList<>();
            while (resultSet.next()) {
                garments.add(mapRow(resultSet));
            }
            return garments;
        } catch (SQLException e) {
            throw new DatabaseException("Не удалось получить список изделий", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE)) {
            statement.setLong(FIRST_PARAMETER, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Не удалось удалить изделие", e);
        }
    }

    private void insert(Connection connection, Garment garment) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(INSERT)) {
            fillFields(statement, garment);
            try (ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                garment.setId(resultSet.getLong("id"));
            }
        }
    }

    private void update(Connection connection, Garment garment) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(UPDATE)) {
            int nextParameter = fillFields(statement, garment);
            statement.setLong(nextParameter, garment.getId());
            if (statement.executeUpdate() == 0) {
                throw new EntityNotFoundException(garment.getId());
            }
        }
    }

    /** Подставляет поля изделия в запрос и возвращает номер следующего параметра. */
    private int fillFields(PreparedStatement statement, Garment garment) throws SQLException {
        int index = FIRST_PARAMETER;
        statement.setString(index++, garment.getName());
        statement.setString(index++, garment.getCategory().name());
        statement.setString(index++, garment.getSize());
        statement.setInt(index++, garment.getPrice());
        statement.setInt(index++, garment.getQuantity());
        return index;
    }

    private Garment mapRow(ResultSet resultSet) throws SQLException {
        return new Garment(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                Category.valueOf(resultSet.getString("category")),
                resultSet.getString("clothing_size"),
                resultSet.getInt("price"),
                resultSet.getInt("quantity"));
    }
}
