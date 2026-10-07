// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class WorkstationTemplatesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}]");
        mock.client.workstationTemplates().list();
        assertEquals(List.of("GET /api/workstation-templates"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}");
        mock.client
                .workstationTemplates()
                .create(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateWorkstationTemplateRequest.class,
                                "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"organizationId\":\"00000000-0000-0000-0000-000000000000\",\"scope\":\"user\",\"version\":\"sample\"}"));
        assertEquals(List.of("POST /api/workstation-templates"), mock.requests);
    }

    @Test
    void listVettedBases() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "[{\"image\":\"sample\"}]");
        mock.client.workstationTemplates().listVettedBases();
        assertEquals(List.of("GET /api/workstation-templates/vetted-bases"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}");
        mock.client.workstationTemplates().retrieve("name");
        assertEquals(List.of("GET /api/workstation-templates/name"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"baseImage\":\"sample\",\"displayName\":\"sample\",\"name\":\"sample\",\"scope\":\"user\",\"tooling\":[{\"manager\":\"sample\",\"name\":\"sample\"}],\"version\":\"sample\"}");
        mock.client
                .workstationTemplates()
                .update(
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateWorkstationTemplateRequest.class,
                                "{}"));
        assertEquals(List.of("PUT /api/workstation-templates/name"), mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.workstationTemplates().delete("name");
        assertEquals(List.of("DELETE /api/workstation-templates/name"), mock.requests);
    }
}
