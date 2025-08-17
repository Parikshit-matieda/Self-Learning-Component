
import java.util.Scanner;

class Chat
{
   public String[] bad={"bdd","ttt"};
   public String inputstr;
   public void startchat()
   {
       
          Scanner input=new Scanner(System.in);
         
        
          inputstr=input.nextLine();
        

    
          
          while(true){

          inputstr=input.nextLine();
          inputstr = inputstr.trim().replaceAll("\\s+", " ");
            if(inputstr.equals("1"))
            {
                   break;                               
            }
            String words[]=inputstr.split((" ")); 
            for(int i=0;i<words.length;i++){
                   for(String badd:bad){
               
                if(words[i].equalsIgnoreCase(badd))
                {
                    words[i]="***";
                }
                 }
            }
            inputstr=String.join(" ",words);
            inputstr = capitalizeSentence(inputstr);
            System.out.println(inputstr);
            
    }

}
private String capitalizeSentence(String str) {
    if (str.length() == 0) return str;
    return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
}
}


 public class Test {
    public static void main(String args[]){
        Chat C2=new Chat();
        C2.startchat();
    
    }
 } 
