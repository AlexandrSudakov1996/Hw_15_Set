package default_method;
import java.util.*;

public class TreePrefixSuffixSearch1 implements IPrefixSuffixSearch1 {

    private final TreeSet<String> tree = new TreeSet<>();

    @Override
    public Set<String> words() {
        return tree;
    }

    @Override
    public String[] getWordsWithPrefix(String prefix) {
        if (prefix == null) return new String[0];

        String from = prefix;
        String to = prefix + Character.MAX_VALUE;

        SortedSet<String> range = tree.subSet(from, to);

        return range.toArray(new String[0]);
    }
}