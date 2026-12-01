import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ConcurrentHashMap;
public class UniversityRegistrationCourseSystem {
     static final String [] courses = {
            "STIWK3114",
            "STIWK2124",
            "STIWK3014",
            "STIDK3013",
            "STIQK2014"
    };
    //Create CopyOnWriteArrayList
    static CopyOnWriteArrayList<String> registrationlist = new CopyOnWriteArrayList<>();

    // Create CopyOnWriteArraySet
    static CopyOnWriteArraySet<String> set =new CopyOnWriteArraySet<>();
    // Create ConcurrentHashMap
    static ConcurrentHashMap<String,String> studentRegistration = new ConcurrentHashMap<>();
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println(" UNIVERSITY COURSE REGISTRATION SYSTEM");
        System.out.println("======================================");
        task1ConcurrentList();
        task2ConcurrentSet();
        task3ConcurrentMap();

    }

    // TASK 1: CONCURRENT LIST
    public static void task1ConcurrentList() {
        System.out.println("\n===== TASK 1: CONCURRENT LIST =====");

        // Add at least 50 course registration records
        for (int i = 1; i <= 50; i++){
            registrationlist.add("Student "+i+" -> "+courses[(i-1) % courses.length]);
        }

        // Display all registration records.
        for(String records:registrationlist){
            System.out.println(records);
        }

        // Display the total number of registration requests.
        System.out.println("Total number of registration requests: " + registrationlist.size());

        // Check whether a specific course exists in the list.
        System.out.println("Registration list contains course \"Student 8 -> STIWK3014\": "+ registrationlist.contains("Student 8 -> STIWK3014"));

        // Retrieve and display the registration record at index position 10.
        System.out.println("Registration record at index position 10: "+registrationlist.get(10));
    }
    public static void task2ConcurrentSet(){
        System.out.println("\n\n===== TASK 2: CONCURRENT SET =====");

        // Add course codes into the Set.
        for (int i=0;i<5;i++) {
            System.out.println("Add course code "+courses[i]+": " +set.add(courses[i]));
        }

        // Attempt to add duplicate course codes.
        boolean duplicateAdded =set.add(courses[2]);
        System.out.println("Attempt to add duplicate STIWK3014: " +duplicateAdded );

        // Display all unique course codes.
        System.out.println("Unique course codes: ");
        set.forEach(System.out::println);

        // Check whether a course code exists.
        System.out.println("Does course code STIWK3014 exist? "+ set.contains("STIWK3014"));

        // Remove one course code.
        System.out.println("Does STIQK2014 removed? " + set.remove("STIQK2014"));
    }

    public static void task3ConcurrentMap(){
        System.out.println("\n\n===== TASK 3: CONCURRENT MAP =====");

        // Add at least 50 student-course records.
        for (int i =1; i<=50;i++){
            String studentId = String.format("STU%03d",i);
            String course = courses[(i-1)% courses.length];
            studentRegistration.put(studentId,course);
            System.out.println("Added record "+studentId+" "+course);
        }

        // Retrieve the course registered by a specific student.
        System.out.println("Retrieve course registered by student STU025: "+ studentRegistration.get("STU025"));

        // Update the course of a student.
        studentRegistration.replace("STU025","STIWK3014");
        System.out.println("Update course of student STU025 to STIWK3014: "+ studentRegistration.get("STU025"));

        // Check whether a student ID exists.
        System.out.println("Does STU040 exists?: "+studentRegistration.containsKey("STU040"));

        // Remove a student registration.
        System.out.println("Remove registration student STU040(course was): "+studentRegistration.remove("STU040"));
        // Display all registrations.
        System.out.println("All current student registrations:");
        studentRegistration.forEach((student,course) -> System.out.println(student+ " -> "+course));
        System.out.println("Total students currently in map: "+studentRegistration.size());

    }


}