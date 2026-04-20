public class FunWith2DArrays {
    public static int totalElements(int[][] list){
        int counter = 0;
        for(int i = 0; i<list.length; i++){
            for(int j = 0; j<list[i].length; j++){
                counter++;
            }
        }
        return counter;
    }
    public static void fourCorners(String[][] list){
        System.out.println(list[0][0]);
        System.out.println(list[0][list[0].length-1]);
        System.out.println(list[list.length-1][0]);
        System.out.println(list[list.length-1][list[list.length-1].length-1]);
    }
}
