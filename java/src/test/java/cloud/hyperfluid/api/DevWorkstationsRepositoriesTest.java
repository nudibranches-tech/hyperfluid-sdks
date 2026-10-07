// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsRepositoriesTest {

    @Test
    void listDevWorkstationRepositories() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}]");
        mock.client
                .devWorkstationsRepositories()
                .listDevWorkstationRepositories(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"),
                mock.requests);
    }

    @Test
    void createDevWorkstationRepository() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cloned\":false,\"repository\":{\"dir\":\"sample\",\"is_primary\":true,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}}");
        mock.client
                .devWorkstationsRepositories()
                .createDevWorkstationRepository(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.WorkstationRepositoryInput.class,
                                "{\"url\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"),
                mock.requests);
    }

    @Test
    void deleteDevWorkstationRepository() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsRepositories()
                .deleteDevWorkstationRepository(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
