import java.util.Scanner;

public class ParseTheTweet {
    public static void main(String[] args){
        // variable declaration
        String type;
        String detail;
        String location;
        String latitude;
        String longitude;
        int start;
        int finish;
        
        // takes user input (tweet) as a String
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a tweet below");
        String tweet = input.nextLine();
        start = tweet.indexOf("#");
        finish = tweet.indexOf(";");

        /* 
        the value encoded by each hashtag is extracted by taking a substring of the tweet 
        starting from the first character after #tag up to (but not including) the 
        subsequent semicolon
        start is updated to hold the index of each hashtag occurrence
        each finish variable holds the index of the corresponding semicolon occurrence
        */
        String type_value = tweet.substring(start + 5, finish);
        start = finish + 1;
        int finish2 = tweet.indexOf(";", start);
        String detail_value = tweet.substring(start + 5, finish2);
        start = finish2 + 1;
        int finish3 = tweet.indexOf(";", start);
        String location_value = tweet.substring(start + 5, finish3);
        start = finish3 + 1;
        int finish4 = tweet.indexOf(";", start);
        String latitude_value = tweet.substring(start + 5, finish4);
        start = finish4 + 1;
        int finish5 = tweet.indexOf(";", start);
        String longitude_value = tweet.substring(start + 5, finish5);

        // extracted hashtag values are formatted
        type = type_value.trim().toUpperCase();
        detail = detail_value.trim().replace(",", "-");
        location = location_value.trim().replace(",", "-");
        latitude = latitude_value.trim();
        longitude = longitude_value.trim();

        // extracted hashtag values are outputted to the screen
        System.out.println("Type:\t\t" + type);
        System.out.println("Detail:\t\t" + detail);
        System.out.println("Location:\t" + location);
        System.out.println("Latitude:\t" + latitude);
        System.out.println("Longitude:\t" + longitude);

        input.close();
    }

}