package tp30;

public class Main {

    public static void main(String[] args) {

        Curriculum c = new Curriculum("INFO");

        c.addModCoef("Java", 3);
        c.addModCoef("Math", 2);
        c.addModCoef("Reseau", 1);

        Student s1 = new Student("S1", c);
        Student s2 = new Student("S2", c);
        Student s3 = new Student("S3", c);

        s1.addNote("Java", 15.0);
        s1.addNote("Java", 17.0);
        s1.addNote("Math", 12.0);
        s1.addNote("Reseau", 14.0);

        
        s2.addNote("Java", 10.0);
        s2.addNote("Math", 11.0);
        s2.addNote("Reseau", 9.0);

        
        s3.addNote("Java", 18.0);
        s3.addNote("Math", 16.0);
        s3.addNote("Reseau", 17.0);

        System.out.println("Moyenne S1 = " + s1.average());
        System.out.println("Moyenne S2 = " + s2.average());
        System.out.println("Moyenne S3 = " + s3.average());

        StudentGroup groupe = new StudentGroup("G1");

        groupe.addStudent(s1);
        groupe.addStudent(s2);
        groupe.addStudent(s3);

        System.out.println("\n=== Classement ===");
        groupe.sort();
    }
}
