// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CheckNameAvailabilityTest {

    @Test
    void checkHarborNameAvailable() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"available\":false}");
        mock.client
                .checkNameAvailability()
                .checkHarborNameAvailable(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/name/available"),
                mock.requests);
    }
}
