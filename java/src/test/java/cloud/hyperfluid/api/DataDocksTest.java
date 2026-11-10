// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DataDocksTest {

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"host\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"port\":123456789,\"refresh_interval\":-2147483648,\"slug\":\"sample\",\"status\":\"Deleting\"}");
        mock.client
                .dataDocks()
                .createCrd(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateDataDockRequestBody.class,
                                "{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"slug\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/data-docks/crd"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"host\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"port\":123456789,\"refresh_interval\":-2147483648,\"slug\":\"sample\",\"status\":\"Deleting\"}");
        mock.client
                .dataDocks()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateDataDockRequest.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .dataDocks()
                .deleteCrd(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void sleep() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .dataDocks()
                .sleep(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/sleep"),
                mock.requests);
    }

    @Test
    void wakeUp() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .dataDocks()
                .wakeUp(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake-up"),
                mock.requests);
    }
}
