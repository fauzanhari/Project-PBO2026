import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO {

    public void saveMatch(Game game) {
        String sqlMatch = "INSERT INTO matches (bot_count, played_at) VALUES (?, NOW())";
        String sqlPemain = "INSERT INTO match_players (match_id, user_id, player_name, score, is_winner) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement psMatch = conn.prepareStatement(sqlMatch, Statement.RETURN_GENERATED_KEYS);
            psMatch.setInt(1, game.getPlayers().size() - 1);
            psMatch.executeUpdate();
            ResultSet keys = psMatch.getGeneratedKeys();
            keys.next();
            int matchId = keys.getInt(1);

            int skorPemenang = game.calculateScore();
            PreparedStatement psPemain = conn.prepareStatement(sqlPemain);
            for (Player p : game.getPlayers()) {
                psPemain.setInt(1, matchId);
                if (p instanceof HumanPlayer && ((HumanPlayer) p).getUserId() != null) {
                    psPemain.setInt(2, ((HumanPlayer) p).getUserId());
                } else {
                    psPemain.setNull(2, Types.INTEGER);
                }
                psPemain.setString(3, p.getName());
                boolean menang = (p == game.getWinner());
                psPemain.setInt(4, menang ? skorPemenang : 0);
                psPemain.setBoolean(5, menang);
                psPemain.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Object[]> getLeaderboard() {
        String sql = "SELECT u.username, SUM(mp.is_winner) AS menang, SUM(mp.score) AS total_skor "
                + "FROM match_players mp JOIN users u ON mp.user_id = u.id "
                + "GROUP BY u.id, u.username ORDER BY total_skor DESC";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                hasil.add(new Object[]{rs.getString("username"), rs.getInt("menang"), rs.getInt("total_skor")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<Object[]> getHistory(int userId) {
        String sql = "SELECT m.played_at, m.bot_count, mp.score, mp.is_winner "
                + "FROM match_players mp JOIN matches m ON mp.match_id = m.id "
                + "WHERE mp.user_id = ? ORDER BY m.played_at DESC";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String status = rs.getBoolean("is_winner") ? "Menang" : "Kalah";
                hasil.add(new Object[]{rs.getTimestamp("played_at"), rs.getInt("bot_count"), rs.getInt("score"), status});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }
}
