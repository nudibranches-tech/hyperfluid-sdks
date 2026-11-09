// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OrganizationsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"slug\":\"sample\"}]");
        mock.client.organizations().list();
        assertEquals(List.of("GET /api/v1/organizations"), mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .organizations()
                .createCrd(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateOrganizationRequestBody.class,
                                "{\"name\":\"sample\",\"slug\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/organizations/crd"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"slug\":\"sample\"}");
        mock.client
                .organizations()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .organizations()
                .deleteCrd(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void updateLogsRetention() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"slug\":\"sample\"}");
        mock.client
                .organizations()
                .updateLogsRetention(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetOrganizationLogsRetentionRequestBody
                                        .class,
                                "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs-retention"),
                mock.requests);
    }

    @Test
    void retrieveOverview() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ai_agents\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"app_instances\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"catalogs\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"container_apps\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"dashboards\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"databases\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"dev_workstations\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"key_value_caches\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"message_queues\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"model_servings\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"nextflow\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"pipelines\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"rabbitmqs\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false},\"registry_projects\":{\"count\":9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":true},\"sql_clusters\":{\"count\":-9007199254740993,\"harbors\":[\"sample\"],\"is_org_wide\":false}}");
        mock.client
                .organizations()
                .retrieveOverview(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview"),
                mock.requests);
    }
}
