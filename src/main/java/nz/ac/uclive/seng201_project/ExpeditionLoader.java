package nz.ac.uclive.seng201_project;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Loads expeditions from /jsons/expeditions where each JSON file is one expedition.
 */
public class ExpeditionLoader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Loads all expeditions from /jsons/expeditions.
     * @return a list of all expeditions.
     */
    public static List<ExpeditionDefinition> loadAllExpeditions() {
        List<ExpeditionDefinition> expeditions = new ArrayList<>();
        List<String> fileNames = listExpeditionJsonFiles();

        for (String fileName : fileNames) {
            try (InputStream stream = GameManager.class.getResourceAsStream("/jsons/expeditions/" + fileName)) {
                if (stream == null) {
                    continue;
                }
                ExpeditionDefinition expedition = MAPPER.readValue(stream, ExpeditionDefinition.class);
                if (expedition != null) {
                    expedition.indexNodes();
                    expeditions.add(expedition);
                }
            } catch (IOException | RuntimeException e) {
                System.err.println("Failed to load expedition file: " + fileName + " -> " + e.getMessage());
            }
        }

        expeditions.sort(Comparator.comparing(e -> e.name == null ? "" : e.name));
        return expeditions;
    }

    /**
     * Lists all JSON files in /jsons/expeditions.
     * @return a list of JSON file names.
     */
    private static List<String> listExpeditionJsonFiles() {
        List<String> files = new ArrayList<>();
        URL folderUrl = GameManager.class.getResource("/jsons/expeditions");
        if (folderUrl == null) {
            return files;
        }

        try {
            URI uri = folderUrl.toURI();
            if ("jar".equals(uri.getScheme())) {
                try (FileSystem fs = FileSystems.newFileSystem(uri, Map.of())) {
                    Path path = fs.getPath("/jsons/expeditions");
                    collectJsonFileNames(path, files);
                }
            } else {
                Path path = Paths.get(uri);
                collectJsonFileNames(path, files);
            }
        } catch (URISyntaxException | IOException e) {
            System.err.println("Failed to list expedition JSON files: " + e.getMessage());
        }

        files.sort(String::compareTo);
        return files;
    }

    /**
     * Collects file names from the folder and puts them in a list.
     * @param folder the folder to search for JSON files.
     * @param out the list to store the JSON file names.
     * @throws IOException if an I/O error occurs.
     */
    private static void collectJsonFileNames(Path folder, List<String> out) throws IOException {
        if (!Files.exists(folder)) {
            return;
        }
        try (Stream<Path> stream = Files.list(folder)) {
            stream.filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .filter(name -> name.endsWith(".json"))
                    .forEach(out::add);
        }
    }
}
