import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDemo {
    public static void main(String[] args) {
        DataSource dataSource = createDataSource();
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("Spojeni na bazu podataka!");

            Statement stmt = connection.createStatement();
            int rowsAffected = stmt.executeUpdate("UPDATE Drzava SET Naziv='Croatia' WHERE idDrzava=1");
            System.out.println("Država uspiješno preimenovana!");
        } catch (SQLException e){
            System.err.println("Greška prilikom spajanja!");
            e.printStackTrace();
        }
    }

    private static DataSource createDataSource() {
        SQLServerDataSource dataSource = new SQLServerDataSource();
        dataSource.setServerName("localhost\\SQLEXPRESS");
        dataSource.setDatabaseName("AdventureWorksOBP");
        dataSource.setUser("sa");
        dataSource.setPassword("SQL");
        dataSource.setPortNumber(54555);
        dataSource.setEncrypt(false);
        return dataSource;
    }
}
