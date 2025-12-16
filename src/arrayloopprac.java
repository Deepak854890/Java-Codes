public class arrayloopprac {
    public static void main() {
        int array[]={4,3,6,9,0};
        int small=array[0];
        for(int i=1; i<array.length;i++)
        {
            if(array[i]<small)
            {
                small=array[i];
            }
        }System.out.println(small);

    }
}
