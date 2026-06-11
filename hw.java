// class ifstate {
//     public static void main(String args[]) {
//         int a = 18;
//         int b = 20;
//         if (a > b) {
//             System.out.print("a is greater then b " + 18);

//         }
//         System.out.print("b is greater than a  " + 20);
//     }
// }
class grade {
    public static void main(String args[]) {
        int marks = 70;
        if (marks >= 90) {
            System.out.print("grade A");
        } else if (marks < 90 && marks >= 60) {
            System.out.print("Grade B");
        } else {
            System.out.print("grade C");
        }
    }
}
