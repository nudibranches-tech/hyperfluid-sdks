// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SuperInternetExposureHandlersTest {

    @Test
    void retrieveDataDockInternetExposure() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"desired_exposed\":false,\"state\":\"exposed\"}");
        mock.client
                .superInternetExposureHandlers()
                .retrieveDataDockInternetExposure(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure"),
                mock.requests);
    }

    @Test
    void updateDataDockInternetExposure() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .superInternetExposureHandlers()
                .updateDataDockInternetExposure(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateDataDockInternetExposureRequestBody
                                        .class,
                                "{\"expose_to_internet\":false}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure"),
                mock.requests);
    }
}
