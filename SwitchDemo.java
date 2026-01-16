import java.util.Scanner;
    public class SwitchDemo {

        public static final String janurav = null;

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("enter a month name:");

             String UsrIn = input.nextLine();

               String month = UsrIn;

            String monthString;
            switch (month) {
                case "JANURAY":  monthString = "1";
                         break;
                case "February ":  monthString =" 2";
                     break;
                case  "March":  monthString = "3";
                        break;
               case "April":  monthString = "4";
                        break;
                case "may":  monthString = "5";
                        break;
                case "june":  monthString = "6";
                        break;
                case "july": monthString = "7";
                         break;
               case "August":  monthString = "8";
                         break;
                case "September":  monthString = "9";
                        break;
                case "October": monthString = "10";
                        break;
                case "November": monthString = "11";
                         break;
                case "December": monthString = "12";
                         break;
               default: monthString = "Invalid month";
                         break;
            }
            System.out.println(monthString);
            input.close();
           
        }
    }
