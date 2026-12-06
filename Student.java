import java.util.Arrays;

public class Student {
    public static final int MAX_COURSES = 6;
    private static int studentCount = 0;

    private final String name;
    private DateOfBirth dateOfBirth;
    private String email;
    private String phoneNumber;
    private String stage;
    private final String[] registeredCourses;
    private final int courseCount;

    public Student(
            String name,
            DateOfBirth dateOfBirth,
            String email,
            String phoneNumber,
            String stage,
            String[] coursesToRegister) {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("Date of birth cannot be null.");
        }
        if (coursesToRegister == null) {
            throw new IllegalArgumentException("Registered courses array cannot be null.");
        }
        if (coursesToRegister.length > MAX_COURSES) {
            throw new IllegalArgumentException(
                    "A student can register for at most " + MAX_COURSES + " courses.");
        }

        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        this.registeredCourses = new String[MAX_COURSES];
        for (int i = 0; i < coursesToRegister.length; i++) {
            this.registeredCourses[i] = coursesToRegister[i];
        }
        this.courseCount = coursesToRegister.length;

        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public static void printStudentCount() {
        System.out.println("Total Students Created: " + studentCount);
    }

    public void printMe() {
        System.out.println("========================================");
        System.out.println("Name:          " + name);
        System.out.println("Date of Birth: " + dateOfBirth.toFormattedString());
        System.out.println("Email:         " + email);
        System.out.println("Phone:         " + phoneNumber);
        System.out.println("Stage:         " + stage);
        System.out.println("Courses (" + courseCount + "/" + MAX_COURSES + "):");

        if (courseCount == 0) {
            System.out.println("  - None");
        } else {
            for (int i = 0; i < courseCount; i++) {
                System.out.println("  - " + registeredCourses[i]);
            }
        }
        System.out.println("========================================");
    }

    public String getName() {
        return name;
    }

    public DateOfBirth getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(DateOfBirth dateOfBirth) {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("Date of birth cannot be null.");
        }
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getStage() {
        return stage;
    }

    public String[] getRegisteredCourses() {
        return Arrays.copyOf(registeredCourses, courseCount);
    }

    public int getCourseCount() {
        return courseCount;
    }
}