//forms to fill
import java.util.Scanner;

public class Form {

    private static final int MIN_AGE = 0;
    private static final int MAX_AGE = 120;
    private static final int MAX_TEXT_LENGTH = 100;

    //declaring my fields
    String firstName;
    String lastName;
    int age;
    String countryOfOrigin;
    String countryOfResidence;
    String school;
    String major;
    String upcomingJob;

    public static void main(String[] args) {
        Form myform = new Form();

        try (Scanner scan = new Scanner(System.in)) {
            String first = readRequired(scan, "Enter your first name: ", "First name");
            String last = readRequired(scan, "Enter your last name: ", "Last name");
            int myAge = readAge(scan);
            String myOrigin = readRequired(scan, "Enter your Country of Origin: ", "Country of origin");
            String residence = readRequired(scan, "Enter your Country of Residence: ", "Country of residence");
            String mySchool = readRequired(scan, "Enter the name of your school: ", "School");
            String myMajor = readRequired(scan, "Enter your major: ", "Major");
            String myJob = readRequired(scan, "Enter your upcoming job Summer 2020: ", "Upcoming job");
            System.out.println();

            myform.setFirst(first);
            myform.getFirst();
            myform.setLast(last);
            myform.getLast();
            myform.setAge(myAge);
            myform.getAge();
            myform.setOrigin(myOrigin);
            myform.getOrigin();
            myform.setResidence(residence);
            myform.getResidence();
            myform.setSchool(mySchool);
            myform.getSchool();
            myform.setMajor(myMajor);
            myform.getMajor();
            myform.setJob(myJob);
            myform.getJob();
        }
    }

    // Re-prompts until the line is non-blank and within the length limit.
    private static String readRequired(Scanner scan, String prompt, String label) {
        while (true) {
            System.out.println(prompt);
            String line = nextLineOrExit(scan);
            try {
                return requireText(line, label);
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    // Re-prompts until age is a whole number in range.
    private static int readAge(Scanner scan) {
        while (true) {
            System.out.println("Enter your age: ");
            String line = nextLineOrExit(scan).trim();
            if (line.isEmpty()) {
                System.out.println("Age cannot be empty.");
                continue;
            }
            try {
                int value = Integer.parseInt(line);
                validateAge(value);
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Age must be a whole number from " + MIN_AGE + " through " + MAX_AGE + ".");
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private static String nextLineOrExit(Scanner scan) {
        if (!scan.hasNextLine()) {
            System.out.println("No more input. Exiting.");
            System.exit(1);
        }
        return scan.nextLine();
    }

    private static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be empty.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > MAX_TEXT_LENGTH) {
            throw new IllegalArgumentException(label + " must be " + MAX_TEXT_LENGTH + " characters or fewer.");
        }
        return trimmed;
    }

    private static void validateAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException(
                "Age must be a whole number from " + MIN_AGE + " through " + MAX_AGE + ".");
        }
    }

    //first constructor
    public Form() {
    }

    public void setFirst(String firstName) {
        this.firstName = requireText(firstName, "First name");
    }

    public String getFirst() {
        System.out.println("First Name: " + firstName);
        return firstName;
    }

    public void setLast(String lastName) {
        this.lastName = requireText(lastName, "Last name");
    }

    public String getLast() {
        System.out.println("Last Name: " + lastName);
        return lastName;
    }

    public void setAge(int age) {
        validateAge(age);
        this.age = age;
    }

    public int getAge() {
        System.out.println("Age: " + age);
        return age;
    }

    public void setOrigin(String countryOfOrigin) {
        this.countryOfOrigin = requireText(countryOfOrigin, "Country of origin");
    }

    public String getOrigin() {
        System.out.println("Country of Origin: " + countryOfOrigin);
        return countryOfOrigin;
    }

    public void setResidence(String countryOfResidence) {
        this.countryOfResidence = requireText(countryOfResidence, "Country of residence");
    }

    public String getResidence() {
        System.out.println("Country of Residence: " + countryOfResidence);
        return countryOfResidence;
    }

    public void setSchool(String school) {
        this.school = requireText(school, "School");
    }

    public String getSchool() {
        System.out.println("Name of School: " + school);
        return school;
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    public String getMajor() {
        System.out.println("Major: " + major);
        return major;
    }

    public void setJob(String upcomingJob) {
        this.upcomingJob = requireText(upcomingJob, "Upcoming job");
    }

    public String getJob() {
        System.out.println("Upcoming Job: " + upcomingJob);
        return upcomingJob;
    }
}
