
import java.util.*;

public class main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int again;

        do {

            System.out.println("========================================================");
            System.out.println("                 STUDENT SEMESTER REPORT");
            System.out.println("========================================================");

            // ---------------- STUDENT DETAILS ----------------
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

            System.out.print("Enter email: ");
            String email = sc.next();

            // ---------------- COURSE ----------------
            int choice;
            String courseName = "";
            double semesterFee = 0;

            do {

                System.out.println("1. BCA");
                System.out.println("2. BSC");
                System.out.println("3. B.E/B.Tech");
                System.out.println("4. MCA");
                System.out.println("5. Other");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        courseName = "BCA";
                        semesterFee = 35000;
                        break;

                    case 2:
                        courseName = "B.Sc Computer Science";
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
                }

            } while (choice < 1 || choice > 5);

            // ---------------- SEMESTER ----------------
            int semester;

            do {

                System.out.print("Enter the semester: ");
                semester = sc.nextInt();

                if (semester < 1 || semester > 8) {
                    System.out.println("Invalid semester");
                }

            } while (semester < 1 || semester > 8);

            sc.nextLine();

            // ---------------- CAREER GOAL ----------------
            System.out.print("Enter your Career Goal: ");
            String careerGoal = sc.nextLine();

            // ========================================================
            //                    ACADEMIC SUMMARY
            // ========================================================
            System.out.println("---------------- ACADEMIC SUMMARY --------------------");

            int mark1;
            int mark2;
            int mark3;
            int mark4;
            int mark5;

            // Java
            do {
                System.out.print("Enter Java marks: ");
                mark1 = sc.nextInt();

                if (mark1 < 0 || mark1 > 100) {
                    System.out.println("Invalid marks");
                }

            } while (mark1 < 0 || mark1 > 100);

            // SQL
            do {
                System.out.print("Enter SQL marks: ");
                mark2 = sc.nextInt();

                if (mark2 < 0 || mark2 > 100) {
                    System.out.println("Invalid marks");
                }

            } while (mark2 < 0 || mark2 > 100);

            // Web Technology
            do {
                System.out.print("Enter Web Technology marks: ");
                mark3 = sc.nextInt();

                if (mark3 < 0 || mark3 > 100) {
                    System.out.println("Invalid marks");
                }

            } while (mark3 < 0 || mark3 > 100);

            // Aptitude
            do {
                System.out.print("Enter Aptitude marks: ");
                mark4 = sc.nextInt();

                if (mark4 < 0 || mark4 > 100) {
                    System.out.println("Invalid marks");
                }

            } while (mark4 < 0 || mark4 > 100);

            // Communication
            do {
                System.out.print("Enter Communication marks: ");
                mark5 = sc.nextInt();

                if (mark5 < 0 || mark5 > 100) {
                    System.out.println("Invalid marks");
                }

            } while (mark5 < 0 || mark5 > 100);

            // ---------------- MARK CALCULATION ----------------
            int totalMarks = mark1 + mark2 + mark3 + mark4 + mark5;

            double percentage = (double) totalMarks / 5;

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

            // ========================================================
            //                    ATTENDANCE SUMMARY
            // ========================================================
            System.out.println("---------------- ATTENDANCE SUMMARY ------------------");

            int totalClasses;
            int attendedClasses;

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

                if (attendedClasses < 0
                        || attendedClasses > totalClasses) {

                    System.out.println("Invalid value");
                }

            } while (attendedClasses < 0
                    || attendedClasses > totalClasses);

            double attendancePercentage
                    = ((double) attendedClasses / totalClasses) * 100;

            String attendanceStatus
                    = attendancePercentage >= 75
                            ? "REGULAR"
                            : "SHORTAGE";

            // ========================================================
            //                    ASSIGNMENT SUMMARY
            // ========================================================
            System.out.println("---------------- ASSIGNMENT SUMMARY ------------------");

            int assignmentEntries;

            do {

                System.out.print("Enter number of assignment entries: ");
                assignmentEntries = sc.nextInt();

                if (assignmentEntries < 1
                        || assignmentEntries > 10) {

                    System.out.println("Invalid value");
                }

            } while (assignmentEntries < 1
                    || assignmentEntries > 10);

            int assignmentTotal = 0;
            int validAssignmentCount = 0;

            for (int i = 1; i <= assignmentEntries; i++) {

                System.out.print(
                        "Enter assignment " + i
                        + " score (0-10, -1 to finish): ");

                int score = sc.nextInt();

                if (score == -1) {

                    System.out.println(
                            "Assignment entry completed early.");

                    break;
                }

                if (score < -1 || score > 10) {

                    System.out.println(
                            "Invalid score. Entry skipped.");

                    continue;
                }

                assignmentTotal += score;
                validAssignmentCount++;
            }

            double assignmentAverage;

            if (validAssignmentCount > 0) {

                assignmentAverage
                        = (double) assignmentTotal
                        / validAssignmentCount;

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

            // ========================================================
            //                    SCHOLARSHIP
            // ========================================================
            double scholarshipPercentage;

            if (academicCriteria
                    && percentage >= 85
                    && attendancePercentage >= 85) {

                scholarshipPercentage = 10;

            } else if (academicCriteria
                    && percentage >= 75
                    && attendancePercentage >= 75) {

                scholarshipPercentage = 5;

            } else {

                scholarshipPercentage = 0;
            }

            double scholarshipAmount
                    = semesterFee * scholarshipPercentage / 100;

            double finalPayableFee
                    = semesterFee - scholarshipAmount;

            // ========================================================
            //                    FEE SUMMARY
            // ========================================================
            System.out.println("---------------- FEE SUMMARY -------------------------");

            double amountPaid;

            do {

                System.out.print("Enter amount paid: ");
                amountPaid = sc.nextDouble();

                if (amountPaid < 0
                        || amountPaid > finalPayableFee) {

                    System.out.println("Invalid amount");
                }

            } while (amountPaid < 0
                    || amountPaid > finalPayableFee);

            double feeBalance
                    = finalPayableFee - amountPaid;

            String feeStatus
                    = feeBalance == 0
                            ? "PAID"
                            : "PENDING";

            // ========================================================
            //                    FINAL STATUS
            // ========================================================
            boolean finalClearance
                    = academicCriteria
                    && attendancePercentage >= 75
                    && assignmentCriteria
                    && feeBalance == 0;

            String clearanceStatus
                    = finalClearance
                            ? "CLEARED FOR NEXT SEMESTER"
                            : "ACTION REQUIRED";

            // ========================================================
            //                    COMPLETE REPORT
            // ========================================================
            System.out.println();
            System.out.println("========================================================");
            System.out.println("                 STUDENT SEMESTER REPORT");
            System.out.println("========================================================");

            System.out.printf("%-27s: %s%n",
                    "Student ID", ID);

            System.out.printf("%-27s: %s%n",
                    "Student Name", name);

            System.out.printf("%-27s: %d%n",
                    "Age", age);

            System.out.printf("%-27s: %s%n",
                    "Email", email);

            System.out.printf("%-27s: %s%n",
                    "Course", courseName);

            System.out.printf("%-27s: %d%n",
                    "Semester", semester);

            System.out.printf("%-27s: %s%n",
                    "Career Goal", careerGoal);

            System.out.println("---------------- ACADEMIC SUMMARY --------------------");

            System.out.printf("%-27s: %d%n",
                    "Java Marks", mark1);

            System.out.printf("%-27s: %d%n",
                    "SQL Marks", mark2);

            System.out.printf("%-27s: %d%n",
                    "Web Technology Marks", mark3);

            System.out.printf("%-27s: %d%n",
                    "Aptitude Marks", mark4);

            System.out.printf("%-27s: %d%n",
                    "Communication Marks", mark5);

            System.out.printf("%-27s: %d/500%n",
                    "Total Marks", totalMarks);

            System.out.printf("%-27s: %.2f%%%n",
                    "Percentage", percentage);

            System.out.printf("%-27s: %s%n",
                    "Academic Result",
                    academicCriteria ? "PASSED" : "FAILED");

            System.out.printf("%-27s: %s%n",
                    "Grade", grade);

            System.out.println("---------------- ATTENDANCE SUMMARY ------------------");

            System.out.printf("%-27s: %d%n",
                    "Classes Conducted", totalClasses);

            System.out.printf("%-27s: %d%n",
                    "Classes Attended", attendedClasses);

            System.out.printf("%-27s: %.2f%%%n",
                    "Attendance Percentage",
                    attendancePercentage);

            System.out.printf("%-27s: %s%n",
                    "Attendance Status",
                    attendanceStatus);

            System.out.println("---------------- ASSIGNMENT SUMMARY ------------------");

            System.out.printf("%-27s: %d%n",
                    "Valid Assignments",
                    validAssignmentCount);

            System.out.printf("%-27s: %d%n",
                    "Assignment Total",
                    assignmentTotal);

            System.out.printf("%-27s: %.2f%n",
                    "Assignment Average",
                    assignmentAverage);

            System.out.printf("%-27s: %s%n",
                    "Assignment Status",
                    assignmentStatus);

            System.out.println("---------------- FEE SUMMARY -------------------------");

            System.out.printf("%-27s: ₹%.2f%n",
                    "Base Semester Fee",
                    semesterFee);

            System.out.printf("%-27s: %.0f%%%n",
                    "Scholarship Percentage",
                    scholarshipPercentage);

            System.out.printf("%-27s: ₹%.2f%n",
                    "Scholarship Amount",
                    scholarshipAmount);

            System.out.printf("%-27s: ₹%.2f%n",
                    "Final Payable Fee",
                    finalPayableFee);

            System.out.printf("%-27s: ₹%.2f%n",
                    "Amount Paid",
                    amountPaid);

            System.out.printf("%-27s: ₹%.2f%n",
                    "Fee Balance",
                    feeBalance);

            System.out.printf("%-27s: %s%n",
                    "Fee Status",
                    feeStatus);

            System.out.println("---------------- FINAL STATUS ------------------------");

            System.out.printf("%-27s: %s%n",
                    "Semester Clearance",
                    clearanceStatus);

            System.out.println("---------------- FAILED CONDITIONS -------------------");

            boolean hasFailure = false;

            if (mark1 < 35) {
                System.out.println("- Java marks below 35");
                hasFailure = true;
            }

            if (mark2 < 35) {
                System.out.println("- SQL marks below 35");
                hasFailure = true;
            }

            if (mark3 < 35) {
                System.out.println("- Web Technology marks below 35");
                hasFailure = true;
            }

            if (mark4 < 35) {
                System.out.println("- Aptitude marks below 35");
                hasFailure = true;
            }

            if (mark5 < 35) {
                System.out.println("- Communication marks below 35");
                hasFailure = true;
            }

            if (percentage < 40) {
                System.out.println("- Percentage below 40%");
                hasFailure = true;
            }

            if (attendancePercentage < 75) {
                System.out.println("- Attendance below 75%");
                hasFailure = true;
            }

            if (validAssignmentCount == 0) {
                System.out.println("- No valid assignments");
                hasFailure = true;
            } else if (assignmentAverage < 5) {
                System.out.println("- Assignment average below 5");
                hasFailure = true;
            }

            if (feeBalance > 0) {
                System.out.println("- Fee payment is pending");
                hasFailure = true;
            }

            if (!hasFailure) {
                System.out.println("None");
            }

            System.out.println("---------------- RECOMMENDATIONS ---------------------");

            boolean recommendation = false;

            if (mark1 < 35) {
                System.out.println(
                        "- Improve Java performance.");
                recommendation = true;
            }

            if (mark2 < 35) {
                System.out.println(
                        "- Improve SQL performance.");
                recommendation = true;
            }

            if (mark3 < 35) {
                System.out.println(
                        "- Improve Web Technology performance.");
                recommendation = true;
            }

            if (mark4 < 35) {
                System.out.println(
                        "- Improve Aptitude performance.");
                recommendation = true;
            }

            if (mark5 < 35) {
                System.out.println(
                        "- Improve Communication performance.");
                recommendation = true;
            }

            if (percentage < 40) {
                System.out.println(
                        "- Improve overall academic performance.");
                recommendation = true;
            }

            if (attendancePercentage < 75) {
                System.out.println(
                        "- Attend classes regularly.");
                recommendation = true;
            }

            if (validAssignmentCount == 0
                    || assignmentAverage < 5) {

                System.out.println(
                        "- Complete assignments regularly.");
                recommendation = true;
            }

            if (feeBalance > 0) {
                System.out.println(
                        "- Pay the pending fee balance.");
                recommendation = true;
            }

            if (!recommendation) {
                System.out.println("None");
            }

            System.out.println("========================================================");

            // ---------------- ANOTHER STUDENT ----------------
            System.out.print("Do you want to process another student? (1 = Yes, 0 = No): ");
            again = sc.nextInt();
            sc.nextLine();

            while (again != 0 && again != 1) {

                System.out.print("Invalid choice. Enter 1 or 0: ");
                again = sc.nextInt();
                sc.nextLine();
            }

        } while (again == 1);

        System.out.println("Thank you. Student processing completed.");

        sc.close();
    }
}
