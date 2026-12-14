// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsSkillRegistriesSkillsTest {

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"content\":\"sample\",\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"name\":\"sample\"}");
        mock.client
                .devWorkstationsSkillRegistries()
                .skills()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSkillRequest.class,
                                "{\"content\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsSkillRegistries()
                .skills()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"content\":\"sample\",\"files\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"name\":\"sample\"}");
        mock.client
                .devWorkstationsSkillRegistries()
                .skills()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(cloud.hyperfluid.models.UpdateSkillRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
