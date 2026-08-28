package Testing.Data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

//Read jason to string
public class DataReader {

    // Method definition that performs a specific part of the program workflow.
    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
        // Display information to the console for the user.
        System.out.println("File Path: " + filePath);
        File file = new File(filePath);
        // Store text data that will be processed by the program logic.
        String jsonContent = FileUtils.readFileToString(file, StandardCharsets.UTF_8);
        ObjectMapper mapper = new ObjectMapper();
        // Return the final result back to the caller.
        return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });
    }

}
