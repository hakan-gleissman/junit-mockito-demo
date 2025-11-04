package se.sprinto.hakan.testdemo.service;

import se.sprinto.hakan.testdemo.dao.FileDAO;

import java.io.IOException;
import java.util.List;

public class NameService {
    private final FileDAO fileDAO;
    
    public NameService(FileDAO fileDAO) {
        this.fileDAO = fileDAO;
    }

    public List<String> getNamesStartingWith(String filePath, String startCharacter) throws IOException {
        if (filePath == null || filePath.isEmpty()) {
            throw new IllegalArgumentException("Du måste fixa en filepath!");
        }
        List<String> names = fileDAO.readFile(filePath);
        return names.stream()
                .filter(name -> name.startsWith(startCharacter))
                .toList();
    }

}
