package knightapp.db;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import knightapp.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AmmunitionDAO {
    private static final Logger logger = LoggerFactory.getLogger(AmmunitionDAO.class);

    public void save(Ammunition item, int knightId) {
        String sql = "INSERT INTO ammunition (item_type, name, weight, cost, material, stat_value, knight_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, item.getClass().getSimpleName());
            pstmt.setString(2, item.getName());
            pstmt.setDouble(3, item.getWeight());
            pstmt.setDouble(4, item.getCost());
            pstmt.setString(5, item.getMaterial());

            if (item instanceof Weapon) {
                pstmt.setInt(6, ((Weapon) item).getAttackDamage());
            } else if (item instanceof Armor) {
                pstmt.setInt(6, ((Armor) item).getDefenseLevel());
            }

            pstmt.setInt(7, knightId);
            pstmt.executeUpdate();

            logger.info("Saved item to DB: {}", item.getName());

        } catch (SQLException e) {
            logger.error("Error saving ammunition to database", e);
        }
    }

    public List<Ammunition> loadAllForKnight(int knightId) {
        List<Ammunition> items = new ArrayList<>();
        String sql = "SELECT * FROM ammunition WHERE knight_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, knightId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String type = rs.getString("item_type");
                String name = rs.getString("name");
                double weight = rs.getDouble("weight");
                double cost = rs.getDouble("cost");
                String material = rs.getString("material");
                int stat = rs.getInt("stat_value");

                switch (type) {
                    case "Sword":
                        items.add(new Sword(name, weight, cost, material, stat));
                        break;
                    case "Helmet":
                        items.add(new Helmet(name, weight, cost, material, stat));
                        break;
                    case "Shield":
                        items.add(new Shield(name, weight, cost, material, stat));
                        break;
                    case "Cuirass":
                        items.add(new Cuirass(name, weight, cost, material, stat));
                        break;
                    case "Bow":
                        items.add(new Bow(name, weight, cost, material, stat));
                        break;
                    case "Boots":
                        items.add(new Boots(name, weight, cost, material, stat));
                        break;
                }
            }
            logger.info("Loaded {} items from DB", items.size());

        } catch (SQLException e) {
            logger.error("Error loading ammunition from database", e);
        }
        return items;
    }

    public void clearAllForKnight(int knightId) {
        String sql = "DELETE FROM ammunition WHERE knight_id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) return;

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, knightId);
                pstmt.executeUpdate();
                logger.info("DB cleared for knight ID: {}", knightId);
            }
        } catch (SQLException e) {
            logger.error("Error occured while DB cleaning", e);
        }
    }
}