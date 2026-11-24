// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ServiceLinksTest {

    @Test
    void retrieveOrganizationHarborEnvironmentMap() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"links\":[{\"consumer\":{\"kind\":\"Trino\",\"name\":\"sample\"},\"harbor\":{\"name\":\"sample\"},\"name\":\"sample\",\"ports\":[{\"port\":123456789,\"protocol\":\"sample\"}],\"ready\":false,\"target\":{\"kind\":\"HfKeyValueCache\",\"name\":\"sample\"},\"target_port_names\":[\"sample\"]}],\"services\":[{\"exposed\":false,\"kind\":\"Pipeline\",\"name\":\"sample\"}]}");
        mock.client
                .serviceLinks()
                .retrieveOrganizationHarborEnvironmentMap(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/environment-map"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"consumer\":{\"kind\":\"DevWorkstation\",\"name\":\"sample\"},\"harbor\":{\"name\":\"sample\"},\"name\":\"sample\",\"ports\":[{\"port\":-2147483648,\"protocol\":\"sample\"}],\"ready\":false,\"target\":{\"kind\":\"HfRabbitMq\",\"name\":\"sample\"},\"target_port_names\":[\"sample\"]}]");
        mock.client
                .serviceLinks()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"consumer\":{\"kind\":\"DevWorkstation\",\"name\":\"sample\"},\"harbor\":{\"name\":\"sample\"},\"name\":\"sample\",\"ports\":[{\"port\":-2147483648,\"protocol\":\"sample\"}],\"ready\":false,\"target\":{\"kind\":\"HfRabbitMq\",\"name\":\"sample\"},\"target_port_names\":[\"sample\"]}");
        mock.client
                .serviceLinks()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateServiceLinkRequestBody.class,
                                "{\"consumer\":{\"kind\":\"DevWorkstation\",\"name\":\"sample\"},\"target\":{\"kind\":\"HfRabbitMq\",\"name\":\"sample\"}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .serviceLinks()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-links/name"),
                mock.requests);
    }
}
