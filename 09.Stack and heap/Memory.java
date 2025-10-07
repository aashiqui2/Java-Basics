import java.util.Arrays;

public class Memory {
    public static void main(String[] args) {
        // int[] zig=new int[4];
        // int zag[]=zig;
        // zag[1]=5;
        // System.out.println(Arrays.toString(zag));
        // System.out.println(Arrays.toString(zig));
        // System.out.println(zag);
        // System.out.println(zig);

        // int[] zig=new int[4];//0 5 0 0
        // int[] zag=zig;
        // zag[1]=5;
        // zag=new int[4]; //0 0 9 0
        // zag[2]=9;
        // System.out.println(Arrays.toString(zig));//0 5 0 0
        // System.out.println(Arrays.toString(zag));//0 0 9 0

        int[] zig = new int[4];//0 2 0 0
        zig[1]=2;
        int[] zag = { 1, 2, 3, 4 };
        zag[1]=5;
        System.out.println(Arrays.toString(zig));//0 2 0 0
        System.out.println(Arrays.toString(zag));//1 5 3 4
    }

}