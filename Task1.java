import java.util.*;
class Task1{
    public static void main(String[] args) {
        driversEligibility();
    }
    public static void driversEligibility(){
        Scanner sc = new Scanner(System.in);
        int index =0;
        String [] drivers = new String[5];
        String name ;
        int age ;
        //application UI
        System.out.println("---------------Drivers Management Program---------------");
        System.out.println("---------------User Manual---------------");
        System.out.println("\nFirst add the 5 driver's name and age.\n then this program tells you is the driver is eligible or not.\n Also it will store the eligible drivers name. ");

        for(String driver : drivers){
            System.out.println("Enter your name:");
            name = sc.nextLine();
            
            System.out.println("Enter your age:");
            age = sc.nextInt();
            sc.nextLine();

            if(age>18){
                System.out.println("You are eligible for the driving,"+name);
                drivers[index]=name;
                index++;
            }
            else{
                System.out.println("You are not eligible,"+name);
            }
        }
        System.out.println("\nEligible drivers:\n");
        for(int i =0;i<index;i++){
            System.out.println(drivers[i]);
        }
        System.out.println("---------------Thank You---------------");

    } 
}