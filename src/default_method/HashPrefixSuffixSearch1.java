package default_method;
import java.util.*;

public class HashPrefixSuffixSearch1 implements IPrefixSuffixSearch1 {

    private final Set<String> set = new HashSet<>();

    @Override
    public Set<String> words() {
        return set;
    }
}