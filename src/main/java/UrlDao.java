import java.sql.*;

public class UrlDao {
    private Connection conn;

    public UrlDao(Connection conn) {
        this.conn = conn;
    }

    public long saveUrl(String longUrl) {
        try (PreparedStatement pStmt = conn.prepareStatement("INSERT INTO urls (LongLink) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            pStmt.setString(1, longUrl);
            pStmt.executeUpdate();
            try (ResultSet rs = pStmt.getGeneratedKeys()) {
                if(rs.next()) {
                    return rs.getLong(1);
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return -1;
    }

    public String getLongUrl(long id ) {
        try(PreparedStatement pStmt = conn.prepareStatement("SELECT LongLink FROM urls WHERE id = ?")) {

            pStmt.setLong(1, id);

            try(ResultSet rs = pStmt.executeQuery()) {
                if(rs.next()){
                    return rs.getString("LongLink");
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
