package service;
import model.BowlingStats;
import model.Delivery;
import model.Match;

import java.util.*;

public class IPLService {
    // Number of  matches played by each team per year
    public void matchesPlayedPerYear(List<Match> matches){
        Map<Integer,Integer> matchesPerYear = new HashMap<>();
        for(Match match : matches){
            int season = match.getSeason();
            matchesPerYear.put(season,matchesPerYear.getOrDefault(season,0)+1);
        }
        for(Map.Entry<Integer, Integer> entry : matchesPerYear.entrySet()){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }
    }
// Number matches won per team
    public void matchesWonPerTeam(List<Match> matches){
        Map<String,Integer> matchesTeamWon = new HashMap<>();
        for(Match match : matches){
            if(match.getResult().equals("normal")||!(match.getWinner().isEmpty())){
                String winner = match.getWinner();
                matchesTeamWon.put(match.getWinner(),matchesTeamWon.getOrDefault(winner,0)+1);
            }
        }
        for(Map.Entry<String,Integer> entry : matchesTeamWon.entrySet()){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }
    }
// Number fof Extra runs conceded by team in 2016
    public void exRunsConcTeam2016(List<Delivery> deliveries,List<Match> matches){
        Set<Integer> ids = new HashSet<>();
        Map<String,Integer> bowlingTeam = new HashMap<>();
        for(Match match : matches){
            if(match.getSeason()==2016){
                ids.add(match.getId());
            }
        }
        for(Delivery delivery : deliveries){
            if((delivery.getExtraRuns()==0)&&(ids.contains(delivery.getMatch_id()))){
                String team = delivery.getBowlingTeam();
                bowlingTeam.put(team,bowlingTeam.getOrDefault(team,0)+1);
            }
        }
        for(Map.Entry<String,Integer> entry : bowlingTeam.entrySet()){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }
    }
// Top economical Bowlers in 2015
    public void topEconomicalBowlers2015(List<Match> matches,List<Delivery> deliveries){
        Map<String, BowlingStats> bowlerStats = new HashMap<>();
        Set<Integer> ids = new HashSet<>();
        for(Match match : matches){
            if(match.getSeason()==2015){
                ids.add(match.getId());
            }
        }
        for(Delivery delivery : deliveries){
            if(ids.contains(delivery.getMatch_id())){
                if(bowlerStats.containsKey(delivery.getBowler())){
                    BowlingStats bs = bowlerStats.get(delivery.getBowler());
                    bs.addRuns(delivery.getBatsmanRuns());
                    bs.addBall();
                    bowlerStats.put(delivery.getBowler(),bs);
                }else{
                    BowlingStats bs = new BowlingStats(0,0);
                    bs.addRuns(delivery.getTotalRuns());
                    if(delivery.getWideRuns() == 0 && delivery.getNoballRuns() == 0){
                        bs.addBall();
                    }
                    bowlerStats.put(delivery.getBowler(),bs);
                }
            }
        }
        List<Map.Entry<String,BowlingStats>> list = new ArrayList<>(bowlerStats.entrySet());
        list.sort(Comparator.comparingDouble(entry->entry.getValue().getEconomy()));
        for(Map.Entry<String,BowlingStats> entry : list){
            System.out.println(entry.getKey()+"->"+entry.getValue().getEconomy());
        }
    }

    // Custom scenario 1 : clutch players, players who scored most runs in death overs(16-20)
    public void clutchPlayers(List<Delivery> deliveries){
        Map<String, Integer> deathRuns = new HashMap<>();
        for(Delivery delivery : deliveries){
            int over = delivery.getOver();
            if(over>=16 && over<=20){
                String batsman = delivery.getBatsman();
                int runs = delivery.getBatsmanRuns();
                deathRuns.put(batsman,deathRuns.getOrDefault(batsman,0)+runs);
            }
        }
        List<Map.Entry<String,Integer>> list = new ArrayList<>(deathRuns.entrySet());
        list.sort(Comparator.comparingInt((Map.Entry<String,Integer>entry)->entry.getValue()).reversed());
        for(Map.Entry<String,Integer> entry : list){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }
    }



}
