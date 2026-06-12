import java.util.ArrayList;
import java.io.*;
import org.json.simple.*;
import org.json.simple.parser.*;

void main {

public class Message {
    public static ArrayList<String> sentMessages = new ArrayList<>();
    public static ArrayList<String> disregardedMessage = new ArrayList<>();
    public static ArrayList<String> storedMessage = new ArrayList<>();
    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();
    public static ArrayList<String> recipients = new ArrayList<>();

    public static int totalMessagesSent = 0;

    public static String createMessageHash(String id, int num, String message) {
        String[] words = message.split(" ");
        String first = words[0].replaceAll("[^a-zA-Z]", "").toUpperCase();
        String last = words[words.length - 1].replaceAll("[^a-zA-Z]", "").toUpperCase();
        return id.substring(0, 2) + ":" + num + ":" + first + last;
    }

    public static void sendMessage(String id, String recipient, String Message);

    String hash = createMessageHash(id, totalMessagesSent, Message);
    sentMessages.add(Message);
    messageIDs.add(id);
    recipients.add(recipient);
    messageHashes.add(hash);
    totalMessageSent++;

}

public static void storeMessage(String id, String recipient, String Message);

String hash = createMessageHash(id, stroredMessages.size(), Message);
JSONObject obj = new JSONobject();
obj.put("MessageID",id);
obj.put("Recipient",recipient);
obj.put("Message",Message);
obj.put("MessageHash",hash);

try(FileWriter file = new FileWriter("storedMessages.json", true)){
        file.write(obj.toJSONString() +"\n");
        }catch(IOException e){e.printStackTrace();}
}

public static void disregardedMessage (String Message) {
    disregardedMessages.add(Message);

}

public static void loadStoredMessagesFromJSON() {
    storedMessages.clear();
    messageIDs.clear();
    recipients.clear();
    messageHashes.clear();

    try {
        File file = new File("storedMessages.json");
        if (!file.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        JSONParser parser = new JSONParser();

        while ((line = br.readLine())!= null) {
            JSONObject obj = (JSONObject) parser.parse(line);
            messageIDs.add((String) obj.get("MessageID"));
            recipients.add((String) obj.get("Recipient"));
            storedMessages.add((String) obj.get("Message"));
            MessageHashes.add((String) obj.get("MessageHash"));
        }
        br.close();
    }catch (Exception e) {
        System.out.println("Error reading stored messages.");
    }
}

public static String getSentMessagesforTest() {
    return String.join(",", sentMessages);

}

public static String displayLongestMessageForTest() {
    loadStoredMessagesFromJSON();
    if (storedMessages.isEmpty()) return "No stored messages";

    int longestIndex = 0
    for (int i =1; i<storedMessages.size(); i++) {
        if (storedMessages.get(i).length()>storedMessages.get(longestIndex).length()) {
            longestIndex = i;

        }
    }
    return storedMessages.get(longestIndex);

}

public static String searchbyrecipient (String searchrecipient) {
    loadStoredMessagesFromJSON();
    ArrayList<String> found = new ArrayList<>();
    for (int i = 0; i < recipients.size(); i++) {
        if (recipient.get(i).equals.(searchRecipient)) {
            found.add(storedMessages.get(i));
        }
    }
    if (found.isEmpty()) return "No messages for this recipient";
    if (found.size()==1) return found.get(0);
    return String.join("\n", found);

}
    public static String deleteBYHash (String hash) {
    loadStoredMessagesFromJSON();
    for (int i = 0; i < messageHashes.size(); i++) {
        if (messageHashes.get(i).equals(hash)) {
            String deletedMessage = storedMessages.get(i);
            messageIDs.remove(i);
            recipients.remove(i);
            storedMessages.remove(i);
            messageHashes.remove(i);
            rewriteJSONFile();
            return "Message:\"" + deletedMessage + "\" successfully deleted";

        }
    }

    public static String displayFullReport() {
        loadStoredMessagesFromJSON();
        if (storedMessages.isEmpty()) return "No stored messages to report";

        String report = "";
        for (int i = 0; i< storedMessages.size(); i++) {
            report += "Message Hash: " + messageHashes.get(i) + "\n";
            report += "Recipient: " + recipients.get(i) + "\n";
            report += "Message: " + storedMessages.get(i) + "\n";
            report += "-------------------\n";

        }
        return report.trim();

        }

    private static void rewriteJSONFile() {
        try (FileWriter file = new FileWriter("storedMessages.json", false)) {
            for (int i = 0; 1< storedMessages.size(); i++) {
                JSONObject obj = new JSONObject();
                obj.put("MessageID", messageIDs.get(i));
                obj.put("Recipient", recipients.get(i));
                obj.put("Message", storedMessages.get(i));
                obj.put("MessageHash", messagehashes.get(i));
                file.write(obj.toJSONString() + "\n");

            }
        }catch (IOException e) {e.printStackTrace();}

        }
    }

