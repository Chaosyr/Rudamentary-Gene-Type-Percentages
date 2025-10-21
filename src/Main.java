import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;

/*Purpose: Get chances of BB/GG/BG/GB/OO
Author: SaxbyMod
Version: 3.0.7 - Date: 10/20/2025
 */
public class Main  {
    public static Scanner Reader = new Scanner(System.in);

    public static String readInputStr () {
        return Reader.nextLine();
    }

    public static ArrayList<String> fileReading (File file) throws IOException
    {
        Scanner fileCheck = new Scanner(file);
        ArrayList<String> data = new ArrayList<String>();
        while (fileCheck.hasNextLine()) {
            data.add(fileCheck.nextLine());
        }
        return data;
    }
    public record Counts(int B, int G, int O, int BG, int GB) {}

    public static Counts GetCounts (ArrayList<String> data) {
        int B = 0;
        int G = 0;
        int O = 0;
        int BG = 0;
        int GB = 0;
        for (String line : data) {
            if (line.contains("GG")) {
                G += 1;
            }
            else if (line.contains("BB")) {
                B += 1;
            }
            else if (line.contains("BG") || line.contains("GB")) {
                O += 1;
                if (line.contains("BG")) {
                    BG += 1;
                } else {
                    GB += 1;
                }
            }
        }

        return new Counts(B, G, O, BG, GB);
    }
    public record Percentages(String B, String G, String O, String BG, String GB) {}

    public static Percentages GetPercents (Counts counts) {
        int Total = counts.B + counts.G + counts.O;

        if (Total == 0) {
            return new Percentages("0", "0", "0", "0", "0");
        }
        DecimalFormat df = new DecimalFormat("#.00");
        String B = df.format(((double) counts.B/Total)*100);
        String G = df.format(((double) counts.G/Total)*100);
        String BG = df.format(((double) counts.BG/Total)*100);
        String GB = df.format(((double) counts.GB/Total)*100);
        String O = df.format(((double) counts.O/Total)*100);
        return new Percentages(B,G,O,BG,GB);
    }

    public static void PrintCounts (Counts counts) {
        int Total = counts.B + counts.BG + counts.G() + counts.GB + counts.O;
        System.out.println(String.format("Total; %d", Total));
        System.out.println(String.format("Total BB; %d", counts.B));
        System.out.println(String.format("Total GG; %d", counts.G));
        System.out.println(String.format("Total BG; %d", counts.BG));
        System.out.println(String.format("Total GB; %d", counts.GB));
        System.out.println(String.format("Total BG/GB; %d", counts.O));
    }
    public static void PrintPercents (Percentages perecents) {
        System.out.println(String.format("Percentage of BB; %s", perecents.B));
        System.out.println(String.format("Percentage of GG; %s", perecents.G));
        System.out.println(String.format("Percentage of BG; %s", perecents.BG));
        System.out.println(String.format("Percentage of GB; %s", perecents.GB));
        System.out.println(String.format("Percentage of BG/GB; %s", perecents.O));
    }

    public static void main(String[] args) throws IOException {
        File TestA = new File("Data/TestA.txt");
        File TestB = new File("Data/TestB.txt");
        File Finalized = new File("Data/FamilyMembers.txt");
        ArrayList<String> TestALines = fileReading(TestA);
        ArrayList<String> TestBLines = fileReading(TestB);
        ArrayList<String> FinalizedLines = fileReading(Finalized);
        Counts TestACounts = GetCounts(TestALines);
        Counts TestBCounts = GetCounts(TestBLines);
        Counts FinalizedCounts = GetCounts(FinalizedLines);
        Percentages TestAPercentages = GetPercents(TestACounts);
        Percentages TestBPercentages = GetPercents(TestBCounts);
        Percentages FinalizedPercentages = GetPercents(FinalizedCounts);
        System.out.println("TestA");
        PrintCounts(TestACounts);
        PrintPercents(TestAPercentages);
        System.out.println("TestB");
        PrintCounts(TestBCounts);
        PrintPercents(TestBPercentages);
        System.out.println("Finalized");
        PrintCounts(FinalizedCounts);
        PrintPercents(FinalizedPercentages);
    }
}