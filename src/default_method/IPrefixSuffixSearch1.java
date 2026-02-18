package default_method;

import java.util.*;

public interface IPrefixSuffixSearch1 {

    Set<String> words();

    default void addWords(String[] wordsArr) {
        if (wordsArr == null) return;
        for (String w : wordsArr) {
            if (w != null) {
                words().add(w);
            }
        }
    }

    default boolean containsWord(String word) {
        if (word == null) return false;
        return words().contains(word);
    }

    default String[] getWordsWithPrefix(String prefix) {
        if (prefix == null) return new String[0];

        List<String> result = new ArrayList<>();
        for (String w : words()) {
            if (w.startsWith(prefix)) {
                result.add(w);
            }
        }
        return result.toArray(new String[0]);
    }

    default String[] getWordsWithSuffix(String suffix) {
        if (suffix == null) return new String[0];

        List<String> result = new ArrayList<>();
        for (String w : words()) {
            if (w.endsWith(suffix)) {
                result.add(w);
            }
        }
        return result.toArray(new String[0]);
    }
}