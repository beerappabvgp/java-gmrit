public class Arrays {
    public static void main(String[] args) {
        int[] marks = {1,24,45,56,67};
        System.out.println("marks: " + marks);
        int[] marks_copy = marks;
        System.out.println("marks_copy: " + marks_copy);
        marks_copy[2] = 9999;
        System.out.println("marks[2]: " + marks[2]);
        System.out.println("marks_copy[2]: " + marks_copy[2]);

        int[][] arr = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int[][] arr_copy = arr;
        arr[0][1] = 999;
        System.out.println("arr[0][1]: " + arr[0][1]);
        System.out.println("arr_copy[0][1]: " + arr_copy[0][1]);


        System.out.println("arr[0][0]" + arr[0][0]);
        System.out.println("arr[1][2]" + arr[1][2]);

        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }


        // // reading the data
        // System.out.println("marks[1]: " + marks[1]);
        // // update
        // marks[2] = 2000;
        // System.out.println("marks[2]: " + marks[2]);
        // System.out.println("Before deleting : ");
        //  for (int i = 0; i < marks.length; i++) {
        //     System.out.println(marks[i]);
        // }
        // // delete
        // int deleteIndex = 3;
        // for(int i = deleteIndex; i < marks.length - 1; i++){
        //     marks[i] = marks[i+1];
        // } 
        // System.out.println("After deleting .....");
        // for (int i = 0; i < marks.length; i++) {
        //     System.out.println(marks[i]);
        // }
    }
}