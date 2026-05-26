class Main {
public static void main(String[] args) 
  {
    Cipher cipher = new Cipher();

    String result =  cipher.shift("Mrs. Tan is the coolest teacher ever", 3);
    System.out.println(result);  // produces “puv. wdq lv wkh frrohvw whdfkhu hyhu”

    String result2 =  cipher.shift("Zoo animal", 4);
    System.out.println(result2);  // produces “dss ermqep”

    cipher.decipherAll("o roqk moxgllky");


  }
}