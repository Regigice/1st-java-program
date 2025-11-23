import java.util.Scanner;

public class Main {

    public static void main(String[] args){

     Scanner scanner = new Scanner(System.in);


     int age;
     String name;
     boolean isStudent;

     System.out.print("enter your name:");
      name = scanner.nextLine();

     System.out.print("Enter  your age: ");
     age = scanner.nextInt();

     System.out.print("Are you a student? (true/false");
     isStudent = scanner.nextBoolean();

     //group 1
    if(name.isEmpty()){  //  name.isEmpty() checks to see if u just pressed spacebar and nothing

        System.out.print("you didnt enter your name ");

    }

    else{
        System.out.print("sup " + name + " !");
    }

    //group 2
     if(age>=65){
         System.out.println("you are an senior");
     }
     else if(age>=18){
             System.out.println("ur a adult");

     }
     else if(age<0){

         System.out.println("you havent been born yet");
     }

     else if(age == 0){
         System.out.println("you are a baby");
     }
     else{
         System.out.println("ur a child");
     }


     //group 3

        if(isStudent){
            System.out.print("You are a student");
        }

        else{

            System.out.print("your not a student");
        }

     scanner.close();
    }
}
