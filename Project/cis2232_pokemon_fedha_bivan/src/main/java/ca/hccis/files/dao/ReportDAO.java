package ca.hccis.files.dao;

import ca.hccis.files.entity.PokemonCard;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/pokemon_db";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "";

    public List<PokemonCard> getCardsByType(String type){

        List<PokemonCard> cards =
                new ArrayList<>();

        String sql =
                "SELECT * FROM pokemon_cards " +
                        "WHERE card_type = ?";

        try{

            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD);

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1,type);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()){

                PokemonCard card =
                        new PokemonCard();

                card.setId(
                        rs.getInt("id"));

                card.setCardName(
                        rs.getString("card_name"));

                card.setCardType(
                        rs.getString("card_type"));

                card.setCardHitPoints(
                        rs.getInt("card_hit_points"));

                card.setCardAttackName(
                        rs.getString("card_attack_name"));

                card.setCardAttackDamage(
                        rs.getInt("card_attack_damage"));

                cards.add(card);
            }

            conn.close();

        }catch(Exception ex){
            ex.printStackTrace();
        }

        return cards;
    }
}