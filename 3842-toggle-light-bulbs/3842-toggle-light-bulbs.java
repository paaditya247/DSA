
import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new TreeSet<>();

        for (int bulb : bulbs) {
            if (!set.add(bulb)) {
                set.remove(bulb);
            }
        }

        return new ArrayList<>(set);
    }
}
