import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class AddCoverImageColumn {
    public static void main(String[] args) {
        String dbPath = "src/main/webapp/WEB-INF/database/library.db";
        
        // Check if database exists
        File dbFile = new File(dbPath);
        if (!dbFile.exists()) {
            System.err.println("ERROR: Database file not found at: " + dbPath);
            System.err.println("Please make sure the database exists and the path is correct.");
            System.err.println("Absolute path: " + dbFile.getAbsolutePath());
            return;
        }
        
        String url = "jdbc:sqlite:" + dbPath;
        
        try {
            // Load SQLite JDBC driver explicitly
            Class.forName("org.sqlite.JDBC");
            
            try (Connection conn = DriverManager.getConnection(url);
                 Statement stmt = conn.createStatement()) {
                
                // Add the cover_image column
                String sql = "ALTER TABLE books ADD COLUMN cover_image TEXT";
                stmt.executeUpdate(sql);
                
                System.out.println("SUCCESS: Added cover_image column to books table!");
                
            }
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("duplicate column name")) {
                System.out.println("INFO: Column cover_image already exists in books table");
            } else {
                System.err.println("ERROR: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
