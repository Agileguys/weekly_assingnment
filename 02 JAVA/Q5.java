public class Q5 {
    public static void main(String[] args) {
        int pens = 14;
        int students = 3;
        int pensPerStudent = pens / students;
        int remainingPens = pens % students;
        System.out.println("The Pen per student is " + pensPerStudent + " and the remaining pens not distributed is " + remainingPens);
    }
}