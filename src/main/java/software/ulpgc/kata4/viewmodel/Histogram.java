package software.ulpgc.kata4.viewmodel;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer> {
    private final Map<Integer, Integer> bins;
    private final Map<String, String> labels;

    public Histogram(Map<String, String> labels) {
        this.bins = new HashMap<>();
        this.labels = labels;
    }

    public void put(int bin) {
        this.bins.put(bin, count(bin) + 1);
    }

    public int count(int bin) {
        return this.bins.getOrDefault(bin, 0);
    }

    @Override
    public Iterator<Integer> iterator() {
        return bins.keySet().iterator();
    }

    public String title() {
        return labels.getOrDefault("title", "");
    }

    public String x() {
        return labels.getOrDefault("x", "");
    }

    public String y() {
        return labels.getOrDefault("y", "");
    }

    public String legend() {
        return labels.getOrDefault("legend", "");
    }
}
