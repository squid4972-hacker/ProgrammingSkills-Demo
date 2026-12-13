class Patient implements Comparable<Patient> {
  private String name;
  private int arrivalTime;
  private int severity;

  public Patient(String name, int arrivalTime, int severity) {
	  this.name = name;
	  this.arrivalTime = arrivalTime;
	  this.severity = severity;
  }
  
public String getName(){
	return name;
	}

public int getArrivalTime(){
	return arrivalTime;
	}

public int getSeverity(){
	return severity;
	}

public int compareTo (Patient other){
	if (severity != other.getSeverity()) {
	    return Integer.compare(severity, other.getSeverity());
	}
	return Integer.compare(arrivalTime, other.getArrivalTime());
}

}