package software.ulpgc.kata4.application;

import software.ulpgc.kata4.model.Movie;

public class Deserializer {

    static Movie fromTsv(String line) {
        return fromTsv(line.split("\t"));
    }

    private static Movie fromTsv(String[] split) {
        return new Movie(split[2], toInt(split[5]), toInt(split[7]));
    }

    private static int toInt(String s) {
        if (s.equals("\\N")) return -1;
        return Integer.parseInt(s);
    }
}
