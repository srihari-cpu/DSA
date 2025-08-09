package generic.comparingObj;

public class Student implements Comparable<Student>{

    int rollno;
    double marks;

    public Student(int rollno, double marks) {
        this.rollno = rollno;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "marks = " + marks;
    }

    @Override
    public int compareTo(Student o) {
        int diff = (int)(this.marks - o.marks);
        return diff;
    }
}
