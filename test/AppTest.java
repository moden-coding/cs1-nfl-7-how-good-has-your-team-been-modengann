import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;

/*
 * Tests for CS1-NFL-7: Capstone
 *
 * HOW TO RUN: open the Testing panel (beaker icon on the left) and
 * click the run button, or click the green arrow next to AppTest.
 * Each test shows a green check or a red X.
 *
 * These tests check four teams: Patriots, Bills, Browns and Chiefs,
 * no matter which team you picked for myTeam.
 *
 * Method 0 (readLines) is tested on its own. Methods 1-6 get lists
 * loaded by this file, so they can pass even if your readLines
 * isn't working yet.
 *
 * Every test stops after 5 seconds, so an infinite loop shows up
 * as a failed test instead of freezing.
 *
 * Please don't edit this file.
 */
@Timeout(value = 5, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
public class AppTest {

    static ArrayList<String> gamesList = null;
    static ArrayList<String> teamsList = null;

    static ArrayList<String> games() {
        if (gamesList == null) {
            gamesList = load("games-capstone.csv");
        }
        return gamesList;
    }

    static ArrayList<String> teams() {
        if (teamsList == null) {
            teamsList = load("teams.csv");
        }
        return teamsList;
    }

    // Loads a data file for testing methods 1-6 (skips header and blank lines).
    static ArrayList<String> load(String fileName) {
        ArrayList<String> lines = new ArrayList<>();
        boolean firstLine = true;
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (firstLine) {
                    firstLine = false;
                } else if (!line.isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (Exception e) {
            System.out.println("Tests could not read " + fileName + ": " + e.getMessage());
        }
        return lines;
    }

    @Nested
    @Order(1)
    @DisplayName("0. readLines")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class readLines {

        @Test
        @Order(1)
        @DisplayName("readLines(\"games-capstone.csv\").size() is 6967")
        void test1() {
            assertEquals(6967, App.readLines("games-capstone.csv").size(), "readLines(\"games-capstone.csv\").size() should be 6967");
        }

        @Test
        @Order(2)
        @DisplayName("readLines(\"teams.csv\").size() is 32")
        void test2() {
            assertEquals(32, App.readLines("teams.csv").size(), "readLines(\"teams.csv\").size() should be 32");
        }
    }

    @Nested
    @Order(2)
    @DisplayName("1. winPercentage")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class winPercentage {

        @Test
        @Order(1)
        @DisplayName("winPercentage(games, \"Patriots\") returns about 0.668")
        void test1() {
            assertEquals(292.0 / 437, App.winPercentage(games(), "Patriots"), 0.001, "winPercentage(games, \"Patriots\") should be about 0.668");
        }

        @Test
        @Order(2)
        @DisplayName("winPercentage(games, \"Bills\") returns about 0.507")
        void test2() {
            assertEquals(221.0 / 436, App.winPercentage(games(), "Bills"), 0.001, "winPercentage(games, \"Bills\") should be about 0.507");
        }

        @Test
        @Order(3)
        @DisplayName("winPercentage(games, \"Browns\") returns about 0.334")
        void test3() {
            assertEquals(146.0 / 437, App.winPercentage(games(), "Browns"), 0.001, "winPercentage(games, \"Browns\") should be about 0.334");
        }

        @Test
        @Order(4)
        @DisplayName("winPercentage(games, \"Chiefs\") returns about 0.565")
        void test4() {
            assertEquals(247.0 / 437, App.winPercentage(games(), "Chiefs"), 0.001, "winPercentage(games, \"Chiefs\") should be about 0.565");
        }
    }

    @Nested
    @Order(3)
    @DisplayName("2. winsInSeasons")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class winsInSeasons {

        @Test
        @Order(1)
        @DisplayName("winsInSeasons(games, \"Patriots\", 2000, 2009) returns 112")
        void test1() {
            assertEquals(112, App.winsInSeasons(games(), "Patriots", 2000, 2009), "winsInSeasons(games, \"Patriots\", 2000, 2009) should be 112");
        }

        @Test
        @Order(2)
        @DisplayName("winsInSeasons(games, \"Patriots\", 2010, 2019) returns 125")
        void test2() {
            assertEquals(125, App.winsInSeasons(games(), "Patriots", 2010, 2019), "winsInSeasons(games, \"Patriots\", 2010, 2019) should be 125");
        }

        @Test
        @Order(3)
        @DisplayName("winsInSeasons(games, \"Patriots\", 2020, 2025) returns 47")
        void test3() {
            assertEquals(47, App.winsInSeasons(games(), "Patriots", 2020, 2025), "winsInSeasons(games, \"Patriots\", 2020, 2025) should be 47");
        }

        @Test
        @Order(4)
        @DisplayName("winsInSeasons(games, \"Bills\", 2000, 2009) returns 66")
        void test4() {
            assertEquals(66, App.winsInSeasons(games(), "Bills", 2000, 2009), "winsInSeasons(games, \"Bills\", 2000, 2009) should be 66");
        }

        @Test
        @Order(5)
        @DisplayName("winsInSeasons(games, \"Bills\", 2010, 2019) returns 71")
        void test5() {
            assertEquals(71, App.winsInSeasons(games(), "Bills", 2010, 2019), "winsInSeasons(games, \"Bills\", 2010, 2019) should be 71");
        }

        @Test
        @Order(6)
        @DisplayName("winsInSeasons(games, \"Bills\", 2020, 2025) returns 73")
        void test6() {
            assertEquals(73, App.winsInSeasons(games(), "Bills", 2020, 2025), "winsInSeasons(games, \"Bills\", 2020, 2025) should be 73");
        }

        @Test
        @Order(7)
        @DisplayName("winsInSeasons(games, \"Browns\", 2000, 2009) returns 57")
        void test7() {
            assertEquals(57, App.winsInSeasons(games(), "Browns", 2000, 2009), "winsInSeasons(games, \"Browns\", 2000, 2009) should be 57");
        }

        @Test
        @Order(8)
        @DisplayName("winsInSeasons(games, \"Browns\", 2010, 2019) returns 42")
        void test8() {
            assertEquals(42, App.winsInSeasons(games(), "Browns", 2010, 2019), "winsInSeasons(games, \"Browns\", 2010, 2019) should be 42");
        }

        @Test
        @Order(9)
        @DisplayName("winsInSeasons(games, \"Browns\", 2020, 2025) returns 45")
        void test9() {
            assertEquals(45, App.winsInSeasons(games(), "Browns", 2020, 2025), "winsInSeasons(games, \"Browns\", 2020, 2025) should be 45");
        }

        @Test
        @Order(10)
        @DisplayName("winsInSeasons(games, \"Chiefs\", 2000, 2009) returns 70")
        void test10() {
            assertEquals(70, App.winsInSeasons(games(), "Chiefs", 2000, 2009), "winsInSeasons(games, \"Chiefs\", 2000, 2009) should be 70");
        }

        @Test
        @Order(11)
        @DisplayName("winsInSeasons(games, \"Chiefs\", 2010, 2019) returns 96")
        void test11() {
            assertEquals(96, App.winsInSeasons(games(), "Chiefs", 2010, 2019), "winsInSeasons(games, \"Chiefs\", 2010, 2019) should be 96");
        }

        @Test
        @Order(12)
        @DisplayName("winsInSeasons(games, \"Chiefs\", 2020, 2025) returns 72")
        void test12() {
            assertEquals(72, App.winsInSeasons(games(), "Chiefs", 2020, 2025), "winsInSeasons(games, \"Chiefs\", 2020, 2025) should be 72");
        }
    }

    @Nested
    @Order(4)
    @DisplayName("3. bestSeasonRecord")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class bestSeasonRecord {

        @Test
        @Order(1)
        @DisplayName("bestSeasonRecord(games, \"Patriots\") returns \"2007: 16-0-0\"")
        void test1() {
            assertEquals("2007: 16-0-0", App.bestSeasonRecord(games(), "Patriots"), "bestSeasonRecord(games, \"Patriots\") should be \"2007: 16-0-0\"");
        }

        @Test
        @Order(2)
        @DisplayName("bestSeasonRecord(games, \"Bills\") returns \"2020: 13-3-0\"")
        void test2() {
            assertEquals("2020: 13-3-0", App.bestSeasonRecord(games(), "Bills"), "bestSeasonRecord(games, \"Bills\") should be \"2020: 13-3-0\"");
        }

        @Test
        @Order(3)
        @DisplayName("bestSeasonRecord(games, \"Browns\") returns \"2020: 11-5-0\"")
        void test3() {
            assertEquals("2020: 11-5-0", App.bestSeasonRecord(games(), "Browns"), "bestSeasonRecord(games, \"Browns\") should be \"2020: 11-5-0\"");
        }

        @Test
        @Order(4)
        @DisplayName("bestSeasonRecord(games, \"Chiefs\") returns \"2024: 15-2-0\"")
        void test4() {
            assertEquals("2024: 15-2-0", App.bestSeasonRecord(games(), "Chiefs"), "bestSeasonRecord(games, \"Chiefs\") should be \"2024: 15-2-0\"");
        }
    }

    @Nested
    @Order(5)
    @DisplayName("4. longestWinStreak")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class longestWinStreak {

        @Test
        @Order(1)
        @DisplayName("longestWinStreak(games, \"Patriots\") returns 21")
        void test1() {
            assertEquals(21, App.longestWinStreak(games(), "Patriots"), "longestWinStreak(games, \"Patriots\") should be 21");
        }

        @Test
        @Order(2)
        @DisplayName("longestWinStreak(games, \"Bills\") returns 8")
        void test2() {
            assertEquals(8, App.longestWinStreak(games(), "Bills"), "longestWinStreak(games, \"Bills\") should be 8");
        }

        @Test
        @Order(3)
        @DisplayName("longestWinStreak(games, \"Browns\") returns 4")
        void test3() {
            assertEquals(4, App.longestWinStreak(games(), "Browns"), "longestWinStreak(games, \"Browns\") should be 4");
        }

        @Test
        @Order(4)
        @DisplayName("longestWinStreak(games, \"Chiefs\") returns 11")
        void test4() {
            assertEquals(11, App.longestWinStreak(games(), "Chiefs"), "longestWinStreak(games, \"Chiefs\") should be 11");
        }
    }

    @Nested
    @Order(6)
    @DisplayName("5. recordVsDivision")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class recordVsDivision {

        @Test
        @Order(1)
        @DisplayName("recordVsDivision(games, teams, \"Patriots\") returns \"109-53-0\"")
        void test1() {
            assertEquals("109-53-0", App.recordVsDivision(games(), teams(), "Patriots"), "recordVsDivision(games, teams, \"Patriots\") should be \"109-53-0\"");
        }

        @Test
        @Order(2)
        @DisplayName("recordVsDivision(games, teams, \"Bills\") returns \"78-84-0\"")
        void test2() {
            assertEquals("78-84-0", App.recordVsDivision(games(), teams(), "Bills"), "recordVsDivision(games, teams, \"Bills\") should be \"78-84-0\"");
        }

        @Test
        @Order(3)
        @DisplayName("recordVsDivision(games, teams, \"Browns\") returns \"49-112-1\"")
        void test3() {
            assertEquals("49-112-1", App.recordVsDivision(games(), teams(), "Browns"), "recordVsDivision(games, teams, \"Browns\") should be \"49-112-1\"");
        }

        @Test
        @Order(4)
        @DisplayName("recordVsDivision(games, teams, \"Chiefs\") returns \"96-66-0\"")
        void test4() {
            assertEquals("96-66-0", App.recordVsDivision(games(), teams(), "Chiefs"), "recordVsDivision(games, teams, \"Chiefs\") should be \"96-66-0\"");
        }
    }

    @Nested
    @Order(7)
    @DisplayName("6. rank")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class rank {

        @Test
        @Order(1)
        @DisplayName("rank(games, teams, \"Patriots\") returns 1")
        void test1() {
            assertEquals(1, App.rank(games(), teams(), "Patriots"), "rank(games, teams, \"Patriots\") should be 1");
        }

        @Test
        @Order(2)
        @DisplayName("rank(games, teams, \"Bills\") returns 14")
        void test2() {
            assertEquals(14, App.rank(games(), teams(), "Bills"), "rank(games, teams, \"Bills\") should be 14");
        }

        @Test
        @Order(3)
        @DisplayName("rank(games, teams, \"Browns\") returns 32")
        void test3() {
            assertEquals(32, App.rank(games(), teams(), "Browns"), "rank(games, teams, \"Browns\") should be 32");
        }

        @Test
        @Order(4)
        @DisplayName("rank(games, teams, \"Chiefs\") returns 8")
        void test4() {
            assertEquals(8, App.rank(games(), teams(), "Chiefs"), "rank(games, teams, \"Chiefs\") should be 8");
        }
    }
}
