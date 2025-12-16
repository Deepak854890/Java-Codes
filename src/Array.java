public class Array
{
    public static void main(String [] args)
    {
        int array[]={3,8,7,4,6};
        for(int i=0; i<array.length;i++)
        {
            System.out.println(array[i]);
            array[1]=9;                   //To modify the array
        }
    }
}
