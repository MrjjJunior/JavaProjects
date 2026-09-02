package za.co.wethinkcode.payments;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSchema {

    private DatabaseSchema() {
    }


            // TODO: create the `customers` and `payments` tables described in
            // resources/erd.png, including the primary key on each table, the
            // NOT NULL constraints, and the foreign key from
            // payments.customer_id to customers.id.
            
    public static void createSchema(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute("""
                   CREATE TABLE customers(
                       id INTEGER PRIMARY KEY , 
                       name TEXT NOT NULL, 
                       email TEXT NOT NULL);
                   """);

            statement.execute("""
                    CREATE TABLE payments(
                        id INTEGER PRIMARY KEY , 
                        amount_cents INTEGER NOT NULL, method TEXT NOT NULL,
                        customer_id INTEGER NOT NULL,
                        FOREIGN KEY (customer_id) REFERENCES customers (id));
                    """);
        }
    }
}
