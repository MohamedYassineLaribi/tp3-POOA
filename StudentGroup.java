package tp30;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class StudentGroup {

    HashSet<Student> set;
    String id;

    public StudentGroup(String id) {
        this.id = id;
        set = new HashSet<>();
    }

    public HashSet<Student> getSet() {
        return set;
    }

    public String getId() {
        return id;
    }

    // ✅ ajouter étudiant
    public void addStudent(Student st) {
        if (st != null) {
            set.add(st);
        }
    }

    // ✅ tri du meilleur au pire
    public void sort() {
        ArrayList<Student> list = new ArrayList<>(set);

        Collections.sort(list, Collections.reverseOrder());

        for (Student st : list) {
            System.out.println(st.getId() + " -> " + st.average());
        }
    }
}
