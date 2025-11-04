package se.sprinto.hakan.testdemo.dao;

import java.io.IOException;
import java.util.List;

public interface FileDAO {
    List<String> readFile(String path) throws IOException;
}
