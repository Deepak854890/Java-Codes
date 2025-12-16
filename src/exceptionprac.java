public class exceptionprac
{
    public static void main(String[] args)
    {
        int[]array={1,3,4,7};
        try
        {
            System.out.println(array[5]);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        }
    }
