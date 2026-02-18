import java.util.*;

public class TreePrefixSuffixSearch extends AbstractPrefixSuffixSearch {

    private final TreeSet<String> tree;

    public TreePrefixSuffixSearch() {
        super(new TreeSet<>());
        this.tree = (TreeSet<String>) words;
    }

    @Override
    public String[] getWordsWithPrefix(String prefix) {
        String from = prefix;
        String to = prefix + Character.MAX_VALUE;


        SortedSet<String> range = tree.subSet(from, to);

        return range.toArray(new String[0]);
    }
}