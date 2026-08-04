package util;
import model.Match;
import model.Delivery;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {
    public static List<Match> readMatches(String filePath) throws IOException {
        List<Match> matches = new ArrayList<>();
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {
            String line;
            reader.readLine();
            while((line=reader.readLine())!=null){
                String[] columns = line.split(",",-1);
                if (columns[0].isEmpty()) {
                    continue;
                }
                Match match = new Match(
                        Integer.parseInt(columns[0]),  // id
                        Integer.parseInt(columns[1]),  // season
                        columns[2],                    // city
                        columns[3],                    // date
                        columns[4],                    // team1
                        columns[5],                    // team2
                        columns[6],                    // tossWinner
                        columns[7],                    // tossDecision
                        columns[8],                    // result
                        Integer.parseInt(columns[9]),  // dlApplied
                        columns[10],                   // winner
                        Integer.parseInt(columns[11]), // winByRuns
                        Integer.parseInt(columns[12]), // winByWickets
                        columns[13],                   // playerOfMatch
                        columns[14],                   // venue
                        columns[15],                   // umpire1
                        columns[16],                   // umpire2
                        columns[17]                    // umpire3
                );
                matches.add(match);
            }
        }
        return matches;
    }

    public static List<Delivery> readDeliveries(String filePath) throws IOException {
        List<Delivery> deliveries = new ArrayList<>();
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {
            String line;
            reader.readLine();
            while((line=reader.readLine())!=null){
                String[] columns = line.split(",", -1);

                if (columns[0].isEmpty()) {
                    continue;
                }
                Delivery delivery = new Delivery(
                        Integer.parseInt(columns[0]),  // matchId
                        Integer.parseInt(columns[1]),  // inning
                        columns[2],                    // battingTeam
                        columns[3],                    // bowlingTeam
                        Integer.parseInt(columns[4]),  // over
                        Integer.parseInt(columns[5]),  // ball
                        columns[6],                    // batsman
                        columns[7],                    // nonStriker
                        columns[8],                    // bowler
                        Integer.parseInt(columns[9]),  // isSuperOver
                        Integer.parseInt(columns[10]), // wideRuns
                        Integer.parseInt(columns[11]), // byeRuns
                        Integer.parseInt(columns[12]), // legbyeRuns
                        Integer.parseInt(columns[13]), // noballRuns
                        Integer.parseInt(columns[14]), // penaltyRuns
                        Integer.parseInt(columns[15]), // batsmanRuns
                        Integer.parseInt(columns[16]), // extraRuns
                        Integer.parseInt(columns[17]), // totalRuns
                        columns[18],                   // playerDismissed
                        columns[19],                   // dismissalKind
                        columns[20]                    // fielder
                );

                deliveries.add(delivery);
            }
        }
        return deliveries;
    }
}
