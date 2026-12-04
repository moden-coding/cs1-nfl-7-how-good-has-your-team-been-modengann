import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * ============================================================
 *  CS1-NFL-7: Capstone: How Good Has Your Team Been?
 * ============================================================
 *  Same team, six questions, each one bigger than the last.
 *
 *  Pick one team and put its name in myTeam at the top of main.
 *  Every method looks at that team from a bigger angle: its whole
 *  win percentage, decade by decade, its best season, its longest
 *  hot streak, how it does against its rivals, and finally where
 *  it ranks against the whole league.
 *
 *  ------------------------------------------------------------
 *  Data file 1: games-capstone.csv
 *  ------------------------------------------------------------
 *  Every NFL regular-season game from 1999 through 2025, one game
 *  per line (6,967 games), in order from oldest to newest.
 *
 *  index:  0       1     2         3           4         5
 *          season, week, awayTeam, awayPoints, homeTeam, homePoints
 *
 *  Example line:
 *      1999,1,Ravens,10,Rams,27
 *  In week 1 of 1999, the Ravens played at the Rams.
 *  The Ravens scored 10 and the Rams scored 27.
 *
 *  This file HAS a header row, AND blank lines scattered through
 *  it, including at the end.
 *
 *  ------------------------------------------------------------
 *  Data file 2: teams.csv
 *  ------------------------------------------------------------
 *  All 32 teams, one per line.
 *
 *  index:  0         1     2           3
 *          nickname, city, conference, division
 *
 *  Example line:
 *      Bills,Buffalo,AFC,East
 *  The Buffalo Bills play in the East division of the AFC.
 *
 *  This file HAS a header row.
 *
 *  ------------------------------------------------------------
 *  Hint for the whole assignment: almost every method needs to
 *  know whether your team won, lost or tied a game. Think about
 *  writing a small helper method of your own, like
 *
 *      public static String result(String line, String team)
 *
 *  that returns "W", "L" or "T", or "" if the team didn't play
 *  in that game.
 *
 *  Instructions for each method are in the comment right above it.
 *  Check your work: open the Testing panel (beaker icon on the left)
 *  and click the run button, or click the green arrow next to AppTest.
 *  Each test shows a green check or a red X.
 * ============================================================
 */
public class App {

    public static void main(String[] args) {
        String myTeam = "Patriots";

        ArrayList<String> games = readLines("games-capstone.csv");
        ArrayList<String> teams = readLines("teams.csv");
        System.out.println(games.size()); // expected: 6967
        System.out.println(teams.size()); // expected: 32

        // The expected values below are for the Bills.
        // If you change myTeam, your numbers will be different.
        System.out.println(winPercentage(games, myTeam)); // expected: 0.5068807339449541
        System.out.println(winsInSeasons(games, myTeam, 2000, 2009)); // expected: 66
        System.out.println(winsInSeasons(games, myTeam, 2010, 2019)); // expected: 71
        System.out.println(winsInSeasons(games, myTeam, 2020, 2025)); // expected: 73
        System.out.println(bestSeasonRecord(games, myTeam)); // expected: 2020: 13-3-0
        System.out.println(longestWinStreak(games, myTeam)); // expected: 8
        System.out.println(recordVsDivision(games, teams, myTeam)); // expected: 78-84-0
        System.out.println(rank(games, teams, myTeam)); // expected: 14
    }

    /*
     * ------------------------------------------------------------
     * 0. readLines
     * ------------------------------------------------------------
     * Warm-up. Read the file and return an ArrayList of its lines,
     * leaving out the header row AND any blank lines. It should
     * work for both data files.
     *
     * readLines("games-capstone.csv").size() returns 6967
     * readLines("teams.csv").size() returns 32
     */
    public static ArrayList<String> readLines(String fileName) {
        ArrayList<String> file = new ArrayList<>();

        try {
            Scanner scanner = new Scanner(Paths.get(fileName));
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!line.isEmpty()) {
                    file.add(line);
                }
            }

        } catch (Exception e) {
            System.out.println("file reading problem.");
        }

        // Your code here
        return file;
    }

    /*
     * ------------------------------------------------------------
     * 1. winPercentage
     * ------------------------------------------------------------
     * Return the fraction of its games this team has won since 1999:
     * wins divided by games played. A tie counts as a game played,
     * but not as a win.
     *
     * winPercentage(games, "Patriots") returns about 0.668
     *
     * That's 292 wins in 437 games.
     *
     * Careful: 292 / 437 in Java is 0 if both are ints.
     *
     * Order: season, week, awayTeam, awayPoints, homeTeam, homePoints
     */
    public static double winPercentage(ArrayList<String> games, String team) {
        // Your code here
        int wins = 0;
        int totalGames = 0;

        for (String game : games) {
            if (game.contains(team)) {
                totalGames++;
                String[] parts = game.split(",");
                String homeTeam = parts[4];
                int homePoints = Integer.valueOf(parts[5]);
                String awayTeam = parts[2];
                int awayPoints = Integer.valueOf(parts[3]);

                if (team.equals(homeTeam) && homePoints > awayPoints) {
                    wins++;
                } else if (team.equals(awayTeam) && homePoints < awayPoints) {
                    wins++;
                }
            }
        }
        return 1.0 * wins / totalGames;
    }

    /*
     * ------------------------------------------------------------
     * 2. winsInSeasons
     * ------------------------------------------------------------
     * Return how many games this team won from startYear through
     * endYear. Include both of those years.
     *
     * winsInSeasons(games, "Patriots", 2000, 2009) returns 112
     *
     * main uses this to compare your team's 2000s, 2010s and 2020s.
     *
     * Order: season, week, awayTeam, awayPoints, homeTeam, homePoints
     */
    public static int winsInSeasons(ArrayList<String> games, String team, int startYear, int endYear) {
        // Your code here
        // Your code here
        int wins = 0;

        for (String game : games) {
            if (game.contains(team)) {

                String[] parts = game.split(",");
                String homeTeam = parts[4];
                int homePoints = Integer.valueOf(parts[5]);
                String awayTeam = parts[2];
                int awayPoints = Integer.valueOf(parts[3]);
                int season = Integer.valueOf(parts[0]);
                if (season < startYear || season > endYear)
                    continue;
                if (team.equals(homeTeam) && homePoints > awayPoints) {
                    wins++;
                } else if (team.equals(awayTeam) && homePoints < awayPoints) {
                    wins++;
                }
            }
        }
        return wins;
    }

    /*
     * ------------------------------------------------------------
     * 3. bestSeasonRecord
     * ------------------------------------------------------------
     * Find the season when this team won the most games (if seasons
     * tie, use the earliest one). Return that year and the team's
     * record that year, in this exact format:
     *
     * bestSeasonRecord(games, "Patriots") returns "2007: 16-0-0"
     *
     * The record is wins-losses-ties.
     *
     * Hint: the seasons go from 1999 to 2025.
     *
     * Order: season, week, awayTeam, awayPoints, homeTeam, homePoints
     */
    public static String bestSeasonRecord(ArrayList<String> games, String team) {
        // Your code here

        ArrayList<String> teamGames = new ArrayList<>();
        for (String game : games) {
            if (game.contains(team)) {
                teamGames.add(game);
            }
        }

        int mostWins = 0;
        int bestSeason = 1999;
        int leastLosses = 0;
        int leastTies = 0;
        int seasonWins = 0;
        int currentSeason = 1999;
        int seasonTies = 0;
        int seasonLosses = 0;

        for (String game : teamGames) {
            String[] parts = game.split(",");
            String homeTeam = parts[4];
            int homePoints = Integer.valueOf(parts[5]);
            String awayTeam = parts[2];
            int awayPoints = Integer.valueOf(parts[3]);
            int season = Integer.valueOf(parts[0]);

            if (season != currentSeason) {
                if (currentSeason == 2007) {
                    System.out.println();
                }
                if (seasonWins > mostWins) {
                    mostWins = seasonWins;
                    bestSeason = currentSeason;
                    leastLosses = seasonLosses;
                    leastTies = seasonTies;
                }

                currentSeason = season;
                seasonWins = 0;
                seasonLosses = 0;
                seasonTies = 0;

            }
            if (team.equals(homeTeam)) {
                if (homePoints > awayPoints) {
                    seasonWins++;
                } else if (homePoints < awayPoints) {
                    seasonLosses++;
                } else {
                    seasonTies++;
                }

            } else if (team.equals(awayTeam)) {
                if (homePoints < awayPoints) {
                    seasonWins++;
                } else if (homePoints > awayPoints) {
                    seasonLosses++;
                } else {
                    seasonTies++;
                }
            }

        }

        return "" + bestSeason + ": " + mostWins + "-" + leastLosses + "-" + leastTies;

    }

    /*
     * ------------------------------------------------------------
     * 4. longestWinStreak
     * ------------------------------------------------------------
     * Return the most games in a row this team has won. A streak
     * can carry over from one season into the next. A loss or a
     * tie ends the streak.
     *
     * longestWinStreak(games, "Patriots") returns 21
     *
     * The games file is in order from oldest to newest, and it only
     * has regular-season games, so playoff games don't count.
     *
     * Order: season, week, awayTeam, awayPoints, homeTeam, homePoints
     */
    public static int longestWinStreak(ArrayList<String> games, String team) {
        // Your code here
        int longestStreak = 0;
        int currentStreak = 0;
        ArrayList<String> teamGames = new ArrayList<>();
        for (String game : games) {
            if (game.contains(team)) {
                teamGames.add(game);
            }
        }
        for (String game : teamGames) {
            boolean won = false;
            String[] parts = game.split(",");
            String homeTeam = parts[4];
            int homePoints = Integer.valueOf(parts[5]);
            String awayTeam = parts[2];
            int awayPoints = Integer.valueOf(parts[3]);
            int season = Integer.valueOf(parts[0]);
            if ((team.equals(homeTeam) && homePoints > awayPoints)
                    || (team.equals(awayTeam) && homePoints < awayPoints)) {
                won = true;
            }
            if (won) {
                currentStreak++;
                if (currentStreak > longestStreak) {
                    longestStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
            }

        }

        return longestStreak;
    }

    /*
     * ------------------------------------------------------------
     * 5. recordVsDivision
     * ------------------------------------------------------------
     * Every team has 3 rivals: the other teams in its division.
     * Return this team's record against those 3 teams, added
     * together, as "W-L-T".
     *
     * recordVsDivision(games, teams, "Patriots") returns "109-53-0"
     *
     * Use teams to find your team's conference and division, then
     * the other teams that share both. (A few teams switched
     * divisions in 2002. Just use the divisions in teams.csv for
     * every year.)
     *
     * Careful: there's an "East" division in both the AFC and the NFC.
     *
     * Order (games): season, week, awayTeam, awayPoints, homeTeam, homePoints
     * Order (teams): nickname, city, conference, division
     */
    public static String recordVsDivision(ArrayList<String> games, ArrayList<String> teams, String team) {
        // Your code here
        ArrayList<String> rivals = new ArrayList<>();
        String conference = "";
        String division = "";
        int wins = 0;
        int losses = 0;
        int ties = 0;
        for (String currentTeam : teams) {
            if (currentTeam.contains(team)) {
                String[] parts = currentTeam.split(",");
                conference = parts[2];
                division = parts[3];
            }
        }

        for (String currentTeam : teams) {
            String[] parts = currentTeam.split(",");
            if (parts[2].equals(conference) && parts[3].equals(division) && !parts[0].equals(team)) {
                rivals.add(parts[0]);
            }
        }


        ArrayList<String> teamGames = new ArrayList<>();
        for (String game : games) {
            if (game.contains(team)) {
                teamGames.add(game);
            }
        }

        for (String game : teamGames) {
            for (String rival : rivals) {
                if (game.contains(rival)) {
                    
                    String[] parts = game.split(",");
                    String homeTeam = parts[4];
                    int homePoints = Integer.valueOf(parts[5]);
                    String awayTeam = parts[2];
                    int awayPoints = Integer.valueOf(parts[3]);
                    int season = Integer.valueOf(parts[0]);

                    if (team.equals(homeTeam)) {
                        if (homePoints > awayPoints) {
                            wins++;
                        } else if (homePoints < awayPoints) {
                            losses++;
                        } else {
                            ties++;
                        }

                    } else if (team.equals(awayTeam)) {
                        if (homePoints < awayPoints) {
                            wins++;
                        } else if (homePoints > awayPoints) {
                            losses++;
                        } else {
                            ties++;
                        }
                    }

                }
            }
        }

        return "" + wins + "-" + losses + "-" + ties;
    }

    /*
     * ------------------------------------------------------------
     * 6. rank
     * ------------------------------------------------------------
     * Where does this team's win percentage rank among all 32
     * teams? Return 1 for the best, 32 for the worst.
     *
     * rank(games, teams, "Patriots") returns 1
     *
     * Hint: you already wrote a method that finds one team's win
     * percentage. teams has the names of all 32 teams.
     *
     * Order (teams): nickname, city, conference, division
     */
    public static int rank(ArrayList<String> games, ArrayList<String> teams, String team) {
        // Your code here
        ArrayList<String> allTeams = new ArrayList<>();

        for(String t : teams){
            String[] parts = t.split(",");
            allTeams.add(parts[0]);
        }

        ArrayList<Double> allTeamsPercent = new ArrayList<>();
        for(String t : allTeams){
            double winPercent = winPercentage(games, t);
            allTeamsPercent.add(winPercent);
        }

        int indexOfTeam = allTeams.indexOf(team);
        double teamWinPct = allTeamsPercent.get(indexOfTeam);

        int position = 1;
        for(Double pct : allTeamsPercent){
            if(pct > teamWinPct){
                position++;
            }
        }

        return position;



    }
}
