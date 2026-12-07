public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", "101", new double[]{80, 90, 85});
        Student s2 = new Student("Ahmed", "102", new double[]{70, 75, 80});
        Student s3 = new Student("Sara", "103", new double[]{90, 95, 92});

        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}
