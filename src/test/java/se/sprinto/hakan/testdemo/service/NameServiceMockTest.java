package se.sprinto.hakan.testdemo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sprinto.hakan.testdemo.dao.FileDAO;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class NameServiceMockTest {
    @Mock
    private FileDAO fileDAO;
    @InjectMocks
    private NameService nameService;

    @BeforeEach
    public void setUp() {
        //instuera mocken vad den ska göra
        List<String> names = List.of("Håkan Gleissman", "Anna Andersson", "Pelle Jönsson");
        try {
            Mockito.when(fileDAO.readFile(Mockito.anyString())).thenReturn(names);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void getNamesStartingWith() {
        try {
            List<String> filteredNames = nameService.getNamesStartingWith("names.txt",
                    "A");
            assertEquals("Anna Andersson", filteredNames.get(0));
            assertEquals(1, filteredNames.size());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
