import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FixDeployedDatabase {
    public static void main(String[] args) {
        // This is the database that Tomcat actually uses
        String dbPath = "target/LibraryManagementSystem/WEB-INF/database/library.db";
        String url = "jdbc:sqlite:" + dbPath;
        
        try {
            Class.forName("org.sqlite.JDBC");
            
            System.out.println("=== Fixing Deployed Database ===");
            System.out.println("Database: " + dbPath);
            System.out.println();
            
            try (Connection conn = DriverManager.getConnection(url);
                 Statement stmt = conn.createStatement()) {
                
                // First, check current schema
                System.out.println("Current schema:");
                ResultSet rs = stmt.executeQuery("PRAGMA table_info(books)");
                boolean hasCoverImage = false;
                while (rs.next()) {
                    String colName = rs.getString("name");
                    System.out.println("  - " + colName);
                    if (colName.equals("cover_image")) {
                        hasCoverImage = true;
                    }
                }
                
                System.out.println();
                
                if (!hasCoverImage) {
                    // Add the column
                    System.out.println("Adding cover_image column...");
                    stmt.executeUpdate("ALTER TABLE books ADD COLUMN cover_image TEXT");
                    System.out.println("✓ Successfully added cover_image column!");
                } else {
                    System.out.println("✓ cover_image column already exists");
                }
                
                System.out.println();
                System.out.println("=== Database Fixed! ===");
                System.out.println("You can now:");
                System.out.println("1. Restart Tomcat");
                System.out.println("2. Try adding a book with a cover image URL");
                
            }
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("duplicate column")) {
                System.out.println("✓ Column already exists - database is ready!");
            } else {
                System.err.println("ERROR: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
