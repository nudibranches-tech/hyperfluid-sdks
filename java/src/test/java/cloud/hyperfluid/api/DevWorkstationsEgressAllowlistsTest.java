// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsEgressAllowlistsTest {

    @Test
    void listDevHarborEgressAllowlists() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "[{\"fqdns\":[\"sample\"],\"name\":\"sample\"}]");
        mock.client
                .devWorkstationsEgressAllowlists()
                .listDevHarborEgressAllowlists(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists"),
                mock.requests);
    }

    @Test
    void createDevHarborEgressAllowlist() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"fqdns\":[\"sample\"],\"name\":\"sample\"}");
        mock.client
                .devWorkstationsEgressAllowlists()
                .createDevHarborEgressAllowlist(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateOrUpdateEgressAllowlistRequest.class,
                                "{\"fqdns\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists"),
                mock.requests);
    }

    @Test
    void retrieveDevHarborEgressAllowlist() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"fqdns\":[\"sample\"],\"name\":\"sample\"}");
        mock.client
                .devWorkstationsEgressAllowlists()
                .retrieveDevHarborEgressAllowlist(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"),
                mock.requests);
    }

    @Test
    void updateDevHarborEgressAllowlist() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"fqdns\":[\"sample\"],\"name\":\"sample\"}");
        mock.client
                .devWorkstationsEgressAllowlists()
                .updateDevHarborEgressAllowlist(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateOrUpdateEgressAllowlistRequest.class,
                                "{\"fqdns\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "PUT /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"),
                mock.requests);
    }

    @Test
    void deleteDevHarborEgressAllowlist() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsEgressAllowlists()
                .deleteDevHarborEgressAllowlist(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"),
                mock.requests);
    }
}
