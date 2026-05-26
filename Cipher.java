public class Cipher
{
  private String alpha;
  
  public Cipher()
  {
    alpha = "abcdefghijklmnopqrstuvwxyz";
  }

  public String shift(String message, int shift)
  {
    // Write yoru code here to make the shifted message:
    String shifted = "";
    message.toLowerCase();
  
    
    for (int i=0; i<message.length(); i++) 
      {
         message = message.toLowerCase();
        
        String thati = message.substring(i,i+1); 
        int where = alpha.indexOf(thati); 
        int shiftby = where+shift; 
          String thatinew = alpha.substring(shiftby%26,shiftby%26+1); 

        if (where == -1)
        {
          shifted = shifted+thati;
        }

        else
        shifted = shifted+thatinew; 

      
      }
    return shifted;
  }

  public void decipherAll(String message)
  {
    Cipher cipher = new Cipher();
    for (int i = 1; i <= 26; i++) {
    String result = shift(message, i);
    System.out.println(result);
  }
}
  
}