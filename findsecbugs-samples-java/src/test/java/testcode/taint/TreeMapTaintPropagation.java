package testcode.taint;

import org.springframework.web.bind.annotation.RequestParam;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class TreeMapTaintPropagation {

    public void treeMapCopyFromTaintedMap(@RequestParam Map<String, String> params) throws IOException {
        Map<String, String> copy = new TreeMap<>(params);
        Runtime.getRuntime().exec(copy.get("cmd"));
        new FileInputStream(copy.get("path")).close();
    }

    public void treeMapCopyFromTaintedSortedMap(@RequestParam Map<String, String> params) throws IOException {
        SortedMap<String, String> first = new TreeMap<>();
        first.putAll(params);
        Map<String, String> copy = new TreeMap<>(first);
        Runtime.getRuntime().exec(copy.get("cmd"));
        new FileInputStream(copy.get("path")).close();
    }

    public void treeMapCopyFromUnknownMap(Map<String, String> params) throws IOException {
        Map<String, String> copy = new TreeMap<>(params);
        Runtime.getRuntime().exec(copy.get("cmd"));
        new FileInputStream(copy.get("path")).close();
    }

    public void treeMapCopyFromUnknownSortedMap(SortedMap<String, String> params) throws IOException {
        Map<String, String> copy = new TreeMap<>(params);
        Runtime.getRuntime().exec(copy.get("cmd"));
        new FileInputStream(copy.get("path")).close();
    }

    public void treeMapCopyFromSafeMap() throws IOException {
        Map<String, String> safe = new HashMap<>();
        safe.put("cmd", "echo safe");
        safe.put("path", "safe.txt");
        Map<String, String> copy = new TreeMap<>(safe);
        Runtime.getRuntime().exec(copy.get("cmd"));
        new FileInputStream(copy.get("path")).close();
    }

    public void treeMapCopyFromSafeSortedMap() throws IOException {
        SortedMap<String, String> safe = new TreeMap<>();
        safe.put("cmd", "echo safe");
        safe.put("path", "safe.txt");
        Map<String, String> copy = new TreeMap<>(safe);
        Runtime.getRuntime().exec(copy.get("cmd"));
        new FileInputStream(copy.get("path")).close();
    }

    public void emptyTreeMapAndComparatorTreeMap() throws IOException {
        Map<String, String> empty = new TreeMap<>();
        empty.put("cmd", "echo safe");
        empty.put("path", "safe.txt");
        Runtime.getRuntime().exec(empty.get("cmd"));
        new FileInputStream(empty.get("path")).close();

        Map<String, String> withComparator = new TreeMap<>(Comparator.<String>naturalOrder());
        withComparator.put("cmd", "echo safe");
        withComparator.put("path", "safe.txt");
        Runtime.getRuntime().exec(withComparator.get("cmd"));
        new FileInputStream(withComparator.get("path")).close();
    }
}
