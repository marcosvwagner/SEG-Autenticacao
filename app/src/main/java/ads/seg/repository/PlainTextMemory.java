package ads.seg.repository;

import ads.seg.User;
import ads.seg.exception.UserAlreadyExistsException;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

public class PlainTextMemory implements UserRepository{

    private File file;


    public PlainTextMemory(String fileName){
        this.file = new File(fileName+".txt");
        try {
            if (!file.exists()) {
                file.createNewFile(); // cria o arquivo vazio se não existir
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());


        }
    }
    @Override
    public void save(User user) {
        ArrayList<User> users = readFile();
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                throw new UserAlreadyExistsException(user.getUsername());
            }
        }
        users.add(user);
        writeFile(users);
    }

    private void writeFile(ArrayList<User> users) {
        try (BufferedWriter  writer = new BufferedWriter(new FileWriter(file))) {
            for (User u : users){
                //Salva o Hash em Base64
                writer.write(u.getUsername() + "/" + Base64.getEncoder().encodeToString(u.getPassword()));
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
                users.add(new User(spliLine[0], Base64.getDecoder().decode(spliLine[1])));
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return users;
    }

    @Override
    public void update(User user) {
        ArrayList<User> users = readFile();
        int index = 0;
        for (User u : users){
            if (u.getUsername().equals(user.getUsername())){
                users.set(index,user);
                writeFile(users);
                return;
            }
            index++;
        }
    }

    @Override
    public User findByLogin(String login) {
        ArrayList<User> users = readFile();
        for (User u : users) {
            if (u.getUsername().equals(login)) {
                return u;
            }
        }
        return null;
    }
}
