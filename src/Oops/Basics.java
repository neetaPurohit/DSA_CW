package Oops;

public class Basics {
//    public static void printDetail(Student a){
//        a.name = "Raghav";
//        a.rollNo = 44;
//        a.marks = new int[5];
//        a.marks[0] = 66;
//        a.marks[1] = 96;
//        a.marks[2] = 36;
//        a.marks[3] = 86;
//        a.marks[4] = 56;
//
////        printing
//        System.out.println("student name is: " + a.name);
//        System.out.println("student roll no. " + a.rollNo);
//        System.out.print("Students marks are: ");
//        for (int arr : a.marks){
//            System.out.print(arr +" ");
//        }
//        System.out.println();
//    }


public static void printDetail(Student s){
    System.out.println("Student name is: " + s.name);
    System.out.println("Student rollNo is: "+ s.rollNo);
    System.out.print("marks: ");
    for (int arr : s.marks){
        System.out.print(arr + " ");
    }
    System.out.println();
}

    static void main(String[] args) {
        Student a = new Student();
        a.name = "raghav";
        a.rollNo = 66;
        a.marks = new int[]{33,44,55,72,73,23};

        Student b = new Student();
        b.name = "nirmal";
        b.rollNo = 45;
        b.marks = new int[]{34,55,62,98,23,53};

        System.out.println();
        printDetail(a);
        System.out.println();
        printDetail(b);
    }
}


class Student{
    String name;
    int rollNo;
    int[] marks;
}