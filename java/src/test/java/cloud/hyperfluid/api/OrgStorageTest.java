// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OrgStorageTest {

    @Test
    void retrieveOrganizationStorage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_index_max_shards\":-2147483648,\"default_per_bucket_quota_gb\":-2147483648,\"freeze_writes\":true,\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"replication_size\":2147483647,\"rgw_instances\":-123456789,\"storage_quota_gb\":-2147483648}");
        mock.client
                .orgStorage()
                .retrieveOrganizationStorage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage"),
                mock.requests);
    }

    @Test
    void updateOrganizationStorage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_index_max_shards\":-2147483648,\"default_per_bucket_quota_gb\":-2147483648,\"freeze_writes\":true,\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"replication_size\":2147483647,\"rgw_instances\":-123456789,\"storage_quota_gb\":-2147483648}");
        mock.client
                .orgStorage()
                .updateOrganizationStorage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchOrgStorageRequest.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage"),
                mock.requests);
    }
}
