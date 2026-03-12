import java.util.*;

/*
 Weather Web System using Data Structures

 CO1 → Binary Search (efficient searching of cities)
 CO2 → Linked List (store searched cities dynamically)
 CO3 → Stack and Queue (packing suggestions and alerts handling)
 CO4 → HashMap (fast storage and retrieval of weather data)

 Output of the program is intentionally kept same as original system.
*/

// Node class for Linked List (CO2)
class CityNode {

    String city;        // stores city name
    CityNode next;      // reference to next node in the list

    // Constructor to create new node
    CityNode(String city) {
        this.city = city;
        this.next = null;
    }
}

public class WeatherWebSystem {

    // Head pointer of Linked List
    static CityNode head = null;


    /*
     ----------------------------------------------------
     CO2 – Linked List Insertion Method
     ----------------------------------------------------
     This method stores every searched city inside a
     singly linked list.

     Linked List is chosen because:
     - It allows dynamic memory allocation
     - No fixed size like arrays
     - Easy insertion operation
    */
    static void insertCity(String city) {

        // create new node
        CityNode newNode = new CityNode(city);

        // if list is empty, make this node the head
        if (head == null) {
            head = newNode;
            return;
        }

        // traverse until last node
        CityNode temp = head;
        while (temp.next != null)
            temp = temp.next;

        // attach new node at end
        temp.next = newNode;
    }


    /*
     ----------------------------------------------------
     CO1 – Binary Search Algorithm
     ----------------------------------------------------
     Binary Search is used to efficiently search a city
     inside a sorted list of cities.

     Time Complexity = O(log n)

     Steps:
     1. Divide the array into two halves
     2. Compare the middle element with target
     3. If equal → found
     4. If smaller → search right half
     5. If larger → search left half
    */
    static boolean binarySearch(String arr[], String key) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            // compare ignoring case sensitivity
            int result = arr[mid].compareToIgnoreCase(key);

            if (result == 0)
                return true;

            else if (result < 0)
                low = mid + 1;

            else
                high = mid - 1;
        }

        return false;
    }


    /*
     ----------------------------------------------------
     Main Program Execution
     ----------------------------------------------------
     Simulates behaviour of Weather Web System
    */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Random class is used to simulate weather values
        Random rand = new Random();

        System.out.println("Welcome to Weather Web System");
        System.out.println("Login with Mobile Number");

        // user login input
        String mobile = sc.next();

        // simple login validation
        if (mobile.length() == 10) {

            System.out.println("\nWeather Forecast Checker");

            // user inputs
            System.out.print("Enter City: ");
            String city = sc.next();

            System.out.print("Enter Travel Date: ");
            String date = sc.next();


            /*
             ----------------------------------------------------
             CO2 – Linked List Usage
             ----------------------------------------------------
             Storing searched city in linked list
            */
            insertCity(city);


            /*
             ----------------------------------------------------
             CO1 – Binary Search Usage
             ----------------------------------------------------
             Predefined cities are stored in array
             Array must be sorted before applying binary search
            */
            String cities[] = {"Chennai","Delhi","Hyderabad","Mumbai","Pune"};

            Arrays.sort(cities);

            binarySearch(cities, city);


            /*
             ----------------------------------------------------
             CO4 – HashMap Usage
             ----------------------------------------------------
             HashMap stores city → temperature pair.

             Advantages:
             - Fast lookup
             - O(1) average time complexity
            */
            HashMap<String,Integer> cityWeather = new HashMap<>();


            /*
             Generate random weather values
             (simulation instead of real API)
            */
            int temp = rand.nextInt(40);
            int humidity = rand.nextInt(100);
            int wind = rand.nextInt(20);

            // store temperature data in hashmap
            cityWeather.put(city, temp);


            /*
             Display weather information
            */
            System.out.println("\nTemperature: " + temp + " °C");
            System.out.println("Humidity: " + humidity + " %");
            System.out.println("Wind Speed: " + wind + " km/h");


            /*
             Display weather icon depending on temperature
            */
            if (temp > 30)
                System.out.println("☀️ Weather Icon: Sunny");

            else if (temp < 10)
                System.out.println("❄️ Weather Icon: Snow");

            else
                System.out.println("☁️ Weather Icon: Cloudy");


            /*
             ----------------------------------------------------
             CO3 – Stack Data Structure
             ----------------------------------------------------
             Stack follows LIFO (Last In First Out).

             Used for managing packing suggestions.
            */
            Stack<String> packingStack = new Stack<>();

            System.out.println("\nPacking Suggestions");

            if (temp > 30)
                packingStack.push("☀️ Hot Weather → Carry water bottle and cap 🧢");

            else if (temp < 10)
                packingStack.push("❄️ Cold Weather → Carry jacket 🧥");

            else
                packingStack.push("🌧️ Rain Expected → Carry umbrella ☂️");


            // pop element from stack and display
            while(!packingStack.isEmpty())
                System.out.println(packingStack.pop());


            /*
             Display sunrise and sunset information
            */
            System.out.println("\nSunrise & Sunset");
            System.out.println("Sunrise: 6:10 AM");
            System.out.println("Sunset: 6:25 PM");


            /*
             ----------------------------------------------------
             CO3 – Queue Data Structure
             ----------------------------------------------------
             Queue follows FIFO (First In First Out).

             Used for managing weather alerts.
            */
            Queue<String> alertsQueue = new LinkedList<>();


            if (temp > 35)
                alertsQueue.add("🔥 Heat Wave Alert! Avoid travelling in afternoon.");

            else if (temp < 5)
                alertsQueue.add("❄️ Cold Wave Alert! Wear warm clothes.");

            else
                alertsQueue.add("🌤️ No severe weather alerts.");


            // remove alerts in queue order
            while(!alertsQueue.isEmpty())
                System.out.println(alertsQueue.poll());


            /*
             Display simulated current location weather
            */
            System.out.println("\nCurrent Location Weather");
            System.out.println("Latitude: 17.3850");
            System.out.println("Longitude: 78.4867");
            System.out.println("Weather: Pleasant");

        }

        else {
            System.out.println("Enter valid 10 digit mobile number");
        }

        sc.close();
    }
}