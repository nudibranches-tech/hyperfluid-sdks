// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsSkillRegistriesTest {

    @Test
    void listDevHarborSkillRegistries() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"auto_attach\":false,\"has_root_doc\":true,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"harbor\",\"skill_count\":9007199254740993}]");
        mock.client
                .devWorkstationsSkillRegistries()
                .listDevHarborSkillRegistries(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"),
                mock.requests);
    }

    @Test
    void createDevHarborSkillRegistry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}");
        mock.client
                .devWorkstationsSkillRegistries()
                .createDevHarborSkillRegistry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSkillRegistryRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"),
                mock.requests);
    }

    @Test
    void retrieveDevHarborSkillRegistryPlatform() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}");
        mock.client
                .devWorkstationsSkillRegistries()
                .retrieveDevHarborSkillRegistryPlatform(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/platform/name"),
                mock.requests);
    }

    @Test
    void retrieveDevHarborSkillRegistry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}");
        mock.client
                .devWorkstationsSkillRegistries()
                .retrieveDevHarborSkillRegistry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteDevHarborSkillRegistry() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsSkillRegistries()
                .deleteDevHarborSkillRegistry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateDevHarborSkillRegistry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_attach\":false,\"name\":\"sample\",\"read_only\":false,\"revision\":9007199254740993,\"scope\":\"platform\",\"skills\":[{\"content\":\"sample\",\"name\":\"sample\"}]}");
        mock.client
                .devWorkstationsSkillRegistries()
                .updateDevHarborSkillRegistry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateSkillRegistryRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createDevHarborSkillRegistrySkill() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"content\":\"sample\",\"name\":\"sample\"}");
        mock.client
                .devWorkstationsSkillRegistries()
                .createDevHarborSkillRegistrySkill(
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
    void deleteDevHarborSkillRegistrySkill() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsSkillRegistries()
                .deleteDevHarborSkillRegistrySkill(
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
    void updateDevHarborSkillRegistrySkill() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"content\":\"sample\",\"name\":\"sample\"}");
        mock.client
                .devWorkstationsSkillRegistries()
                .updateDevHarborSkillRegistrySkill(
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
