import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class JDBCDemo {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        DataSource dataSource = createDataSource();
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("Spojeni na bazu podataka!");
            ArrayList<String> drzave = new ArrayList<String>();
            drzave.add("Tajikistan");
            drzave.add("Turkmenistan");
            drzave.add("Estonia");
            drzave.add("Algeria");
            drzave.add("Mexico");
            drzave.add("Japan");
            drzave.add("China");
            drzave.add("Canada");
            drzave.add("USA");
            drzave.add("Senegal");

            String insertSql = "INSERT INTO Drzava (Naziv) VALUES (?)";
            PreparedStatement stmt = connection.prepareStatement(insertSql);
            for (String drzava : drzave) {
                stmt.setString(1, drzava);
                stmt.executeUpdate();
                System.out.println("Dodana drzava: "+drzava);
            }
            CallableStatement cs = connection.prepareCall("{CALL ObrisiDrzave(?)}");
            cs.setInt(1,8);
            cs.execute();
            System.out.println("Sve države s ID>=8 su obrisane!");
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
    private static void dodavanjeDrzave(Connection connection) throws SQLException {
        System.out.print("Upišite ime države koju želite dodati: ");
        String drzava = scanner.nextLine();
        String sql = "INSERT INTO Drzava (Naziv) VALUES (?)";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, drzava);
        int rowsAffected = stmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Država dodana!");
        }
    }
    private static void izmjenaDrzave(Connection connection) throws SQLException {
        System.out.print("Unesite ID države:");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id <= 3){
            System.out.println("Ne smijete mijenjanti postojeće podatke!");
            return;
        }
        System.out.println("Unesite novi naziv države: ");
        String naziv = scanner.nextLine();
        String sql = "UPDATE Drzava SET Naziv = ? WHERE idDrzava = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, naziv);
        stmt.setInt(2, id);
        int rowsAffected = stmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Naziv države promijenjen!");
        }
        else{
            System.out.println("Država nije pronađena.");
        }
    }
    private static void brisanjeDrzave(Connection connection) throws SQLException {
        System.out.print("Unesite ID države:");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id <= 3){
            System.out.println("Ne smijete mijenjanti postojeće podatke!");
            return;
        }
        String sql = "DELETE FROM Drzava WHERE idDrzava = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);
        int rowsAffected = stmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Država uspiješno izbrisana!");
        }
        else{
            System.out.println("Država nije pronađena.");
        }
    }
    private static void prikazDrzava (Connection connection) throws SQLException {
        String sql = "SELECT * FROM Drzava";
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            String naziv = rs.getString("Naziv");
            System.out.println (naziv);
        }
    }
}
