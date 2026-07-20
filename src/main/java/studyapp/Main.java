package studyapp;

import studyapp.model.Topic;
import studyapp.repository.TopicRepository;
import studyapp.service.TopicService;
import studyapp.console.Console;
import studyapp.util.Input;
import studyapp.enums.CompleteTopicResult;

public class Main {
    public static void main(String[] args)  {

        TopicRepository repository = new TopicRepository();
        TopicService service = new TopicService(repository);

        systemStart(service);
    }

    public static void systemStart(TopicService service) {

        int option;

        do {
            Console.menu();
            option = Input.readInt("Enter your choice: ");

            switch (option) {
                case 1 -> addTopic(service);
                case 2 -> listTopics(service);
                case 3 -> searchTopicsByName(service);
                case 4 -> concludeTopic(service);
                case 5 -> editTopic(service);
                case 6 -> deleteTopic(service);
                case 0 -> Console.warning("Exiting the system.");
                default -> Console.err("This is not an option.");
            }
        } while(option != 0);
    }

    public static void displayTopic(Topic topic) {
        if (topic == null) {
            Console.err("Topic not found.");
            return;
        }
        Console.displayTopic(topic.getId(), topic.getTopicName(), topic.getIsCompleted());
    }

    public static void addTopic(TopicService service)  {
        String topicName = Input.readString("Enter topic name: ").toUpperCase();
        service.addTopic(topicName);
        Console.success("Topic " + topicName + " Added successfully");
    }

    public static void listTopics(TopicService service) {
        if (service.getAllTopics().isEmpty()) {
            Console.warning("No topics saved yet.");
            return;
        }
        for (Topic topic : service.getAllTopics()) {
            String statusBox = topic.getIsCompleted() ? "[✔]" : "[ ]";
            Console.listTopics(topic.getId(), statusBox, topic.getTopicName());
        }
    }

    public static void searchTopicsByName(TopicService service) {
        String name = Input.readString("Enter topic name: ").toUpperCase();

        Topic topic = service.findByName(name);
        displayTopic(topic);
    }

    public static void concludeTopic(TopicService service) {
        int id = Input.readInt("Enter the topic id: ");
        CompleteTopicResult result = service.completeTopic(id);

        switch (result) {
            case CompleteTopicResult.NOT_FOUND -> Console.err("Topic not found.");
            case CompleteTopicResult.ALREADY_COMPLETED -> Console.warning("Topic already completed.");
            case CompleteTopicResult.COMPLETED -> {
                Topic topic = service.getTopicById(id);
                Console.success("Topic " + topic.getTopicName() + " completed.");
            }
        }
    }

    public static void editTopic(TopicService service)  {
        int id = Input.readInt("Enter the topic id: ");
        Topic topic = service.getTopicById(id);

        if (topic == null) {
            Console.err("Topic not found.");
            return;
        }
        displayTopic(topic);

        if (topic.getIsCompleted()) {
            int choice = Input.readInt("1. Change name\n2. Change to not completed\nEnter your choice: ");
            if (choice == 2) {
                service.updateTopicStatus(id, false);
                Console.success("Topic Status was updated successfully.");
                return;
            } else if (choice != 1) {
                Console.warning("Not a valid option.");
                return;
            }
        }
        String newName = Input.readString("Enter the new name for the topic: ").toUpperCase();
        service.updateTopicName(id, newName);
        Console.success("Topic name was updated to " + newName + " successfully.");
    }

    public static void deleteTopic(TopicService service)  {
        int id = Input.readInt("Enter the id of the topic you want to delete: ");
        Topic topic = service.getTopicById(id);

        if (topic == null) {
            Console.err("Topic not found.");
        } else {
            String name = topic.getTopicName();
            service.removeTopic(id);
            Console.success("Topic " + name + " was deleted successfully.\n");
        }
    }
}
