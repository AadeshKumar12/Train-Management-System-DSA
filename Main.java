import java.io.IOException;
import java.util.Scanner;

public class Main{
        static Scanner sc=new Scanner(System.in);

        static array trains= new array(5);
        static ll customers= new ll();
        static queuell BookingInQueue = new queuell();
        static void TicketCancel() {
                System.out.println("Please Provide Customer ID for Cancellation: ");
                int cusID = sc.nextInt();

                customer selcus = customers.getCustThruId(cusID);
                if (selcus == null) {
                        System.out.println("Sorry, Customer not found!!");
                        return;
                }

                System.out.println("Please Enter Train Id to Cancel Booking: ");
                int trainID = sc.nextInt();

                Train seltrain = trains.getrrainthruid(trainID);
                if (seltrain == null) {
                        System.out.println("Sorry, Train not found!");
                        return;
                }
              //here we Are giving logic for Customer Remove
                queuell tempQueue = new queuell();
                boolean found = false;

                while (BookingInQueue.count > 0) {
                        int queuedID = BookingInQueue.dequeue();
                        if (queuedID == cusID) {
                                found = true;
                        } else {
                                tempQueue.enqueue(queuedID);
                        }
                }


                while (tempQueue.count > 0) {
                        BookingInQueue.enqueue(tempQueue.dequeue());
                }

                if (found) {
                        System.out.println("Booking cancelled successfully for Customer ID: " + cusID);
                } else {
                        System.out.println("No booking found for Provided ID: " + cusID);
                }
        }
        static void updatetrailn() {
                System.out.println("Enter Train ID to Update: ");
                int trainID = sc.nextInt();

                Train seltrain = trains.getrrainthruid(trainID);
                if (seltrain == null) {
                        System.out.println("Sorry, Train not found!");
                        return;
                }

                System.out.println("Enter New Route: ");
                sc.nextLine();
                String newRoute = sc.nextLine();

                System.out.println("Enter New Capacity: ");
                int newCapacity = sc.nextInt();

                seltrain.route = newRoute;
                seltrain.capacity = newCapacity;

                System.out.println("Train details updated successfully!!");
        }
        static void ViewAvailableSeats() {
                System.out.println("Please Enter Train ID to Check for Availability of  Seats: ");
                int trainID = sc.nextInt();

                Train seltrain = trains.getrrainthruid(trainID);
                if (seltrain == null) {
                        System.out.println("Sorry, Train not found!");
                        return;
                }

                System.out.println("Available Seats for Train ID " + trainID + ": " + seltrain.capacity);
        }
        static void SearchTrainByRoute() {
                System.out.println("Enter Route to Search Trains: ");
                sc.nextLine();
                String route = sc.nextLine();

                boolean found = false;
                for (int i = 0; i < trains.size; i++) {
                        if (trains.array[i].route.equalsIgnoreCase(route)) {
                                System.out.println(trains.array[i]);
                                found = true;
                        }
                }

                if (!found) {
                        System.out.println("No Such trains found on the specified route!");
                }
        }
        static void GeneratePassengerReport() {
                System.out.println("Enter Train ID to Generate Report: ");
                int trainID = sc.nextInt();

                Train seltrain = trains.getrrainthruid(trainID);
                if (seltrain == null) {
                        System.out.println("Train not found!");
                        return;
                }

                System.out.println("Passenger Report for Train ID " + trainID + ":");
                queuell tempQueue = new queuell();
                boolean hasPassengers = false;

                while (BookingInQueue.count > 0) {
                        int cusID = BookingInQueue.dequeue();
                        tempQueue.enqueue(cusID);

                        customer selcus = customers.getCustThruId(cusID);
                        if (selcus != null) {
                                System.out.println(selcus);
                                hasPassengers = true;
                        }
                }

                //Deleting the Booking queue in Dequeue
                while (tempQueue.count > 0) {
                        BookingInQueue.enqueue(tempQueue.dequeue());
                }

                if (!hasPassengers) {
                        System.out.println("No passengers have booked tickets for this train.");
                }
        }
        static void ManageTrainSchedule() {
                System.out.println("Please enTer Train ID to Manage Schedule: ");
                int trainID = sc.nextInt();

                Train seltrain = trains.getrrainthruid(trainID);
                if (seltrain == null) {
                        System.out.println("Sorry!, Train not found!");
                        return;
                }

                System.out.println("Enter New Departure Time For Train (e.g., 10:00 AM): ");
                sc.nextLine();
                String departureTime = sc.nextLine();

                System.out.println("Enter New Arrival Time Of Train (e.g., 2:00 PM): ");
                String arrivalTime = sc.nextLine();

                System.out.println("Schedule Updated for Train ID " + trainID + ":");
                System.out.println("Departure Time: " + departureTime);
                System.out.println("Arrival Time: "   + arrivalTime);
        }
        static void IntializeTrain(){

                trains.inserttd(new Train(101, "Peshawar to Karachi", 100));
                trains.inserttd(new Train(102, "Islamabad to Karachi", 100));
                trains.inserttd(new Train(103, "Islamabad to Lahore", 100));
                trains.inserttd(new Train(104, "Karachi to Quetta", 100));
                trains.inserttd(new Train(105, "Karachi to Hyderabad", 100));

                System.out.println("Trains Set!!!");
        }

        static void AddCustomer(){
                System.out.println("Please Enter Customer ID: ");
                int cusID= sc.nextInt();
                sc.nextLine();

                System.out.println("Please Enter Customer Name: ");
                String cusName= sc.nextLine();

                System.out.println("Please Enter Customer Age: ");
                int cusAge= sc.nextInt();

                customers.addatlast(new customer(cusID, cusAge, cusName));
                System.out.println("Customer Added Successfully!!!");
        }




        static void ViewAllCustomer(){
                System.out.println("All Customers: ");
                customers.print();
        }


        static void ViewAllTrains(){
                System.out.println("All Trains: ");
                trains.display();
        }

        static void SearchCustomer(){
                System.out.println("Enter Customer ID");
                int cusid = sc.nextInt();

                customers.SearchCusThruId(cusid);
        }

        static void bookticket(){
                System.out.println("Available Trains for Booking: ");
                ViewAllTrains();

                System.out.println("Enter Train Id to Book: ");
                int seltrainid= sc.nextInt();

                Train seltrain = trains.getrrainthruid(seltrainid);
                if (seltrain==null) {
                        System.out.println("Invalid Train Id Selected!! Enter Again!");
                        return;
                }

                System.out.println("Enter Customer Id to Book");
                int cusbid= sc.nextInt();

                customer selcus= customers.getCustThruId(cusbid);

                if (selcus==null) {
                        System.out.println("Invalid Customer Id Selected!! Enter Again!");
                        return;
                }

                BookingInQueue.enqueue(cusbid);

                System.out.println("Ticket booked successfully for Customer ID: " + cusbid + " on Train ID: " + seltrainid);


        }

        static void boardtrain(){
                System.out.println("Boarding Passengers___");
                while (BookingInQueue.count>0) {
                        int cusid = BookingInQueue.dequeue();
                        BoardingInStack.push(cusid);
                }

                System.out.println("Passengers Boarding on the basis of LIFO");
                while (BoardingInStack.top>=0) {
                        BoardingInStack.pop();
                }
        }

        static stackarr BoardingInStack= new stackarr();

        static void MainMenu() throws IOException {

                while (true) {
                        System.out.println("* [AR_Train Management System] *");
                        System.out.println("1. Add New Customer");
                        System.out.println("2. Search Customer By Id");
                        System.out.println("3. View All Customers");
                        System.out.println("4. View All Trains");
                        System.out.println("5. update Train detail");
                        System.out.println("6. Search train By routes:");
                        System.out.println("7. View Available Seats:");
                        System.out.println("8. Book Train tickets: ");
                        System.out.println("9. Manage Train Schedule ");
                        System.out.println("10. Cancel Tickets ");
                        System.out.println("11. Generate Passenger Report: ");
                        System.out.println("12:Board Train:" );
                        System.out.println("12. Exit!");
                        System.out.print("Enter your choice: ");
                        int choice = sc.nextInt();


                        switch (choice) {
                                case 1:
                                        AddCustomer();
                                        break;
                                case 2:
                                        SearchCustomer();
                                        break;
                                case 3:

                                        ViewAllCustomer();

                                        break;
                                case 4:
                                        ViewAllTrains();
                                        break;
                                case 5:
                                        updatetrailn();
                                        break;
                                case 6:
                                        SearchTrainByRoute();
                                        break;

                                case 7:
                                        ViewAvailableSeats();
                                        break;
                                case 8:
                                        bookticket();
                                        break;
                                case 9:
                                        ManageTrainSchedule();
                                        break;
                                case 10:
                                        TicketCancel();
                                        break;
                                case 11:
                                        GeneratePassengerReport();
                                        break;
                                case 12:
                                        boardtrain();
                                        break;

                                case 13:
                                        System.out.println("Exiting....");
                                        return;
                                default:
                                        System.out.println("Wrong Input, Try Valid Input!!!");
                        }
                }
        }

        public static void main(String[] args) throws IOException {
                IntializeTrain();
                MainMenu();
        }




}