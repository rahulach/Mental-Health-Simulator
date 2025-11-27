import java.io.*;
import java.util.*;


class User {
    private String name;
    private String mood;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getMood() {
        return mood;
    }
}


class Assistance {
    private Scanner sc = new Scanner(System.in);

    public String askMood() {
        System.out.println("How are you feeling today? (happy, sad, stressed, anxious, neutral): ");
        return sc.nextLine().trim().toLowerCase();
    }

    public void showOptions() {
        System.out.println("\nChoose an option:");
        System.out.println("1. Get a motivational quote");
        System.out.println("2. Suggest a calm activity");
        System.out.println("3. Track mood in history");
        System.out.println("4. Exit");
    }
}


class CalmActivity {
    public void suggestActivity(String mood) {
        String activity;
        int duration = 60; // duration in seconds (you can adjust)

        switch (mood) {
            case "happy":
                activity = "Share your happiness with a friend or write it in a journal!";
                break;
            case "sad":
                activity = "Listen to calming music or take a short walk.";
                break;
            case "stressed":
                activity = "Try deep breathing for 5 minutes.";
                break;
            case "anxious":
                activity = "Practice mindfulness or meditation.";
                break;
            default:
                activity = "Relax with a cup of tea or read a good book.";
        }

        System.out.println(" Activity: " + activity);
        System.out.println("⏳Starting activity timer for " + duration + " seconds...");

        startTimer(duration);
    }

    private void startTimer(int seconds) {
        try {
            for (int i = seconds; i > 0; i--) {
                System.out.print("\rRemaining: " + i + " seconds "); // overwrites line
                Thread.sleep(1000); // wait 1 second
            }
            System.out.println("\n✅ Activity time is over! Hope you feel better. 🌸");
        } catch (InterruptedException e) {
            System.out.println("\n❌ Timer interrupted.");
        }
    }
}



class MoodTracker {
    private static final String FILE_NAME = "mood_history.txt";

    public void saveMood(User user) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(user.getName() + " felt " + user.getMood() + " on " + new Date());
            System.out.println("✅ Mood saved successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error saving mood: " + e.getMessage());
        }
    }

    public void showMoodHistory() {
        System.out.println("\n📖 Mood History:");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null)
                System.out.println(line);
        } catch (IOException e) {
            System.out.println("❌ No mood history found yet.");
        }
    }
}


class Quote {
    private String[] quotes = {
        "Keep going, everything you need will come to you at the perfect time.",
        "Your limitation—it's only your imagination.",
        "Push yourself, because no one else is going to do it for you.",
        "Sometimes later becomes never. Do it now.",
        "Great things never come from comfort zones."
    };

    public void giveQuote() {
        Random rand = new Random();
        int index = rand.nextInt(quotes.length);
        System.out.println("💡 Motivational Quote: " + quotes[index]);
    }
}

public class MentalHealthSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Mental Health Simulator ");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        User user = new User(name);

        Assistance assistant = new Assistance();
        CalmActivity calmActivity = new CalmActivity();
        MoodTracker moodTracker = new MoodTracker();
        Quote quote = new Quote();

        boolean running = true;
        while (running) {
            String mood = assistant.askMood();
            user.setMood(mood);

            assistant.showOptions();
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    quote.giveQuote();
                    break;
                case 2:
                    calmActivity.suggestActivity(user.getMood());
                    break;
                case 3:
                    moodTracker.saveMood(user);
                    moodTracker.showMoodHistory();
                    break;
                case 4:
                    System.out.println("👋 Goodbye, " + user.getName() + "! Take care of yourself.");
                    running = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice, please try again.");
            }
        }
        sc.close();
    }
}
