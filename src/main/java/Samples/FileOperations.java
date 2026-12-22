package Samples;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileOperations {
    private static final String INPUT_FILE_NAME = "players.txt";
    public static List<Player> readFromFile() throws Exception {
        List<Player> playerList = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(INPUT_FILE_NAME));
        int lineNumber = 0; // To track invalid lines
        while (true) {
            String line = br.readLine();
            if (line == null) break; // End of file
            lineNumber++;
            try {
                String[] tokens = line.split(",");
                if (tokens.length != 8) {
                    System.out.println("Skipping line " + lineNumber + ": Incorrect number of fields.");
                    continue; // Skip lines with invalid number of fields
                }

                // Validate and parse each field
                Player p = new Player();
                p.setName(tokens[0].trim());
                p.setCountry(tokens[1].trim());

                // Validate and parse 'age'
                if (tokens[2].trim().isEmpty()) {
                    throw new NumberFormatException("Age is empty on line " + lineNumber);
                }
                p.setAge(Integer.parseInt(tokens[2].trim()));

                // Validate and parse 'height'
                if (tokens[3].trim().isEmpty()) {
                    throw new NumberFormatException("Height is empty on line " + lineNumber);
                }
                p.setHeight(Double.parseDouble(tokens[3].trim()));

                p.setClub(tokens[4].trim());
                p.setPosition(tokens[5].trim());

                // Validate and parse 'number'
                if (tokens[6].trim().isEmpty()) {
                    throw new NumberFormatException("Number is empty on line " + lineNumber);
                }
                p.setNumber(Integer.parseInt(tokens[6].trim()));

                // Validate and parse 'weeklySalary'
                if (tokens[7].trim().isEmpty()) {
                    throw new NumberFormatException("Weekly salary is empty on line " + lineNumber);
                }
                p.setWeeklySalary(Double.parseDouble(tokens[7].trim()));

                playerList.add(p); // Add validated Player to the list
            } catch (Exception e) {
                System.out.println("Error processing line " + lineNumber + ": " + e.getMessage());
                // Log the error and skip the invalid line
            }
        }
        br.close();
        return playerList;
    }
    public static void writeToFile(Player player) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(INPUT_FILE_NAME, true)); // 'true' enables append mode

        // Format the player's data into a comma-separated line
        String playerData = String.format("%s,%s,%d,%.2f,%s,%s,%d,%.2f",
                player.getName(),
                player.getCountry(),
                player.getAge(),
                player.getHeight(),
                player.getClub(),
                player.getPosition(),
                player.getNumber(),
                player.getWeeklySalary()
        );

        // Write the player's data to the file
        bw.write(playerData);
        bw.newLine(); // Add a new line for the next player
        bw.close();   // Close the BufferedWriter
    }
}