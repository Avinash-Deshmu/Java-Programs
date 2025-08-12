class add {
    private Number x, y;

    void setval(number x, number y) {
        this.x = x;
        this.y = y;
    }

  void getadd()
    {
      if(x instanceof Integer &&y instanceof Integer)
        {
            return (x.intValue() + y.intValue());
        }
      else if(x instanceof float && y instanceof float)
       {
         return x.floatValue() + y.floatValue();
       }
     else 
       return null;
    }
   /*
  public void getadd( number x, number y) {
        if (x instanceof Integer && y instanceof Integer) {
            // If both are integers
            int sum = (Integer) x + (Integer) y;
            System.out.println("Sum of integers: " + sum);
        } else if (x instanceof Float && y instanceof Float) {
            // If both are floats
            float sum = (Float) x + (Float) y;
            System.out.println("Sum of floats: " + sum);
        } else {
            // If types do not match
            System.out.println("Error: Unsupported data types or mismatched types.");
        }
    }
 */
}

public class addapp
 {
 public static void main(String[] args) 
    {
        
   
    number n1=new integer(100);
    number n2=new integer(100);
    add a=new add();
    a.setval(n1,n2);

    number result = a.getadd();
    System.out.println("addition of interger is "+result);

   	       n1 = new Float(5.4f);
		n2=new Float(4.5f);
		ad.setValue(n1,n2);
		  result=ad.getAdd();
		 System.out.printf("\nAddition of float is %f\n",result); 

  }

}