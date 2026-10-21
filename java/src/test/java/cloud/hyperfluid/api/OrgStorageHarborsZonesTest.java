// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OrgStorageHarborsZonesTest {

    @Test
    void enableStorage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"harbor_slug\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"owner_user_ensured\":true,\"quota_gb\":-2147483648,\"ready\":true,\"tenant\":\"sample\",\"tenant_ensured\":false,\"zone_id\":\"sample\"}");
        mock.client
                .orgStorage()
                .harbors()
                .zones()
                .enableStorage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "harbor_slug",
                        "zone_id");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id"),
                mock.requests);
    }

    @Test
    void disableStorage() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .orgStorage()
                .harbors()
                .zones()
                .disableStorage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "harbor_slug",
                        "zone_id");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id"),
                mock.requests);
    }
}
