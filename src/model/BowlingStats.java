package model;

public class BowlingStats {
    private int runs;
    private int balls;
    public BowlingStats(int runs, int balls) {
        this.runs = runs;
        this.balls = balls;
    }
    public int getRuns() {
        return runs;
    }
    public int getBalls() {
        return balls;
    }
    public void addRuns(int Runs){
        runs+=Runs;
    }
    public void addBall(){
        balls++;
    }
    public double getEconomy(){
        double overs = balls/6.0;
        return runs/overs;
    }

}
