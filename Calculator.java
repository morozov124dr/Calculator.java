import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Введите целое число от 1 до 10 ");
        int x = s.nextInt();
        if(x>=0&&x<=10) {

            s.nextLine();

            System.out.println("Выберите действие : " + "+ " + "- " + " /" + " *");
            char operator = s.next().charAt(0);

            System.out.println("Введите целое число от 1 до 10 ");
            int y = s.nextInt();


            switch (operator){

                case '+':
                    System.out.println(x+y); break;
                case '-':
                    System.out.println(x-y); break;
                case '*':
                    System.out.println(x*y); break;
                case '/':
                    System.out.println(x/y); break;
                default:
                    System.out.println("Исключение");
            }





            }
        else  {
            System.out.println("Введите целое число от 1 до 10");
        }

            }







        }




