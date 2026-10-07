// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsTest {

    @Test
    void listDevWorkstations() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}]");
        mock.client.devWorkstations().listDevWorkstations();
        assertEquals(List.of("GET /api/dev/workstations"), mock.requests);
    }

    @Test
    void createDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}");
        mock.client
                .devWorkstations()
                .createDevWorkstation(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateDevWorkstationRequest.class,
                                "{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"repo_url\":\"sample\"}"));
        assertEquals(List.of("POST /api/dev/workstations"), mock.requests);
    }

    @Test
    void retrieveDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}");
        mock.client
                .devWorkstations()
                .retrieveDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteDevWorkstation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstations()
                .deleteDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}");
        mock.client
                .devWorkstations()
                .updateDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateDevWorkstationRequest.class, "{}"));
        assertEquals(
                List.of("PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveDevWorkstationEgress() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"effective_fqdns\":[\"sample\"],\"network\":{\"allowlists\":[\"sample\"],\"egress_profile\":\"sample\",\"extra_fqdns\":[\"sample\"],\"llm_providers\":[\"sample\"]},\"pending\":false}");
        mock.client
                .devWorkstations()
                .retrieveDevWorkstationEgress(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"),
                mock.requests);
    }

    @Test
    void updateDevWorkstationNetwork() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"effective_fqdns\":[\"sample\"],\"network\":{\"allowlists\":[\"sample\"],\"egress_profile\":\"sample\",\"extra_fqdns\":[\"sample\"],\"llm_providers\":[\"sample\"]},\"pending\":false}");
        mock.client
                .devWorkstations()
                .updateDevWorkstationNetwork(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateDevWorkstationNetworkRequest.class,
                                "{}"));
        assertEquals(
                List.of("PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/network"),
                mock.requests);
    }

    @Test
    void listDevWorkstationSkillRegistries() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"skill_registries\":[{\"name\":\"sample\"}]}");
        mock.client
                .devWorkstations()
                .listDevWorkstationSkillRegistries(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"),
                mock.requests);
    }

    @Test
    void updateDevWorkstationSkillRegistries() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"skill_registries\":[{\"name\":\"sample\"}]}");
        mock.client
                .devWorkstations()
                .updateDevWorkstationSkillRegistries(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateWorkstationSkillRegistriesRequest
                                        .class,
                                "{\"skill_registries\":[{\"name\":\"sample\"}]}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"),
                mock.requests);
    }

    @Test
    void listDevWorkstationTerminals() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        mock.client
                .devWorkstations()
                .listDevWorkstationTerminals(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals"),
                mock.requests);
    }

    @Test
    void deleteDevWorkstationTerminal() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstations()
                .deleteDevWorkstationTerminal(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"),
                mock.requests);
    }

    @Test
    void updateDevWorkstationTerminal() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        mock.client
                .devWorkstations()
                .updateDevWorkstationTerminal(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RenameTerminalRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"),
                mock.requests);
    }
}
