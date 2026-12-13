import java.util.ArrayList;
import java.util.LinkedList;

class HashSet {
    private ArrayList<LinkedList<String>> buckets;
    private int size;

    public HashSet(int capacity) {
        buckets = new ArrayList<>();
        size = 0;
        for (int i = 0; i < capacity; i++) {
            buckets.add(new LinkedList<>());
        }
    }
    private int hash(String key) {
    	int messageDigest = key.hashCode();
    	messageDigest = messageDigest % buckets.size();
    	messageDigest = Math.abs(messageDigest);
    	return messageDigest;
    }
    public boolean contains(String key) {
    	boolean verdad;
    	LinkedList<String> tempBucket = buckets.get(hash(key));
    	if (tempBucket.contains(key)) {
    		verdad = true;
    	} else verdad = false;
    	return verdad;
    }
    public void add(String key) {
    	LinkedList<String> tempBucket = buckets.get(hash(key));
    	if (contains(key) == false) {
    		tempBucket.add(key);
    		size +=1;
    	}
    }
    public int size(){
    	return size;
    }
    public void remove(String key) {
    	LinkedList<String> tempBucket = buckets.get(hash(key));
    	if (contains(key) == true) {
    		tempBucket.remove(key);
    		size -=1;
    	}
    }
}