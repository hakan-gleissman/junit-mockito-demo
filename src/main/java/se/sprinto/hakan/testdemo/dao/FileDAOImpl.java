package se.sprinto.hakan.testdemo.dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileDAOImpl implements FileDAO {
    @Override
    public List<String> readFile(String path) throws IOException {
        Path file = Path.of(path);
        return Files.readAllLines(file);
    }
}
