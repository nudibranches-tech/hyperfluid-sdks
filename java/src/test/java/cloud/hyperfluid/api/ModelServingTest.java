// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ModelServingTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}]");
        mock.client
                .modelServing()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}");
        mock.client
                .modelServing()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateModelServingRequest.class,
                                "{\"display_name\":\"sample\",\"model_id\":\"sample\",\"model_type\":\"generation\",\"runtime\":\"encoder\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings"),
                mock.requests);
    }

    @Test
    void retrieveGpuAvailability() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budget\":-9007199254740993,\"budget_remaining\":9007199254740993,\"entitled\":false,\"fleet_allocatable\":123456789,\"fleet_free\":-2147483648,\"fleet_schedulable_allocatable\":2147483647,\"held\":-9007199254740993,\"max_grantable\":123456789}");
        mock.client
                .modelServing()
                .retrieveGpuAvailability(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/gpu-availability"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}");
        mock.client
                .modelServing()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .modelServing()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{},\"display_name\":\"sample\",\"enabled\":true,\"model_id\":\"sample\",\"model_type\":\"generation\",\"name\":\"sample\",\"ready_replicas\":-123456789,\"resources\":{},\"runtime\":\"encoder\",\"total_replicas\":-123456789}");
        mock.client
                .modelServing()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchModelServingRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name"),
                mock.requests);
    }
}
