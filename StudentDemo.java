public class StudentDemo {
    public static void main(String[] args) {
        String[] student1Courses = {
            "CS-2020 Data Structures & Algorithms",
            "CS-2200 Object-Oriented Programming"
        };

        String[] student2Courses = {
            "MA-2100 Calculus II",
            "CS-2020 Data Structures & Algorithms",
            "CS-2200 Object-Oriented Programming",
            "WEB-2400 Web Development"
        };

        String[] student3Courses = {
            "CS-2200 Object-Oriented Programming"
        };

        Student student1 = new Student(
                "Jordan Taylor",
                20,
                "jtaylor@example.edu",
                "260-555-0142",
                "Sophomore",
                student1Courses);

        Student student2 = new Student(
                "Alex Morgan",
                21,
                "amorgan@example.edu",
                "260-555-0198",
                "Junior",
                student2Courses);

        Student student3 = new Student(
                "Samira Patel",
                19,
                "spatel@example.edu",
                "260-555-0175",
                "Freshman",
                student3Courses);

        student1.printMe();
        student2.printMe();
        student3.printMe();
    }
}