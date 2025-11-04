package se.sprinto.hakan.testdemo.service;

import org.junit.jupiter.api.Test;
import se.sprinto.hakan.testdemo.dao.FileDAO;
import se.sprinto.hakan.testdemo.dao.FileDAOImpl;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NameServiceTest {

    @Test
    void getNamesStartingWith() {
        FileDAO fileDAO = new FileDAOImpl();
        NameService nameService = new NameService(fileDAO);
        try {
            List<String> names = nameService.getNamesStartingWith("names.txt", "P");

            assertEquals(1, names.size());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}