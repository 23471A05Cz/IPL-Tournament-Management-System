package test;

import dao.TeamDAO;
import model.Team;

public class TestTeam {

    public static void main(String[] args) {

        Team team = new Team();

        team.setTeamName("RCB");
        team.setCaptain("Virat Kohli");
        team.setHomeCity("Bangalore");

        TeamDAO dao = new TeamDAO();

        boolean result = dao.addTeam(team);

        if(result) {
            System.out.println("Team Added Successfully");
        } else {
            System.out.println("Failed");
        }
    }
}
