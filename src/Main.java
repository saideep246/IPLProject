import model.Delivery;

import model.Match;

import service.IPLService;
import util.CSVReader;

import java.io.IOException;

import java.util.ArrayList;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {
        List<Match> matches = new ArrayList<>();
        List<Delivery> deliveries = new ArrayList<>();
        try {
             matches = CSVReader.readMatches("resources/matches.csv");
             deliveries = CSVReader.readDeliveries("resources/deliveries.csv");
        } catch (IOException e) {
            System.out.println("Unable to read CSV file.");
        }
        IPLService service = new IPLService();
       // service.matchesPlayedPerYear(matches);
        //service.matchesWonPerTeam(matches);
       // service.topEconomicalBowlers2015(matches,deliveries);
        //service.exRunsConcTeam2016(deliveries,matches);
       // service.clutchPlayers(deliveries);

    }
}