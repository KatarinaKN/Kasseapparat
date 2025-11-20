package util;

import butikken.Vare;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileIO {




    public ArrayList<Vare> readData(String path) {
        ArrayList<Vare> data = new ArrayList<>();
        File file = new File(path);
        try {
            Scanner scan = new Scanner(file);
            scan.nextLine(); // skip header

            while (scan.hasNextLine()) {
                String line = scan.nextLine().split(";");
                data.add(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Filen findes ikke");
        }
        return data;
    }
}
