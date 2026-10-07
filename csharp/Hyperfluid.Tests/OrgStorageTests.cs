// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OrgStorageTests
{
    [Fact]
    public async Task RetrieveOrganizationStorage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_index_max_shards\":-2147483648,\"default_per_bucket_quota_gb\":-2147483648,\"freeze_writes\":true,\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"replication_size\":2147483647,\"rgw_instances\":2147483647,\"storage_quota_gb\":-2147483648}"
        );
        await mock.Client.OrgStorage.RetrieveOrganizationStorageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateOrganizationStorage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_index_max_shards\":-2147483648,\"default_per_bucket_quota_gb\":-2147483648,\"freeze_writes\":true,\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"replication_size\":2147483647,\"rgw_instances\":2147483647,\"storage_quota_gb\":-2147483648}"
        );
        await mock.Client.OrgStorage.UpdateOrganizationStorageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchOrgStorageRequest>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationStorageHarbors()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"harbor_slug\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"owner_user_ensured\":true,\"quota_gb\":-2147483648,\"ready\":true,\"tenant\":\"sample\",\"tenant_ensured\":false,\"zone_id\":\"sample\"}]"
        );
        await mock.Client.OrgStorage.ListOrganizationStorageHarborsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationStorageHarbor()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"harbor_slug\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"owner_user_ensured\":true,\"quota_gb\":-2147483648,\"ready\":true,\"tenant\":\"sample\",\"tenant_ensured\":false,\"zone_id\":\"sample\"}"
        );
        await mock.Client.OrgStorage.UpdateOrganizationStorageHarborAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
            PerseidMock.Decode<global::Hyperfluid.Models.PatchHarborStorageBindingRequest>("{}")
        );
        Assert.Equal(
            new[] { "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationStorageZones()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"enabled\":true,\"name\":\"sample\",\"primary\":false,\"ready\":true,\"s3_gateway_enabled\":false,\"zone_id\":\"sample\"}]"
        );
        await mock.Client.OrgStorage.ListOrganizationStorageZonesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones" },
            mock.Requests
        );
    }

    [Fact]
    public async Task EnableZone()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_index_max_shards\":-2147483648,\"default_per_bucket_quota_gb\":-2147483648,\"freeze_writes\":true,\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"replication_size\":2147483647,\"rgw_instances\":2147483647,\"storage_quota_gb\":-2147483648}"
        );
        await mock.Client.OrgStorage.EnableZoneAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "zone_id");
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones/zone_id" },
            mock.Requests
        );
    }
}
