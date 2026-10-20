// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OrgStorageZonesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"driver\":\"cephRgw\",\"enabled\":false,\"grant_primary\":true,\"granted\":false,\"name\":\"sample\",\"primary\":false,\"ready\":true,\"s3_gateway_enabled\":false,\"zone_id\":\"sample\"}]");
        mock.client
                .orgStorage()
                .zones()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones"),
                mock.requests);
    }

    @Test
    void enable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_index_max_shards\":-2147483648,\"default_per_bucket_quota_gb\":-2147483648,\"freeze_writes\":true,\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"replication_size\":2147483647,\"rgw_instances\":-123456789,\"storage_quota_gb\":-2147483648}");
        mock.client
                .orgStorage()
                .zones()
                .enable(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "zone_id");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones/zone_id"),
                mock.requests);
    }
}
