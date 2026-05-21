package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class ExpeditionLoaderTest {

    @Test
    void shouldLoadAllExpeditions() {
        List<ExpeditionDefinition> allExpeditions = ExpeditionLoader.loadAllExpeditions();
        assertTrue(allExpeditions.stream().allMatch(Objects::nonNull));
    }

}