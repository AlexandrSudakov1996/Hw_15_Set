package default_method;
import java.util.Arrays;

public class Appl {
    public static void main(String[] args) {

        String[] data = {
                "apple", "application", "apply", "applet", "appointment",
                "banana", "band", "bandana", "bandwidth", "bank", "banner",
                "cat", "catalog", "category", "caterpillar", "catch",
                "dog", "dodge", "doll", "dolphin", "domain",
                "elephant", "elevator", "elite", "ellipse", "elsewhere",
                "frog", "frozen", "front", "framework", "fraction",
                "grape", "graph", "gravity", "graduate", "grain",
                "house", "hover", "howl", "honest", "horizon",
                "ice", "icon", "idea", "ideal", "identify",
                "jungle", "junior", "jump", "junction", "justice"
        };

        IPrefixSuffixSearch1 hash = new HashPrefixSuffixSearch1();
        hash.addWords(data);

        IPrefixSuffixSearch1 tree = new TreePrefixSuffixSearch1();
        tree.addWords(data);

        System.out.println("HashSet contains 'apple': " + hash.containsWord("apple"));
        System.out.println("TreeSet contains 'gravity': " + tree.containsWord("gravity"));
        System.out.println("HashSet contains 'gra': " + hash.containsWord("gra"));
        System.out.println("TreeSet contains 'dolphin': " + tree.containsWord("dolphin"));

        System.out.println();

        System.out.println("HashSet prefix 'app': " + Arrays.toString(hash.getWordsWithPrefix("app")));
        System.out.println("TreeSet prefix 'app': " + Arrays.toString(tree.getWordsWithPrefix("app")));

        System.out.println("HashSet prefix 'ban': " + Arrays.toString(hash.getWordsWithPrefix("ban")));
        System.out.println("TreeSet prefix 'ban': " + Arrays.toString(tree.getWordsWithPrefix("ban")));

        System.out.println();

        System.out.println("HashSet suffix 'ana': " + Arrays.toString(hash.getWordsWithSuffix("ana")));
        System.out.println("TreeSet suffix 'ana': " + Arrays.toString(tree.getWordsWithSuffix("ana")));

        System.out.println("HashSet suffix 'ion': " + Arrays.toString(hash.getWordsWithSuffix("ion")));
        System.out.println("TreeSet suffix 'ion': " + Arrays.toString(tree.getWordsWithSuffix("ion")));
    }
}