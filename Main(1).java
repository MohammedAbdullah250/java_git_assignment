import java.util.*;
import java.lang.*;
import java.io.*;


class Main {
    public static void main(String[] args) {
         
        
        stack<integer> st1=new Stack<>();
        stack <integer> st2=new Stack<>();
        Scanner sc=new Scanner(System.in);
        final int max=4;
        int choice;

        
        do{
              System.out.println("assignment");
              System.out.println("1.add");
              System.out.println("2.remove");
              System.out.println("3.display");
              System.out.println("4.exit");
         System.out.println("choose whatever u want :) ");
            
            choice=sc.nextInt();
            sc.nextLine();
            
        }
        switch(choice){
            case 1: 
if(st1.size<max){}
  System.out.println("add item ");
                st1.push(sc.nextLine());
         System.out.println("item added");
                
        }else if(st2.size<max){
              System.out.println("add item");
            st2.push(sc.nextLine());
         System.out.println("item added");
            
        }else{
              System.out.println("dont add anymore....");
        }
                
                break;



            case 2:
                if(!st1.isEmpty()){
                  System.out.println("stack 1"+ st1.pop() + " removed");

            }else if(!st2.isEmpty()){
  System.out.println("stack 2 "+ st2.pop()+ "removed");
                
            }else{
                  System.out.println("both stacks are empty");
            }
                break;



            case 3:
                  System.out.println("stack1"+ st1);
          System.out.println("stack2 "+ st2);


                break;




            case 4:
  System.out.println("exiting program ");


                break;


            default:  
  System.out.println("invalid choice");

               
                



                
        }while(choice !=4);


sc.close;

        
    }
}