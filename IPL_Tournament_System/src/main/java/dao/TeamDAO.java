package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Team;

public class TeamDAO {

    // Add Team
    public boolean addTeam(Team team) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO teams(team_name,captain,home_city) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, team.getTeamName());
            ps.setString(2, team.getCaptain());
            ps.setString(3, team.getHomeCity());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                status = true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // View Teams
    public ArrayList<Team> getAllTeams() {

        ArrayList<Team> teamList = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM teams";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Team team = new Team();

                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name"));
                team.setCaptain(rs.getString("captain"));
                team.setHomeCity(rs.getString("home_city"));

                teamList.add(team);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return teamList;
    }
}
