public class arrayloop {
    public static void main(String[] args) {
        int array[]={6,4,3,5,9};
        int large=array[0];
        for(int i=1;i<array.length;i++)
        {
            if(array[i]>large)
            {
                large=array[i];
            }
        }
        System.out.println("The largest number is:"+large);
    }
}
