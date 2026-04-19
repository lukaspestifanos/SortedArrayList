import java.util.ArrayList;

/**
 * SortedList - An ArrayList-equivalent that holds Strings in sorted
 * ascending lexicographic order at all times.
 *
 * Uses a self-implemented binary search to locate the correct insertion
 * position for new elements and to locate existing elements.
 *
 * Author: Lukas Estifanos
 * Course: IT 2045C - Computer Programming II
 * Lab 10 - Sorted Array List (Binary Search)
 */
public class SortedList {

    private ArrayList<String> list;

    public SortedList() {
        list = new ArrayList<>();
    }

    /**
     * Inserts a string into the list at the correct sorted position.
     * Uses binary search to find where it belongs in O(log n) comparisons,
     * then inserts at that index.
     */
    public void add(String value) {
        int insertIndex = findInsertionPoint(value);
        list.add(insertIndex, value);
    }

    /**
     * Binary search for an exact match.
     * Returns the index of the element if found, or -1 if not found.
     */
    public int search(String value) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = list.get(mid).compareTo(value);

            if (cmp == 0) {
                return mid;          // found it
            } else if (cmp < 0) {
                low = mid + 1;       // search right half
            } else {
                high = mid - 1;      // search left half
            }
        }
        return -1;                   // not found
    }

    /**
     * Binary search that returns the index where the value should be inserted
     * to maintain sorted order. This is also the location the caller can
     * report when a search "fails" - it tells them where the item WOULD be.
     */
    public int findInsertionPoint(String value) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = list.get(mid).compareTo(value);

            if (cmp == 0) {
                return mid;          // exact match - insert here (or just before duplicates)
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;                  // this is where value belongs
    }

    public String get(int index) {
        return list.get(index);
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns a readable string of the full list contents.
     */
    @Override
    public String toString() {
        if (list.isEmpty()) {
            return "[ empty ]";
        }
        StringBuilder sb = new StringBuilder("[ ");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append(" ]");
        return sb.toString();
    }
}