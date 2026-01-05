package pairmatching.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class FileReaderService {

    public static final String BACKEND_CREW_DIR = "src/main/resources/backend-crew.md";
    public static final String FRONTEND_CREW_DIR = "src/main/resources/frontend-crew.md";

    public static List<String> readFile(String filePath) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) {
            return bufferedReader.lines().collect(Collectors.toList());
        } catch (IOException e) {
            throw new IllegalArgumentException("읽을 수 없는 파일 입니다.");
        }
    }

}
