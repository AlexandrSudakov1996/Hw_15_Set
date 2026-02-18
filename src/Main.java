import java.util.Arrays;

public class Main {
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

        IPrefixSuffixSearch hash = new HashPrefixSuffixSearch();
        hash.addWords(data);

        IPrefixSuffixSearch tree = new TreePrefixSuffixSearch();
        tree.addWords(data);

        System.out.println("HashSet contains 'apple': " + hash.containsWord("apple"));
        System.out.println("TreeSet contains 'apple': " + tree.containsWord("apple"));
        System.out.println("HashSet contains 'ap': " + hash.containsWord("ap")); // false
        System.out.println("TreeSet contains 'dog': " + tree.containsWord("dog"));

        System.out.println();


        System.out.println("HashSet prefix 'app': " + Arrays.toString(hash.getWordsWithPrefix("app")));
        System.out.println("TreeSet prefix 'app': " + Arrays.toString(tree.getWordsWithPrefix("app")));


        System.out.println("HashSet suffix 'ana': " + Arrays.toString(hash.getWordsWithSuffix("ana")));
        System.out.println("TreeSet suffix 'ana': " + Arrays.toString(tree.getWordsWithSuffix("ana")));

        System.out.println();


        String check = "banana";
        if (tree.containsWord(check)) {
            System.out.println("Word '" + check + "' exists, searching suffix 'na':");
            System.out.println(Arrays.toString(tree.getWordsWithSuffix("na")));
        } else {
            System.out.println("Word '" + check + "' not found in collection");
        }
    }
}