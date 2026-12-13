import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class HashSetTest {
    private HashSet hashSet;

    @Before
    public void setUp() {
        // Initialize the HashSet with a small number of buckets
        hashSet = new HashSet(5);
    }

    @Test
    public void testAdd() {
        hashSet.add("apple");
        hashSet.add("banana");

        // Check size after adding elements
        assertEquals(2, hashSet.size());

        // Ensure the elements were added
        assertTrue(hashSet.contains("apple"));
        assertTrue(hashSet.contains("banana"));

        // Avoid duplicates
        hashSet.add("apple");
        assertEquals(2, hashSet.size());
    }

    @Test
    public void testRemove() {
        hashSet.add("apple");
        hashSet.add("banana");

        // Remove an element and check size
        hashSet.remove("apple");
        assertEquals(1, hashSet.size());

        // Ensure the element is removed
        assertFalse(hashSet.contains("apple"));
        assertTrue(hashSet.contains("banana"));

        // Removing a non-existent element shouldn't change size
        hashSet.remove("orange");
        assertEquals(1, hashSet.size());
    }

    @Test
    public void testContains() {
        hashSet.add("apple");
        hashSet.add("banana");

        // Check for existing elements
        assertTrue(hashSet.contains("apple"));
        assertTrue(hashSet.contains("banana"));

        // Check for non-existent elements
        assertFalse(hashSet.contains("cherry"));
    }

    @Test
    public void testEmptyHashSet() {
        // Check initial size and behavior of an empty HashSet
        assertEquals(0, hashSet.size());
        assertFalse(hashSet.contains("apple"));
    }
}
