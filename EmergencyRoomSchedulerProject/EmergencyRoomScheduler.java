import java.util.ArrayList;
class EmergencyRoomScheduler {
private ArrayList<Patient> priorityQueue;

public EmergencyRoomScheduler() {
	priorityQueue = new ArrayList<>();
	priorityQueue.clear();
}

public boolean isEmpty() {
	boolean empty;
	if (priorityQueue.isEmpty()){
		empty = true;
	} else {empty = false;}
	return empty;
}
public void schedulePatient(Patient patient) {
    priorityQueue.add(patient);
    percolateUp(priorityQueue.size() - 1);
}

private void percolateUp(int index) {
    while (index > 0) {
        int parent = (index - 1) / 2;

        Patient current = priorityQueue.get(index);
        Patient parentPatient = priorityQueue.get(parent);

        if (current.compareTo(parentPatient) < 0) {
        	priorityQueue.set(parent, current);
        	priorityQueue.set(index, parentPatient);

            index = parent;
        } else {
            index = 0;
        }
    }
}
public Patient getNextPatient() {
    if (priorityQueue.isEmpty()) {
        return null;
    }

    Patient top = priorityQueue.get(0);   
    Patient last = priorityQueue.remove(priorityQueue.size() - 1); 

    if (!priorityQueue.isEmpty()) {     
        priorityQueue.set(0, last);    
        percolateDown(0);            
    }

    return top;
}

private void percolateDown(int index) {
    while (true) {
        int left = 2 * index + 1;                  
        int right = 2 * index + 2;         
        int best = index;      

        if (left < priorityQueue.size() &&
            priorityQueue.get(left).compareTo(priorityQueue.get(best)) < 0) {
            best = left;
        }

        if (right < priorityQueue.size() &&
            priorityQueue.get(right).compareTo(priorityQueue.get(best)) < 0) {
            best = right;
        }

        if (best == index) {
            break;                           
        }

        // swap index and best:
        Patient temp = priorityQueue.get(index);
        priorityQueue.set(index, priorityQueue.get(best));
        priorityQueue.set(best, temp);

        index = best;                        
    }
}
}
