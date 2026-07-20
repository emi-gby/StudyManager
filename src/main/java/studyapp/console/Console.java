package studyapp.console;

public class Console {

    public static void menu() {
        System.out.print("""
                ************************
                     STUDY MANAGER
                ************************
                1. Add Topic;
                2. List Topics;
                3. Search Topics
                4. Conclude Topic
                5. Edit Topic
                6. Delete Topic
                0. Quit
                ************************
                """);
    }

    public static void warning(String msg) {
        System.out.println("[!] " + msg);
    }

    public static void success(String msg) {
        System.out.println("[✓] " + msg);
    }

    public static void err(String msg) {
        System.out.println("[X] " + msg);
    }

    public static void listTopics(int id, String statusBox, String topicName) {
        System.out.printf("id: %d | %s %s\n", id , statusBox, topicName);
    }

    public static void displayTopic(int id, String topicName, boolean isCompleted) {
        System.out.printf("Topic Id: %d\nTopic Name: %s\nConcluded: %b\n",
                id, topicName, isCompleted);
    }
}
