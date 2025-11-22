import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class AIChatbot
{
  private static final Map<String, String> memory = new HashMap<>();  //memory storage

  // funtion to gen res
  public static String getResponse(String input){
    String normalized = input.toLowerCase().trim();

    // Greetings
    if(normalized.matches(".*\\b(hi|hello|hey)\\b.*")) {
      if(memory.containsKey("name")) {
        return "Hello " +  memory.get("name") + "! Nice to see you again.";
      }
      return "Hello! What's your name?";
    }

    // User tells their name
    if(normalized.startsWith("my name is")) {
      String name = input.substring(11).trim();
      memory.put("name", name);
      return "Nice to meet you, " + name + "!";
    }

    if(normalized.startsWith("i am ")) {
      String name = input.substring(5).trim();
      memory.put("name", name);
      return "Got it. I'll call you " + name + "!";
    }

    if(normalized.startsWith("call me ")) {
      String name = input.substring(8).trim();
      memory.put("name", name);
      return "Sure! I'll remember you as " + name + ".";
    }

    // User tells their age
    if(normalized.startsWith("i am ") && normalized.contains(" years old")) {
      String age = normalized.replaceAll("[^0-9]", ""); //extract numbers
      memory.put("age", age);
      return "Great! I'll remember that you're " + age + " years old.";
    }

    // User tells favourite colour
    if (normalized.contains("my favourite colour is")) {
      String colour = input.substring(input.toLowerCase().indexOf("my favourite colour is") + 20).trim();
      memory.put("colour", colour);
      return "Cool! " + colour + " is a beautiful colour.";
    }

    // User tells their city
    if(normalized.contains("I live in")) {
      String city = input.substring(input.toLowerCase().indexOf("I live in") + 9).trim();
      memory.put("city", city);
      return "Nice! I'll remember you live in " + city + ".";
    }

    if(normalized.contains("old are you") ||normalized.contains("your age")) {
      return "I am an AI chatbot, sadly I don't have an age.";
    }

    // Asking bot's name
    if(normalized.contains("your name")) {
      return "I'm your friendly java Chatbot";
    }

    // Asking how bot is
    if(normalized.contains("How are you")) {
      return "I'm doing great, thanks for asking! How about you?";
    }

    // Asking facts back
    if(normalized.contains("what is my name") && memory.containsKey("name")) {
      return "Your name is " + memory.get("name") + "!";
    }
    if(normalized.contains("how old am i") && memory.containsKey("age")) {
      return "You're " + memory.get("age") + " years old.";
    }
    if(normalized.contains("where do i live") && memory.containsKey("city")) {
      return "You live in " + memory.get("city") + "!";
    }
    if(normalized.contains("my favourite colour") && memory.containsKey("colour")) {
      return "Your favourite colour is " + memory.get("colour") + "!";
    }

    // Saying thanks
    if(normalized.contains("thank")) {
       return "You're welcome";
    }

    // asking time
    if(normalized.contains("time")) {
      java.time.LocalTime now = java.time.LocalTime.now();
      return "The currnet time is " + now.toString().substring(0, 5);
    }

    // Asking Date
    if(normalized.contains("date")) {
      java.time.LocalDate today = java.time.LocalDate.now();
      return "Today's date is: " + today.toString();
    }

    // GoodBye
    if(normalized.matches(".\\b(bye|goodbye|see you)\\b.*")) {
      if (memory.containsKey("name")) {
        return "Goodbye, " + memory.get("name") + "! Have a wonderful day!";
      }
      return "Goodbye! Have a wonderful day!";
    }

    // Fallback (default response)
    return "Hmm... I don't quite understand. Can you rephrase?";
  }


  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("MemoryChatBot: Hi! I'm your Java ChatBot. Type 'bye' to exit.");

    while(true) {
      System.out.print("You: ");
      String userInput = sc.nextLine();

      if(userInput.equalsIgnoreCase("bye")) {
        System.out.println("Chatbot: " + getResponse(userInput));
        break;
      }

      String response = getResponse(userInput);
      System.out.println("Chatbot: " + response);
    }
    sc.close();
  }
}
