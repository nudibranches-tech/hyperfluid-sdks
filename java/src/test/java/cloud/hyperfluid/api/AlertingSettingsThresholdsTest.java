// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertingSettingsThresholdsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}]");
        mock.client
                .alertingSettings()
                .thresholds()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}");
        mock.client
                .alertingSettings()
                .thresholds()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "signal",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetThresholdsBody.class,
                                "{\"critical_pct\":-2147483648,\"warning_pct\":123456789}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}");
        mock.client
                .alertingSettings()
                .thresholds()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "signal");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"),
                mock.requests);
    }
}
