class outer{
    private class inner {
        public void innermethod() {
            System.out.println("Inner method");
        }
    }
        void details() {
            inner obj = new inner();  //accessed inside inner class
            obj.innermethod();
        }
    }
    public class innerclass {
        public static void main(String[]args){
            outer obj=new outer();
            obj.details();
        }
            }
