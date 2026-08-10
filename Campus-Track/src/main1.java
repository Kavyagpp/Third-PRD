
import java.util.*;

public class main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("        STUDENT SEMESTER REPORT           ");
        System.out.println("==========================================");

        System.out.print("Enter student ID: ");
        String ID = sc.nextLine();

        System.out.print("Enter full name: ");
        String name = sc.nextLine();

        int age;

        do {
            System.out.print("Enter age: ");
            age = sc.nextInt();

            if (age < 15 || age > 35) {
                System.out.println("Invalid age");
            }

        } while (age < 15 || age > 35);

        sc.nextLine();

        System.out.print("Enter email:");
        String email = sc.next();

        int choice;
        String courseName = "";
        double semesterFee = 0;

        do {

            System.out.println("1.BCA");
            System.out.println("2.BSC");
            System.out.println("3.B.E");
            System.out.println("4.MCA");
            System.out.println("5.Other");

            System.out.println("enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    courseName = "BCA";
                    semesterFee = 35000;
                    break;

                case 2:
                    courseName = "BSC";
                    semesterFee = 30000;
                    break;

                case 3:
                    courseName = "B.E/B.Tech";
                    semesterFee = 50000;
                    break;

                case 4:
                    courseName = "MCA";
                    semesterFee = 45000;
                    break;

                case 5:
                    courseName = "Other";
                    semesterFee = 25000;
                    break;

                default:
                    System.out.println("Invalid choice");
                    break;
            }

        } while (choice < 1 || choice > 5);

        int semester;

        do {

            System.out.print("Enter the semester : ");
            semester = sc.nextInt();

            if (semester < 1 || semester > 8) {
                System.out.println("Invalid semester");
            }

        } while (semester < 1 || semester > 8);

        sc.nextLine();

        System.out.print("Enter your Career Goal: ");
        String careerGoal = sc.nextLine();

        System.out.println("---------------- ACADEMIC SUMMARY --------------------");

        int mark1 = 0;
        int mark2 = 0;
        int mark3 = 0;
        int mark4 = 0;
        int mark5 = 0;

        int totalMarks = 0;
        double percentage = 0;

        do {

            System.out.print("Enter Java marks: ");
            mark1 = sc.nextInt();

            if (mark1 < 0 || mark1 > 100) {
                System.out.println("Invalid marks");
            }

        } while (mark1 < 0 || mark1 > 100);

        do {

            System.out.print("Enter SQL marks: ");
            mark2 = sc.nextInt();

            if (mark2 < 0 || mark2 > 100) {
                System.out.println("Invalid marks");
            }

        } while (mark2 < 0 || mark2 > 100);

        do {

            System.out.print("Enter Web Technology marks: ");
            mark3 = sc.nextInt();

            if (mark3 < 0 || mark3 > 100) {
                System.out.println("Invalid marks");
            }

        } while (mark3 < 0 || mark3 > 100);

        do {

            System.out.print("Enter Aptitude marks: ");
            mark4 = sc.nextInt();

            if (mark4 < 0 || mark4 > 100) {
                System.out.println("Invalid marks");
            }

        } while (mark4 < 0 || mark4 > 100);

        do {

            System.out.print("Enter Communication marks: ");
            mark5 = sc.nextInt();

            if (mark5 < 0 || mark5 > 100) {
                System.out.println("Invalid marks");
            }

        } while (mark5 < 0 || mark5 > 100);

        totalMarks = mark1 + mark2 + mark3 + mark4 + mark5;

        percentage = (double) totalMarks / 500.0 * 100;

        boolean javaPass = mark1 >= 35;
        boolean sqlPass = mark2 >= 35;
        boolean webPass = mark3 >= 35;
        boolean aptitudePass = mark4 >= 35;
        boolean communicationPass = mark5 >= 35;

        boolean academicCriteria
                = javaPass
                && sqlPass
                && webPass
                && aptitudePass
                && communicationPass
                && percentage >= 40;

        String grade;

        if (!academicCriteria) {
            grade = "F";
        } else if (percentage >= 85) {
            grade = "A+";
        } else if (percentage >= 75) {
            grade = "A";
        } else if (percentage >= 65) {
            grade = "B";
        } else if (percentage >= 50) {
            grade = "C";
        } else {
            grade = "D";
        }

        System.out.println("---------------- ATTENDANCE  SUMMARY ----------------");

        int totalClasses;
        int attendedClasses;
        double attendancePercentage;
        String attendanceStatus;

        do {

            System.out.print("Enter total classes conducted: ");
            totalClasses = sc.nextInt();

            if (totalClasses < 1 || totalClasses > 300) {
                System.out.println("Invalid value");
            }

        } while (totalClasses < 1 || totalClasses > 300);

        do {

            System.out.print("Enter classes attended: ");
            attendedClasses = sc.nextInt();

            if (attendedClasses < 0 || attendedClasses > totalClasses) {
                System.out.println("Invalid attendance" + totalClasses);
            }

        } while (attendedClasses < 0 || attendedClasses > totalClasses);

        attendancePercentage
                = ((double) attendedClasses / totalClasses) * 100;

        attendanceStatus
                = attendancePercentage >= 75 ? "REGULAR" : "SHORTAGE";

        System.out.println("---------------- ASSIGNMENT SUMMARY ----------------");

        int assignmentEntries;

        do {

            System.out.print("How many assignment scores do you want to enter?");
            assignmentEntries = sc.nextInt();

            if (assignmentEntries < 1 || assignmentEntries > 10) {
                System.out.println("Invalid value");
            }

        } while (assignmentEntries < 1 || assignmentEntries > 10);

        int assignmentTotal = 0;
        int validAssignmentCount = 0;

        for (int i = 1; i <= assignmentEntries; i++) {

            System.out.print(
                    "Enter score for assignment " + i
                    + " (0-10, -1 to finish):"
            );

            int score = sc.nextInt();

            if (score == -1) {
                System.out.println("Assignment entry completed early.");
                break;
            }

            if (score < -1 || score > 10) {
                System.out.println("Invalid score for assignment " + i);
                continue;
            }

            assignmentTotal += score;
            validAssignmentCount++;

            System.out.println("Assignment score accepted.");
        }

        double assignmentAverage;

        if (validAssignmentCount > 0) {
            assignmentAverage
                    = (double) assignmentTotal / validAssignmentCount;
        } else {
            assignmentAverage = 0;
        }

        boolean assignmentCriteria
                = validAssignmentCount > 0
                && assignmentAverage >= 5;

        String assignmentStatus
                = assignmentCriteria
                        ? "SATISFACTORY"
                        : "NEEDS IMPROVEMENT";

        double scholarshipPercentage = 5;
        double scholarshipAmount
                = semesterFee * scholarshipPercentage / 100;

        double finalPayableFee
                = semesterFee - scholarshipAmount;

        double amountPaid;

        System.out.println("---------------- FEE SUMMARY ----------------");

        do {

            System.out.println("Enter amount paid:");
            amountPaid = sc.nextDouble();

            if (amountPaid < 0 || amountPaid > finalPayableFee) {
                System.out.println(
                        "Invalid amount: " + finalPayableFee
                );
            }

        } while (amountPaid < 0 || amountPaid > finalPayableFee);

        double feeBalance
                = finalPayableFee - amountPaid;

        String feeStatus
                = feeBalance == 0 ? "PAID" : "PENDING";

        boolean semesterCleared
                = academicCriteria
                && attendancePercentage >= 75
                && assignmentCriteria
                && feeBalance == 0;

        String clearanceStatus
                = semesterCleared
                        ? "CLEARED FOR NEXT SEMESTER"
                        : "NOT CLEARED FOR NEXT SEMESTER";

        System.out.println();
        System.out.println("========================================================");

        System.out.println("Student ID                 : " + ID);
        System.out.println("Student Name               : " + name);
        System.out.println("Age                        : " + age);
        System.out.println("Email                      : " + email);
        System.out.println("Course                     : " + courseName);
        System.out.println("Semester                   : " + semester);
        System.out.println("Career Goal                : " + careerGoal);

        System.out.println();

        System.out.println("---------------- ACADEMIC SUMMARY --------------------");

        System.out.println("Java Marks                 : " + mark1);
        System.out.println("SQL Marks                  : " + mark2);
        System.out.println("Web Technology Marks       : " + mark3);
        System.out.println("Aptitude Marks             : " + mark4);
        System.out.println("Communication Marks        : " + mark5);

        System.out.println(
                "Total Marks                : "
                + totalMarks + "/500"
        );

        System.out.printf(
                "Percentage                 : %.2f%%%n",
                percentage
        );

        System.out.println(
                "Academic Result            : "
                + (academicCriteria ? "PASSED" : "FAILED")
        );

        System.out.println("Grade                      : " + grade);

        System.out.println();

        System.out.println("---------------- ATTENDANCE SUMMARY ------------------");

        System.out.println(
                "Classes Conducted          : "
                + totalClasses
        );

        System.out.println(
                "Classes Attended           : "
                + attendedClasses
        );

        System.out.printf(
                "Attendance Percentage      : %.2f%%%n",
                attendancePercentage
        );

        System.out.println(
                "Attendance Status          : "
                + attendanceStatus
        );

        System.out.println();

        System.out.println("---------------- ASSIGNMENT SUMMARY ------------------");

        System.out.println(
                "Valid Assignments          : "
                + validAssignmentCount
        );

        System.out.println(
                "Assignment Total           : "
                + assignmentTotal
        );

        System.out.printf(
                "Assignment Average         : %.2f%n",
                assignmentAverage
        );

        System.out.println(
                "Assignment Status          : "
                + assignmentStatus
        );

        System.out.println();

        System.out.println("---------------- FEE SUMMARY -------------------------");

        System.out.printf(
                "Base Semester Fee          : ₹%.2f%n",
                semesterFee
        );

        System.out.printf(
                "Scholarship Percentage     : %.0f%%%n",
                scholarshipPercentage
        );

        System.out.printf(
                "Scholarship Amount         : ₹%.2f%n",
                scholarshipAmount
        );

        System.out.printf(
                "Final Payable Fee          : ₹%.2f%n",
                finalPayableFee
        );

        System.out.printf(
                "Amount Paid                : ₹%.2f%n",
                amountPaid
        );

        System.out.printf(
                "Fee Balance                : ₹%.2f%n",
                feeBalance
        );

        System.out.println(
                "Fee Status                 : "
                + feeStatus
        );

        System.out.println();

        System.out.println("---------------- FINAL STATUS ------------------------");

        System.out.println(
                "Semester Clearance         : "
                + clearanceStatus
        );

        System.out.println();

        System.out.println("---------------- FAILED CONDITIONS -------------------");

        boolean hasFailure = false;

        if (mark1 < 35) {
            System.out.println("- Java marks are below 35.");
            hasFailure = true;
        }
        if (mark2 < 35) {
            System.out.println("- SQL marks are below 35.");
            hasFailure = true;
        }
        if (mark3 < 35) {
            System.out.println("- Web Technology marks are below 35.");
            hasFailure = true;
        }

        if (mark4 < 35) {
            System.out.println("- Aptitude marks are below 35.");
            hasFailure = true;
        }

        if (mark5 < 35) {
            System.out.println("- Communication marks are below 35.");
            hasFailure = true;
        }

        if (percentage < 40) {
            System.out.println("- Overall percentage is below 40%.");
            hasFailure = true;
        }

        if (attendancePercentage < 75) {
            System.out.println("- Attendance is below 75%.");
            hasFailure = true;
        }

        if (validAssignmentCount == 0) {

            System.out.println(
                    "- No valid assignment scores were entered."
            );

            hasFailure = true;

        } else if (assignmentAverage < 5) {

            System.out.println(
                    "- Assignment average is below 5.00."
            );

            hasFailure = true;
        }

        if (feeBalance > 0) {
            System.out.println("- Fee balance is pending.");
            hasFailure = true;
        }

        if (!hasFailure) {
            System.out.println("None");
        }

        System.out.println();

        // ---------------- RECOMMENDATIONS ----------------
        System.out.println("---------------- RECOMMENDATIONS ---------------------");

        boolean recommendation = false;

        if (mark1 < 35) {
            System.out.println("- Improve Java performance.");
            recommendation = true;
        }

        if (mark2 < 35) {
            System.out.println("- Improve SQL performance.");
            recommendation = true;
        }

        if (mark3 < 35) {
            System.out.println("- Improve Web Technology performance.");
            recommendation = true;
        }

        if (mark4 < 35) {
            System.out.println("- Improve Aptitude performance.");
            recommendation = true;
        }

        if (mark5 < 35) {
            System.out.println("- Improve Communication performance.");
            recommendation = true;
        }

        if (percentage < 40) {
            System.out.println(
                    "- Improve overall academic performance."
            );
            recommendation = true;
        }

        if (attendancePercentage < 75) {
            System.out.println(
                    "- Attend classes regularly to improve attendance."
            );
            recommendation = true;
        }

        if (validAssignmentCount == 0
                || assignmentAverage < 5) {

            System.out.println(
                    "- Complete assignments regularly and improve the average."
            );

            recommendation = true;
        }

        if (feeBalance > 0) {
            System.out.println(
                    "- Pay the pending fee balance."
            );
            recommendation = true;
        }

        if (!recommendation) {
            System.out.println(
                    "- Maintain your current academic performance."
            );
        }

        System.out.println("========================================================");

        sc.close();
    }
}
