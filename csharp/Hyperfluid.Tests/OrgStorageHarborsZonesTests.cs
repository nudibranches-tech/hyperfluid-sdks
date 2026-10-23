// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OrgStorageHarborsZonesTests
{
    [Fact]
    public async Task EnableStorage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"harbor_slug\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"owner_user_ensured\":true,\"quota_gb\":-2147483648,\"ready\":true,\"tenant\":\"sample\",\"tenant_ensured\":false,\"zone_id\":\"sample\"}"
        );
        await mock.Client.OrgStorage.Harbors.Zones.EnableStorageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
            "zone_id"
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DisableStorage()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.OrgStorage.Harbors.Zones.DisableStorageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
            "zone_id"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id",
            },
            mock.Requests
        );
    }
}
