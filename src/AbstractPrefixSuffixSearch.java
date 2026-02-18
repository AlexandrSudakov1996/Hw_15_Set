import java.util.*;

public abstract class AbstractPrefixSuffixSearch implements IPrefixSuffixSearch {

    protected final Set<String> words;

    public AbstractPrefixSuffixSearch(Set<String> words) {
        this.words = words;
    }

    @Override
    public void addWords(String[] wordsArr) {
        if (wordsArr == null) {
            return;
        }
        for (String w : wordsArr) {
            if (w != null) {
                words.add(w);
            }
        }
    }

    @Override
    public boolean containsWord(String word) {
        if (word == null) {
            return false;
        }
        return words.contains(word);
    }

    @Override
    public String[] getWordsWithPrefix(String prefix) {
        if (prefix == null) {
            return new String[0];
        }

        List<String> result = new ArrayList<>();
        for (String w : words) {
            if (w.startsWith(prefix)) {
                result.add(w);
            }
        }
        return result.toArray(new String[0]);
    }

    @Override
    public String[] getWordsWithSuffix(String suffix) {
        if (suffix == null) {
            return new String[0];
        }

        List<String> result = new ArrayList<>();
        for (String w : words) {
            if (w.endsWith(suffix)) {
                result.add(w);
            }
        }
        return result.toArray(new String[0]);
    }
}