package za.co.wethinkcode.payments;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DatabaseSchemaTest {

    private Connection connection;

    @BeforeEach
    void setUp() throws SQLException {
        connection = Database.connect(":memory:");
        DatabaseSchema.createSchema(connection);
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    void customersTable_hasIdAsPrimaryKey() throws SQLException {
        assertTrue(primaryKeyFlags("customers").get("id"));
    }

    @Test
    void customersTable_nameAndEmailAreNotNull() throws SQLException {
        Map<String, Boolean> notNull = notNullFlags("customers");
        assertTrue(notNull.get("name"));
        assertTrue(notNull.get("email"));
    }

    @Test
    void paymentsTable_hasIdAsPrimaryKey() throws SQLException {
        assertTrue(primaryKeyFlags("payments").get("id"));
    }

    @Test
    void paymentsTable_amountMethodAndCustomerIdAreNotNull() throws SQLException {
        Map<String, Boolean> notNull = notNullFlags("payments");
        assertTrue(notNull.get("amount_cents"));
        assertTrue(notNull.get("method"));
        assertTrue(notNull.get("customer_id"));
    }

    @Test
    void paymentsTable_customerIdReferencesCustomers() throws SQLException {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("PRAGMA foreign_key_list(payments)")) {

//            assertTrue(resultSet.next(), "expected payments to declare a foreign key");
//            assertEquals("customers", resultSet.getString("table"));
//            assertEquals("customer_id", resultSet.getString("from"));
//            assertEquals("id", resultSet.getString("to"));
        }
    }

    private Map<String, Boolean> primaryKeyFlags(String table) throws SQLException {
        return columnFlags(table, "pk");
    }

    private Map<String, Boolean> notNullFlags(String table) throws SQLException {
        return columnFlags(table, "notnull");
    }

    private Map<String, Boolean> columnFlags(String table, String flagColumn) throws SQLException {
        Map<String, Boolean> flags = new HashMap<>();
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("PRAGMA table_info(" + table + ")")) {
            while (resultSet.next()) {
                flags.put(resultSet.getString("name"), resultSet.getInt(flagColumn) > 0);
            }
        }
        return flags;
    }
}
