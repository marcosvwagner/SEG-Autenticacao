package ads.seg.repository;

import ads.seg.User;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlainTextMemory implements UserRepository{

    private File file;


    public PlainTextMemory(String fileName){
        this.file = new File(fileName+".txt");
    }
    @Override
    public void save(User user) {
        ArrayList<User> users = readFile();
        users.add(user);
        writeFile(users);


    }

    private void writeFile(ArrayList<User> users) {
        try (BufferedWriter  writer = new BufferedWriter(new FileWriter(file))) {
            for (User u : users){
                writer.write(u.getUsername() + "/" + new String(u.getPassword()));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }

    private ArrayList<User> readFile() {
        ArrayList <User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] spliLine = line.split("/", 2);
                users.add(new User(spliLine[0], spliLine[1].toCharArray()));
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return users;
    }

    @Override
    public void update(User user) {

    }

    @Override
    public User findByLogin(String login) {
        return null;
    }
}
