
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    ArrayList<Student> a=new ArrayList<>();
    int option=0;
    do{
        System.out.println("*****Student Information System*****");
        System.out.println("1. Add student ");
        System.out.println("2. View students ");
        System.out.println("3. Update student ");
        System.out.println("4. Delete student ");
        System.out.println("5. Search student ");
        System.out.println("6. Exit");
        System.out.println("Enter your choice");
        if(!s.hasNextInt()) {
            System.out.println("Invalid input. Enter a number");
            s.nextLine();
            continue;
        }
        option=s.nextInt();
        s.nextLine();
        switch(option){

            case 1:{
                Student ob=new Student();
                System.out.println("Enter the Student Details");

                System.out.println("Student ID");
                String id = s.nextLine();

                boolean exist = false;
                for (Student st : a) {
                    if (st.getStudentId().equals(id)) {
                        exist = true;
                        break;
                    }
                }

                if (exist) {
                    System.out.println("Id " + id + " is already available");
                    break;
                }

                ob.setStudentId(id);

                System.out.println("Name");
                String name=s.nextLine();
                ob.setName(name);

                System.out.println("Age");
                boolean valid=false;
                while(!valid){
                    if(s.hasNextInt()){
                        int age=s.nextInt();
                        s.nextLine();
                        if(age<=0) System.out.println("Age should be positive");
                        else {
                            valid = true;
                            ob.setAge(age);
                        }
                    }
                    else{
                        System.out.println("Invalid input. Enter a number");
                        s.nextLine();
                    }
                }

                System.out.println("Grade (0 to 100):");
                boolean valid1 = false;
                while (!valid1) {
                    if (s.hasNextDouble()) {
                        double grade = s.nextDouble();
                        s.nextLine();

                        if (!ob.setGrade(grade)) {
                            System.out.println("Grade must be between 0 and 100");
                        } else {
                            valid1 = true;
                        }
                    } else {
                        System.out.println("Invalid input. Enter grade as number");
                        s.nextLine();
                    }
                }





                System.out.println("Contact");
                String contact=s.nextLine();
                ob.setContact(contact);

                a.add(ob);
                System.out.println("Student added successfully");
                break;
            }
            case 2:{
                if(a.isEmpty()) System.out.println("No student record found");
                else{
                    System.out.printf("%-15s %-20s %-5s %-7s %-15s%n",
                            "StudentID", "Name", "Age", "Grade", "Contact");

                    System.out.println("-------------------------------------------------------");
                    for(Student st:a){
                        System.out.printf("%-15s %-20s %-5d %-7s %-15s%n",
                                st.getStudentId(),
                                st.getName(),
                                st.getAge(),
                                st.getGrade(),
                                st.getContact());
                    }
                }
                break;
            }
            case 3:{
                if(a.isEmpty()) {
                    System.out.println("No student record found");
                    break;
                }
                System.out.println("Enter student id to update. Enter 0 to cancel the updation");
                String id=s.nextLine();
                if(id.equals("0")){
                    System.out.println("Updation canceled");
                    break;
                }
                Student found=null;
                for(Student st:a) {
                    if (st.getStudentId().equals(id)) {
                        found = st;
                        break;
                    }
                }

                    if (found == null) {
                        System.out.println("No student id found");
                        break;
                    }
                    int op=0;
                    do {
                        System.out.println("What you gonna update?");
                        System.out.println("1. Student Name ");
                        System.out.println("2. Student Age ");
                        System.out.println("3. Student Grade ");
                        System.out.println("4. Student Contact ");
                        System.out.println("5. Exit");
                        System.out.println("Enter your choice");
                        if(!s.hasNextInt()){
                            System.out.println("Invalid input. Enter a number");
                            s.nextLine();
                            continue;
                        }
                        op = s.nextInt();
                        s.nextLine();
                        switch (op) {
                            case 1: {
                                System.out.println("Enter new name");
                                String name2 = s.nextLine();
                                found.setName(name2);
                                System.out.println("Name updated");
                                break;
                            }
                            case 2: {
                                System.out.println("Enter new age");
                                boolean valid = false;
                                while (!valid) {
                                    if (s.hasNextInt()) {
                                        int age2 = s.nextInt();
                                        s.nextLine();
                                        if (age2 <= 0) System.out.println("Age should be positive");
                                        else {
                                            valid = true;
                                            found.setAge(age2);
                                            System.out.println("Age updated");
                                        }
                                    } else {
                                        System.out.println("Invalid input. Enter a number");
                                        s.nextLine();
                                    }
                                }
                                break;
                            }
                            case 3: {
                                System.out.println("Enter new grade (0 to 100):");
                                boolean valid1 = false;

                                while (!valid1) {
                                    if (s.hasNextDouble()) {
                                        double grade = s.nextDouble();
                                        s.nextLine();

                                        if (!found.setGrade(grade)) {
                                            System.out.println("Grade must be between 0 and 100");
                                        } else {
                                            valid1 = true;
                                            System.out.println("Grade updated");
                                        }
                                    } else {
                                        System.out.println("Invalid input. Enter grade as number");
                                        s.nextLine();
                                    }
                                }
                                break;
                            }

                            case 4: {
                                System.out.println("Enter new contact");
                                String contact = s.nextLine();
                                found.setContact(contact);
                                System.out.println("Contact updated");
                                break;
                            }
                            case 5: {
                                System.out.println("Exiting update...");
                                break;
                            }
                            default: {
                                System.out.println("Invalid option");
                                break;
                            }
                        }
                    } while (op != 5);
                break;
            }
            case 4:{
                if(a.isEmpty()) {
                    System.out.println("No student record found");
                    break;
                }
                System.out.println("Enter student id to delete. Enter 0 to cancel the deletion");
                String id=s.nextLine();
                if(id.equals("0")){
                    System.out.println("Deletion canceled");
                    break;
                }
                Student found=null;
                for(Student st:a) {
                    if (st.getStudentId().equals(id)) {
                        found = st;
                        break;
                    }
                }

                if (found == null) {
                    System.out.println("No student id found");
                    break;
                }
                System.out.println("Are you sure you want to delete id:"+" "+id+" "+"yes/no");
                String ans=s.nextLine().trim().toLowerCase();
                if(ans.equals("yes")){
                    a.remove(found);
                    System.out.println("Deleted successfully");
                }
                else System.out.println("Cancel the deletion");
                break;
            }
            case 5: {
                if (a.isEmpty()) {
                    System.out.println("No student record found");
                    break;
                }
                int op2=0;
                do {
                    System.out.println("How you gonna search?");
                    System.out.println("1. By Student Id ");
                    System.out.println("2. By Student Name ");
                    System.out.println("3. Exit");
                    System.out.println("Enter your choice");
                    if(!s.hasNextInt()){
                        System.out.println("Invalid input. Enter a number");
                        s.nextLine();
                        continue;
                    }
                    op2 = s.nextInt();
                    s.nextLine();
                    switch(op2) {
                        case 1: {
                            System.out.println("Enter student id to search. Enter 0 to cancel the search");
                            String id = s.nextLine();
                            if (id.equals("0")) {
                                System.out.println("Search ended");
                                break;
                            }
                            Student found = null;
                            for (Student st : a) {
                                if (st.getStudentId().equals(id)) {
                                    found = st;
                                    break;
                                }
                            }

                            if (found == null) {
                                System.out.println("No student id found");
                                break;
                            }
                            else {
                                System.out.println("Student detail");
                                System.out.println("Student ID:" + " " + found.getStudentId());
                                System.out.println("Student Name:" + " " + found.getName());
                                System.out.println("Student Age:" + " " + found.getAge());
                                System.out.println("Student Grade:" + " " + found.getGrade());
                                System.out.println("Student Contact:" + " " + found.getContact());
                            }
                            break;

                        }
                        case 2: {
                            System.out.println("Enter student name to search. Enter finish to cancel the search");
                            String name3 = s.nextLine();
                            if (name3.equals("finish")) {
                                System.out.println("Search ended");
                                break;
                            }
                            boolean found=false;
                            for (Student st : a) {
                                if (st.getName().equalsIgnoreCase(name3)) {
                                    found = true;
                                    System.out.println("Student ID:" + " " + st.getStudentId());
                                    System.out.println("Student Name:" + " " + st.getName());
                                    System.out.println("Student Age:" + " " + st.getAge());
                                    System.out.println("Student Grade:" + " " + st.getGrade());
                                    System.out.println("Student Contact:" + " " + st.getContact());
                                }
                            }

                            if (!found) {
                                System.out.println("No student name found");
                            }

                            break;
                        }
                        case 3: {
                            System.out.println("Exiting the search");
                            break;
                        }
                        default: {
                            System.out.println("Invalid option");
                            break;
                        }
                    }

                }while(op2!=3);
                break;
            }
            case 6: {
                System.out.println("Exiting the student information system");
                break;
            }
            default: {
                System.out.println("Invalid option");
                break;
            }
        }
    }while(option!=6);

    }
}