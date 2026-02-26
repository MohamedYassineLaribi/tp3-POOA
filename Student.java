package tp30;

import java.util.ArrayList;
import java.util.HashMap;

public class Student implements Comparable<Student> {

    private String id;
    private Curriculum myCurriculum;
    private HashMap<String, ArrayList<Double>> resultats;

    public Student(String i, Curriculum c) {
        id = i;
        myCurriculum = c;
        resultats = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public Curriculum getMyCurriculum() {
        return myCurriculum;
    }

    public HashMap<String, ArrayList<Double>> getResultats() {
        return resultats;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", myCurriculum=" + myCurriculum + ", resultats=" + resultats + "]";
    }

    
    public boolean addNote(String s, Double d) {
        if (!resultats.containsKey(s)) {
            resultats.put(s, new ArrayList<>());
        }
        resultats.get(s).add(d);
        return true;
    }

    public double average(String s) {
        if (!resultats.containsKey(s) || resultats.get(s).isEmpty()) {
            return 0;
        }

        double sum = 0;
        for (double p : resultats.get(s)) {
            sum += p;
        }

        return sum / resultats.get(s).size();
    }

    public Double average() {
        double avg = 0;
        int sc = 0;

        for (String x : myCurriculum.getMod_Coef().keySet()) {
            int coef = myCurriculum.getCoefMod(x);
            avg += average(x) * coef;
            sc += coef;
        }

        if (sc == 0) return 0.0;

        return avg / sc;
    }

 
    public int compareTo(Student st) {
        return Double.compare(this.average(), st.average());
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return id.equals(s.id);
    }

    public int hashCode() {
        return id.hashCode();
    }
}
