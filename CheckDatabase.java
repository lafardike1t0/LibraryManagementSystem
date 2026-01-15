import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class CheckDatabase {
    public static void main(String[] args) {
        String dbPath = "src/main/webapp/WEB-INF/database/library.db";
        String url = "jdbc:sqlite:" + dbPath;
        
        try {
            Class.forName("org.sqlite.JDBC");
            
            try (Connection conn = DriverManager.getConnection(url);
                 Statement stmt = conn.createStatement()) {
                
                System.out.println("=== Database Schema Check ===");
                System.out.println("Database: " + dbPath);
                System.out.println();
                
                // Check books table structure
                System.out.println("BOOKS TABLE COLUMNS:");
                ResultSet rs = stmt.executeQuery("PRAGMA table_info(books)");
                boolean hasCoverImage = false;
                while (rs.next()) {
                    String colName = rs.getString("name");
                    String colType = rs.getString("type");
                    System.out.println("  - " + colName + " (" + colType + ")");
                    if (colName.equals("cover_image")) {
                        hasCoverImage = true;
                    }
                }
                
                System.out.println();
                if (hasCoverImage) {
                    System.out.println("✓ cover_image column EXISTS");
                } else {
                    System.out.println("✗ cover_image column MISSING - Need to add it!");
                }
                
                // Count books
                rs = stmt.executeQuery("SELECT COUNT(*) FROM books");
                rs.next();
                System.out.println("\nTotal books in database: " + rs.getInt(1));
                
            }
        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
