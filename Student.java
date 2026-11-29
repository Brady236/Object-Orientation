import java.util.Arrays;

public class Student {
    public static final int MAX_COURSES = 6;

    private final String name;
    private int age;
    private String email;
    private String phoneNumber;
    private String stage;
    private final String[] registeredCourses;
    private final int courseCount;

    public Student(
            String name,
            int age,
            String email,
            String phoneNumber,
            String stage,
            String[] coursesToRegister) {
        if (coursesToRegister == null) {
            throw new IllegalArgumentException("Registered courses array cannot be null.");
        }
        if (coursesToRegister.length > MAX_COURSES) {
            throw new IllegalArgumentException(
                    "A student can register for at most " + MAX_COURSES + " courses.");
        }

        this.name = name;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        this.registeredCourses = new String[MAX_COURSES];
        for (int i = 0; i < coursesToRegister.length; i++) {
            this.registeredCourses[i] = coursesToRegister[i];
        }
        this.courseCount = coursesToRegister.length;
    }

    public void printMe() {
        System.out.println("========================================");
        System.out.println("Name:         " + name);
        System.out.println("Age:          " + age);
        System.out.println("Email:        " + email);
        System.out.println("Phone:        " + phoneNumber);
        System.out.println("Stage:        " + stage);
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

    public int getAge() {
        return age;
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