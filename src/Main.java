import com.example.app.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static List<Student> students=new ArrayList<>();
static List<Course> courses=new ArrayList<>();
static List<Instructor> instructors = new ArrayList<>();
static List<Lesson> lessons = new ArrayList<>();
static List<Assignment> assignments = new ArrayList<>();
static List<Submission> submissions = new ArrayList<>();
public void Display_All_Courses() {
    for (Course course : courses) {
        System.out.println("-------------------------------------------------------------------");
        System.out.println("Course Id: " + course.getCourse_Id());
        System.out.println("Course Name: " + course.getCourse_Name());
        System.out.println("Course Duration: " + course.getDuration());
        System.out.println("-------------------------------------------------------------------");
    }
}

public boolean findCourse(String id) {
    for (Course course : courses) {
        if (course.getCourse_Id().equals(id))
            return true;
    }
    return false;
}

        public void Display_Course_Details(String id) {
            for (Course course : courses) {
                if (course.getCourse_Id().equals(id)) {
                    System.out.println("Course Id: " + course.getCourse_Id());
                    System.out.println("Course Name: " + course.getCourse_Name());
                    System.out.println("Course Duration: " + course.getDuration());
                    System.out.println("Price : " + course.getPrice());
                }
            }
        }

        public boolean Student_Login(String id, String password) {
            for (Student std : students) {
                if (std.getStudent_Id().equals(id)) {
                    return std.getPassword().equals(password);
                }
            }
            return false;
        }

        public Student findStdId(String id) {
            for (Student std : students) {
                if (std.getStudent_Id().equals(id)) return std;
            }
            return null;
        }

        public void Login_page(String id) {
            Student std = findStdId(id);
            System.out.println("Welcome Back : " + std.getStudent_Id() + " " + std.getStudent_Name());
            Scanner scanner = new Scanner(System.in);
            Display_All_Courses();
            System.out.println("Enter your choice");
            System.out.println("1. Enroll New Course");
            System.out.println("2. View Enrolled Courses");
            System.out.println("3. View Certifications");
            System.out.println("4. Submit Assignment");
            System.out.println("5. View grades for assignment");
            System.out.println("6. Logout from my account");
            int choice = scanner.nextInt();
            do {
                switch (choice) {
                    case 1: {
                        System.out.println("Enter Course Id you need to enroll");
                        scanner.nextLine();
                        String course_id = scanner.nextLine();
                        if (findCourse(course_id)) {
                            Display_Course_Details(course_id);
                            System.out.println("Make Payment (Yes/No) :");
                            String pay_choice = scanner.nextLine();
                            if (pay_choice.equalsIgnoreCase("yes")) {
                                System.out.println("Payment Successfull");
                                Course course = findCourseDetails(id);
                                std.addCourse(course);
                            } else if (pay_choice.equalsIgnoreCase("no")) {
                                System.out.println("Exiting from enroll");
                            } else System.out.println("Enter valid choice");
                        } else System.out.println("Please enter a valid Course ID");
                        break;
                    }
                    case 2: {
                        std.Display_Enrolled_Courses();
                        break;
                    }
                    case 3: {
                        std.Display_Certificates();
                        break;
                    }
                    case 4: {
                        System.out.println("Enter the assignment ID for which you like to submit assignment: ");
                        scanner.nextLine();
                        String aid = scanner.nextLine();
                        if (findassignment(aid)) {
                            int sub = 1;
                            System.out.println("Enter you submission content: (Type END to finish it)");
                            scanner.nextLine();
                            String paragraph = "";
                            String line;
                            while (true) {
                                line = scanner.nextLine();
                                if (line.equals("END")) {
                                    break;
                                }
                                paragraph += line + "\n";
                            }
                            submissions.add(new Submission("SUB" + sub++, std.getStudent_Id(), aid, paragraph));
                            System.out.println("Submission is successfull");
                        } else System.out.println("Enter valid Assignment ID");
                        break;
                    }
                    case 5: {
                        boolean flag = false;
                        for (Submission submission : submissions) {
                            if (submission.getStudent_id().equals(id)) {
                                flag = true;
                                System.out.println("Submission ID: " + submission.getSubmission_Id());
                                System.out.println("Submission Content: " + submission.getContent());
                                if (submission.getGrade() == -1) System.out.println("Submission is not graded yet.");
                                else System.out.println("Grade: " + submission.getGrade());
                            }
                        }
                        if (!flag) System.out.println("No submissions are made yet");
                        break;
                    }
                    case 6: {
                        System.out.println("Logging out from student account.........");
                        return;
                    }
                }
                System.out.println("Enter your choice");
                System.out.println("1. Enroll New Course");
                System.out.println("2. View Enrolled Courses");
                System.out.println("3. View Certifications");
                System.out.println("4. Logout from my account");
                choice = scanner.nextInt();
            } while (choice != 6);
        }

        private boolean findassignment(String aid) {
            for (Assignment assignment : assignments) {
                if (assignment.getAssignment_Id().equals(aid)) return true;
            }
            return false;
        }

        private boolean Instructor_Login(String id, String password) {
            for (Instructor instructor : instructors) {
                if (instructor.getInst_Id().equals(id)) {
                    if (instructor.getPassword().equals(password)) return true;
                }
            }
            return false;
        }

        private void Instructor_Login_page(String id) {
            Instructor instructor = findInstructor(id);
            System.out.println("Welcome " + instructor.getInst_Name() + "/n Have a great day!");
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter your Choice: ");
            System.out.println("1. Add new Course");
            System.out.println("2. Delete a Course");
            System.out.println("3. Add a lesson to a Course");
            System.out.println("4. Delete a lesson ");
            System.out.println("5. Add new assignment");
            System.out.println("6. Delete assignment");
            System.out.println("7. Grade assignment");
            System.out.println("8. Logout from my account");
            int choice = scanner.nextInt();
            do {
                switch (choice) {
                    case 1: {
                        System.out.println("Enter Course ID make sure it is new: ");
                        scanner.nextLine();
                        String cid = scanner.nextLine();
                        System.out.println("Enter Course name: ");
                        scanner.nextLine();
                        String name = scanner.nextLine();
                        System.out.println("Enter the price of the course: ");
                        scanner.nextLine();
                        double price = scanner.nextDouble();
                        System.out.println("Enter course duration: ");
                        int duration = scanner.nextInt();
                        courses.add(new Course(cid, name, instructor, price, duration, 0));
                        System.out.println("Course added Successfully....");
                        break;
                    }
                    case 2: {
                        System.out.println("Enter the course ID to delete");
                        scanner.nextLine();
                        String cid = scanner.nextLine();
                        boolean flag = false;
                        for (Course course : courses) {
                            if (course.getCourse_Id().equals(cid)) {
                                courses.remove(course);
                                flag = true;
                            }
                        }
                        if (flag) System.out.println("Course deleted Successfully");
                        else System.out.println("No course found with " + cid);
                        break;
                    }
                    case 3: {
                        System.out.println("Enter the course ID for which you like to add a new lesson: ");
                        scanner.nextLine();
                        String cid = scanner.nextLine();
                        if (findCourse(id)) {
                            System.out.println("Enter lesson number: ");
                            scanner.nextLine();
                            String no = scanner.nextLine();
                            System.out.println("Enter lesson name: ");
                            scanner.nextLine();
                            String name = scanner.nextLine();
                            System.out.println("Enter lesson content: (Type END to complete)");
                            scanner.nextLine();
                            String paragraph = "";
                            String line;
                            while (true) {
                                line = scanner.nextLine();
                                if (line.equals("END")) {
                                    break;
                                }
                                paragraph += line + "\n";
                            }
                            Course course = findCourseDetails(id);
                            Lesson lesson = new Lesson(no, name, paragraph, course.getCourse_Id());
                            course.addLesson(lesson);
                        } else {
                            System.out.println("No course exists with this ID: " + cid + "/nTry entering a valid one.");
                        }
                        break;
                    }
                    case 4: {
                        System.out.println("Enter the course ID for which you like to delete a lesson: ");
                        scanner.nextLine();
                        String cid = scanner.nextLine();
                        if (findCourse(cid)) {
                            Course course = findCourseDetails(id);
                            System.out.println("Enter the lesson no that you want to delete: ");
                            scanner.nextLine();
                            String no = scanner.nextLine();
                            if (course.findLesson(no)) {
                                course.deleteLesson(no);
                                System.out.println("Lesson deleted successfully");
                            } else System.out.println("No lesson with this number exists");
                        } else System.out.println("No course with this ID exists");
                        break;
                    }
                    case 5: {
                        System.out.println("Enter the course ID for which you like to add a assignment: ");
                        scanner.nextLine();
                        String cid = scanner.nextLine();
                        if (findCourse(cid)) {
                            Course course = findCourseDetails(id);
                            System.out.println("Enter Assignment Id:");
                            scanner.nextLine();
                            String aid = scanner.nextLine();
                            System.out.println("Enter title: ");
                            scanner.nextLine();
                            String name = scanner.nextLine();
                            Assignment assignment = new Assignment(aid, course.getCourse_Id(), name);
                            course.addAssignment(assignment);
                            System.out.println("Assignment added successfully");
                        } else System.out.println("Enter valid course ID");
                        break;
                    }
                    case 6: {
                        System.out.println("Enter the course ID for which you like to delete a assignment: ");
                        scanner.nextLine();
                        String cid = scanner.nextLine();
                        if (findCourse(cid)) {
                            Course course = findCourseDetails(id);
                            System.out.println("Enter the lesson no that you want to assignment: ");
                            scanner.nextLine();
                            String no = scanner.nextLine();
                            if (course.findAssignment(no)) {
                                course.deleteAssignment(no);
                                System.out.println("Assignment deleted successfully");
                            } else System.out.println("No assignment with this number exists");
                        } else System.out.println("No course with this ID exists");
                        break;
                    }
                    case 7: {
                        for (Submission submission : submissions) {
                            System.out.println("Student ID: " + submission.getStudent_id());
                            System.out.println("Submission Content: " + submission.getContent());
                            System.out.println("Enter the grade for submission: ");
                            int grade = scanner.nextInt();
                            submission.setGrade(grade);
                            System.out.println(submission.getSubmission_Id() + " is graded successfully");
                        }
                    }
                    case 8: {
                        System.out.println("Logging out from your account.....!!!/nThank you for your service.");
                        break;
                    }
                }
                System.out.println("Enter your Choice: ");
                System.out.println("1. Add new Course");
                System.out.println("2. Delete a Course");
                System.out.println("3. Add a lesson to a Course");
                System.out.println("4. Delete a lesson ");
                System.out.println("5. Add new assignment");
                System.out.println("6. Grade Submissions");
                System.out.println("7. Logout from my account");
                choice = scanner.nextInt();
            } while (choice != 7);
        }

        private Instructor findInstructor(String id) {
            for (Instructor instructor : instructors) {
                if (instructor.getInst_Id().equals(id)) return instructor;
            }
            return null;
        }

        private Course findCourseDetails(String id) {
            for (Course course : courses) {
                if (course.getCourse_Id().equals(id)) return course;
            }
            return null;
        }

        private boolean findStudent(String sid) {
            for (Student student : students) {
                if (student.getStudent_Id().equals(sid)) return true;
            }
            return false;
        }

        public static void addLessonsForCourses() {
            int lessonCounter = 1;
            for (Course course : courses) {
                lessons.add(new Lesson("L" + lessonCounter++, "Introduction", "Overview of " + course.getCourse_Name(), course.getCourse_Id()));
                lessons.add(new Lesson("L" + lessonCounter++, "Core Concepts", "Basic concepts of " + course.getCourse_Name(), course.getCourse_Id()));
                lessons.add(new Lesson("L" + lessonCounter++, "Intermediate Topics", "Intermediate level topics in " + course.getCourse_Name(), course.getCourse_Id()));
                lessons.add(new Lesson("L" + lessonCounter++, "Advanced Topics", "Advanced concepts of " + course.getCourse_Name(), course.getCourse_Id()));
                lessons.add(new Lesson("L" + lessonCounter++, "Project / Case Study", "Practical implementation for " + course.getCourse_Name(), course.getCourse_Id()));
            }
        }

        public static void addAssignmentsForCourses() {
            int idCounter = 1;
            for (Course course : courses) {
                assignments.add(new Assignment("A" + idCounter++, course.getCourse_Id(), course.getCourse_Name() + " - Basics Assignment"));
                assignments.add(new Assignment("A" + idCounter++, course.getCourse_Id(), course.getCourse_Name() + " - Practice Assignment"));
                assignments.add(new Assignment("A" + idCounter++, course.getCourse_Id(), course.getCourse_Name() + " - Final Project"));
            }
        }

        void main() {
            instructors.add(new Instructor("I101", "John", "12345"));
            instructors.add(new Instructor("I102", "Priya", "54321"));
            instructors.add(new Instructor("I103", "Arun", "12354"));
            instructors.add(new Instructor("I104", "Meena", "32145"));
            instructors.add(new Instructor("I105", "David", "14325"));
            students.add(new Student("Nihitha", "S100", "nihitha@gmail", "12345678", "8908908907"));
            students.add(new Student("Farthima", "S101", "farthima@gmail", "87654321", "8908908097"));
            students.add(new Student("Abdul", "S102", "abdul@gmail", "12345876", "8908908970"));
            students.add(new Student("Rahman", "S103", "rahman@gmail", "32145678", "9808908907"));
            students.add(new Student("Priya", "S104", "priya@gmail", "123465478", "8908998007"));
            students.add(new Student("Stephen", "S105", "stephen@gmail", "12347658", "8809908907"));
            courses.add(new Course("C101", "Java Basics", instructors.get(0), 1999.0, 30, 0));
            courses.add(new Course("C102", "Advanced Java", instructors.get(1), 2499.0, 40, 0));
            courses.add(new Course("C103", "Spring Boot", instructors.get(2), 2999.0, 35, 0));
            courses.add(new Course("C104", "Hibernate", instructors.get(3), 1999.0, 25, 0));
            courses.add(new Course("C105", "Data Structures", instructors.get(4), 1499.0, 45, 0));
            courses.add(new Course("C106", "Algorithms", instructors.get(1), 1799.0, 50, 0));
            courses.add(new Course("C107", "Python Basics", instructors.get(2), 1299.0, 30, 0));
            courses.add(new Course("C108", "Advanced Python", instructors.get(3), 1899.0, 35, 0));
            courses.add(new Course("C109", "Machine Learning", instructors.get(0), 3999.0, 60, 0));
            courses.add(new Course("C110", "Deep Learning", instructors.get(4), 4499.0, 70, 0));
            courses.add(new Course("C111", "SQL Fundamentals", instructors.get(0), 999.0, 20, 0));
            courses.add(new Course("C112", "MySQL Advanced", instructors.get(0), 1499.0, 25, 0));
            courses.add(new Course("C113", "Web Development", instructors.get(0), 2999.0, 45, 0));
            courses.add(new Course("C114", "HTML & CSS", instructors.get(1), 799.0, 15, 0));
            courses.add(new Course("C115", "JavaScript", instructors.get(4), 1299.0, 25, 0));
            courses.add(new Course("C116", "React JS", instructors.get(3), 2499.0, 40, 0));
            courses.add(new Course("C117", "Node JS", instructors.get(0), 2299.0, 35, 0));
            courses.add(new Course("C118", "Cloud Basics", instructors.get(2), 1999.0, 30, 0));
            courses.add(new Course("C119", "AWS Fundamentals", instructors.get(4), 3499.0, 50, 0));
            courses.add(new Course("C120", "DevOps", instructors.get(1), 3799.0, 55, 0));
            addLessonsForCourses();
            addAssignmentsForCourses();
            for (Lesson l : lessons) {
                for (Course c : courses) {
                    if (c.getCourse_Id().equals(l.getLesson_no())) {
                        c.addLesson(l);
                        break;
                    }
                }
            }
            for (Assignment a : assignments) {
                for (Course c : courses) {
                    if (c.getCourse_Id().equals(a.getCourse())) {
                        c.addAssignment(a);
                        break;
                    }
                }
            }
            Scanner scanner = new Scanner(System.in);
            System.out.println("Welcome to Online Learning Platform ");
            System.out.println("Please select your login type: ");
            System.out.println("1. Login as a Student");
            System.out.println("2. Login as a Instructor");
            System.out.println("3. Register as a New Student");
            int choice = scanner.nextInt();
            do {
                switch (choice) {
                    case 1: {
                        System.out.println("Enter Student ID: ");
                        scanner.nextLine();
                        String id = scanner.nextLine();
                        System.out.println("Enter Your Password: ");
                        String password = scanner.nextLine();
                        if (Student_Login(id, password)) {
                            System.out.println("Login Successfull");
                            Login_page(id);
                        } else {
                            System.out.println("Login Credentials invalid please try again");
                        }
                        break;
                    }
                    case 2: {
                        System.out.println("Enter Instructor ID: ");
                        scanner.nextLine();
                        String id = scanner.nextLine();
                        System.out.println("Enter Your Password: ");
                        String password = scanner.nextLine();
                        if (Instructor_Login(id, password)) {
                            System.out.println("Login Successfull");
                            Instructor_Login_page(id);
                        } else System.out.println("Invalid login credentials");
                        break;
                    }
                    case 3: {
                        System.out.println("Enter your student ID: ");
                        scanner.nextLine();
                        String sid = scanner.nextLine();
                        if (!findStudent(sid)) {
                            System.out.println("Enter your name: ");
                            scanner.nextLine();
                            String name = scanner.nextLine();
                            System.out.println("Enter your emailId: ");
                            scanner.nextLine();
                            String email = scanner.nextLine();
                            System.out.println("Enter your phone number");
                            scanner.nextLine();
                            String phone = scanner.nextLine();
                            System.out.println("Enter your password");
                            scanner.nextLine();
                            String password = scanner.nextLine();
                            students.add(new Student(sid, name, email, password, phone));
                        } else System.out.println("Student with this ID already exists ");
                        break;
                    }
                    case 4: {
                        System.out.println("Thank you for visiting our platform");
                        break;
                    }
                }
                System.out.println("Welcome to Online Learning Platform ");
                System.out.println("Please select your login type: ");
                System.out.println("1. Login as a Student");
                System.out.println("2. Login as a Instructor");
                System.out.println("3. Register as a New Student");
                choice = scanner.nextInt();
            } while (choice != 4);
        }