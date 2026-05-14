package Oops;

public class ConstructorUse {

    public static void printDetail(Students s){

        System.out.println("Student name: " + s.name);
        System.out.println("Roll No: " + s.rollNo);

        System.out.print("Marks: ");
        for (int m : s.marks){
            System.out.print(m + " ");
        }
        System.out.println();
    }

  static void main(String[] args) {

        Students s1 = new Students("Raghav", 44, new int[]{66, 96, 36, 86, 56});
        Students s2 = new Students("Neeta", 12, new int[]{89, 78, 90, 92, 88});

        printDetail(s1);
        printDetail(s2);
    }
}

class Students {
    String name;
    int rollNo;
    int[] marks;

    Students(String name, int rollNo, int[] marks){
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
}
