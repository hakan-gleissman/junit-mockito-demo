package se.sprinto.hakan.testdemo;

import se.sprinto.hakan.testdemo.dao.FileDAO;
import se.sprinto.hakan.testdemo.dao.FileDAOImpl;
import se.sprinto.hakan.testdemo.service.NameService;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        FileDAO dao = new FileDAOImpl();
        NameService service = new NameService(dao);
        try {
            System.out.println(service.getNamesStartingWith("names.txt",
                    "H"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
